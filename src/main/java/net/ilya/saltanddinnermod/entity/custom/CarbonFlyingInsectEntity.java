package net.ilya.saltanddinnermod.entity.custom;

import net.ilya.saltanddinnermod.entity.ModEntities;
import net.ilya.saltanddinnermod.entity.ai.CarbonCombatHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.util.AirAndWaterRandomPos;
import net.minecraft.world.entity.ai.util.HoverRandomPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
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

public class CarbonFlyingInsectEntity extends PathfinderMob implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String flyAnim;

    public CarbonFlyingInsectEntity(EntityType<? extends PathfinderMob> type, Level level, String flyAnim) {
        super(type, level);
        this.flyAnim = flyAnim;
        this.moveControl = new FlyingMoveControl(this, 20, true);
        this.setPathfindingMalus(BlockPathTypes.DANGER_FIRE, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.WATER, -1.0F);
        this.setPathfindingMalus(BlockPathTypes.WATER_BORDER, 16.0F);
    }

    public static AttributeSupplier.Builder createAttributes(double health, double flySpeed, double attackDamage) {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, health)
                .add(Attributes.FLYING_SPEED, flySpeed)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, attackDamage)
                .add(Attributes.FOLLOW_RANGE, 24.0D);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, level) {
            @Override
            public boolean isStableDestination(BlockPos pos) {
                return !this.level.getBlockState(pos.below()).isAir();
            }
        };
        nav.setCanOpenDoors(false);
        nav.setCanFloat(false);
        nav.setCanPassDoors(true);
        return nav;
    }

    @Override
    protected void registerGoals() {
        double attackDmg = this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        if (attackDmg > 0.0D) {
            this.goalSelector.addGoal(1, new CarbonCombatHelper.LineOfSightMeleeGoal(this, 1.3D, true));
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
            if (this.getType().getCategory() == MobCategory.MONSTER) {
                this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
                this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, PathfinderMob.class, 10, true, false, target -> {
                    EntityType<?> t = target.getType();
                    return t == ModEntities.AMPHIBAMUS.get()
                            || t == ModEntities.HYLONOMUS.get()
                            || t == ModEntities.PROTOPHASMA.get()
                            || t == ModEntities.BOJOPHLEBIA.get();
                }));
            }
        }
        this.goalSelector.addGoal(2, new InsectWanderGoal(this));
        this.goalSelector.addGoal(3, new FloatGoal(this));
    }

    @Override
    public boolean causeFallDamage(float fallDistance, float multiplier, DamageSource source) {
        return false;
    }

    @Override
    protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {
    }

    @Override
    public float getWalkTargetValue(BlockPos pos, LevelReader level) {
        return level.getBlockState(pos).isAir() ? 10.0F : 0.0F;
    }

    public static boolean checkInsectSpawnRules(EntityType<? extends Mob> type, LevelAccessor level,
                                                MobSpawnType reason, BlockPos pos, RandomSource random) {
        BlockState below = level.getBlockState(pos.below());
        BlockState atPos = level.getBlockState(pos);
        return !below.isAir() && (atPos.isAir() || atPos.canBeReplaced());
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.BEE_LOOP;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.BEE_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.BEE_DEATH;
    }

    @Override
    public float getVoicePitch() {
        return 0.55F;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "fly_controller", 2, state -> {
            state.setControllerSpeed(1.2F);
            return state.setAndContinue(RawAnimation.begin().thenLoop(flyAnim));
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    static class InsectWanderGoal extends Goal {
        private final CarbonFlyingInsectEntity insect;

        InsectWanderGoal(CarbonFlyingInsectEntity insect) {
            this.insect = insect;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            return insect.navigation.isDone() && insect.random.nextInt(10) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            return insect.navigation.isInProgress();
        }

        @Override
        public void start() {
            Vec3 pos = findPos();
            if (pos != null) {
                insect.navigation.moveTo(insect.navigation.createPath(BlockPos.containing(pos), 1), 1.0D);
            }
        }

        @Nullable
        private Vec3 findPos() {
            Vec3 view = insect.getViewVector(0.0F);
            Vec3 target = HoverRandomPos.getPos(insect, 8, 5, view.x, view.z, ((float) Math.PI / 2F), 3, 1);
            return target != null ? target : AirAndWaterRandomPos.getPos(insect, 8, 4, -2, view.x, view.z, ((float) Math.PI / 2F));
        }
    }
}