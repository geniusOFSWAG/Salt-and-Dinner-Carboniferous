package net.ilya.saltanddinnermod.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

import javax.annotation.Nullable;
import java.util.EnumSet;

public class DiplocaulusEntity extends PathfinderMob implements GeoEntity {
    private static final EntityDataAccessor<Boolean> IS_LARGE =
            SynchedEntityData.defineId(DiplocaulusEntity.class, EntityDataSerializers.BOOLEAN);
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    private WaterBoundPathNavigation waterNav;
    private GroundPathNavigation groundNav;
    private int landTimeTicks = 0;
    private int waterCooldownTicks = 400;
    private static final int MAX_LAND_TICKS = 2400; // 2 минуты на суше

    public DiplocaulusEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
        this.moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.02F, 0.1F, true);
        this.lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(IS_LARGE, false);
    }

    public boolean isLarge() {
        return this.entityData.get(IS_LARGE);
    }

    public void setLarge(boolean large) {
        this.entityData.set(IS_LARGE, large);
        this.refreshDimensions();
        if (large) {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(24.0D);
            this.setHealth(24.0F);
        } else {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(14.0D);
            this.setHealth(14.0F);
        }
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return this.isLarge()
                ? EntityDimensions.scalable(1.35F, 0.58F)
                : EntityDimensions.scalable(0.55F, 0.28F);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (IS_LARGE.equals(key)) {
            this.refreshDimensions();
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("IsLarge", this.isLarge());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        this.setLarge(tag.getBoolean("IsLarge"));
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                        MobSpawnType reason, @Nullable SpawnGroupData spawnData, @Nullable CompoundTag tag) {
        this.setLarge(level.getRandom().nextFloat() < 0.35F);
        return super.finalizeSpawn(level, difficulty, reason, spawnData, tag);
    }

    public static boolean checkDiplocaulusSpawnRules(EntityType<DiplocaulusEntity> type, LevelAccessor level,
                                                     MobSpawnType reason, BlockPos pos, RandomSource random) {
        return level.getFluidState(pos).is(FluidTags.WATER);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        if (this.waterNav == null) {
            this.waterNav = new WaterBoundPathNavigation(this, level);
        }
        if (this.groundNav == null) {
            this.groundNav = new GroundPathNavigation(this, level);
        }
        return this.isInWater() ? this.waterNav : this.groundNav;
    }

    @Override
    public void tick() {
        super.tick();
        if (!this.level().isClientSide) {
            if (this.isInWater()) {
                this.navigation = this.waterNav;
                if (!(this.moveControl instanceof SmoothSwimmingMoveControl)) {
                    this.moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.02F, 0.1F, true);
                }
                if (landTimeTicks > 0) landTimeTicks--;
                if (waterCooldownTicks > 0) waterCooldownTicks--;
            } else {
                this.navigation = this.groundNav;
                if (this.moveControl instanceof SmoothSwimmingMoveControl) {
                    this.moveControl = new MoveControl(this);
                }
                landTimeTicks++;
            }
        }
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new ReturnToWaterGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, 1.45D));
        this.goalSelector.addGoal(2, new ExploreShoreGoal(this));
        this.goalSelector.addGoal(3, new RandomSwimmingGoal(this, 0.95D, 40));
        this.goalSelector.addGoal(4, new RandomStrollGoal(this, 0.65D));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 10.0F));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 18.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.32D);
    }

    @Override
    public boolean canBreatheUnderwater() {
        return true;
    }

    @Override
    protected SoundEvent getSwimSound() {
        return SoundEvents.AXOLOTL_SWIM;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource src) {
        return SoundEvents.AXOLOTL_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.AXOLOTL_DEATH;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "move", 4, state ->
                state.setAndContinue(RawAnimation.begin().thenLoop("animation.diplocaulus.swim"))));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }

    static class ExploreShoreGoal extends Goal {
        private final DiplocaulusEntity mob;
        private Vec3 shoreTarget;

        ExploreShoreGoal(DiplocaulusEntity mob) {
            this.mob = mob;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (!mob.isInWater() || mob.waterCooldownTicks > 0 || mob.getRandom().nextInt(120) != 0) return false;
            BlockPos origin = mob.blockPosition();
            for (int i = 0; i < 16; i++) {
                BlockPos p = origin.offset(
                        mob.getRandom().nextInt(11) - 5,
                        mob.getRandom().nextInt(3) - 1,
                        mob.getRandom().nextInt(11) - 5
                );
                if (mob.level().isEmptyBlock(p) && mob.level().getBlockState(p.below()).isSolid()) {
                    shoreTarget = Vec3.atBottomCenterOf(p);
                    return true;
                }
            }
            return false;
        }

        @Override
        public void start() {
            mob.getNavigation().moveTo(shoreTarget.x, shoreTarget.y, shoreTarget.z, 1.1D);
            mob.waterCooldownTicks = 1800;
        }
    }

    static class ReturnToWaterGoal extends Goal {
        private final DiplocaulusEntity mob;
        private Vec3 waterTarget;

        ReturnToWaterGoal(DiplocaulusEntity mob) {
            this.mob = mob;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            if (mob.isInWater()) return false;
            boolean tooFarFromWater = !isWaterNearby(mob.blockPosition(), 12);
            if (mob.landTimeTicks < MAX_LAND_TICKS && !tooFarFromWater) return false;

            BlockPos origin = mob.blockPosition();
            for (int i = 0; i < 24; i++) {
                BlockPos p = origin.offset(
                        mob.getRandom().nextInt(25) - 12,
                        mob.getRandom().nextInt(7) - 3,
                        mob.getRandom().nextInt(25) - 12
                );
                if (mob.level().getFluidState(p).is(FluidTags.WATER)) {
                    waterTarget = Vec3.atBottomCenterOf(p);
                    return true;
                }
            }
            return false;
        }

        @Override
        public void start() {
            mob.getNavigation().moveTo(waterTarget.x, waterTarget.y, waterTarget.z, 1.2D);
        }

        private boolean isWaterNearby(BlockPos center, int radius) {
            for (BlockPos pos : BlockPos.betweenClosed(
                    center.offset(-radius, -3, -radius),
                    center.offset(radius, 3, radius))) {
                if (mob.level().getFluidState(pos).is(FluidTags.WATER)) {
                    return true;
                }
            }
            return false;
        }
    }
}