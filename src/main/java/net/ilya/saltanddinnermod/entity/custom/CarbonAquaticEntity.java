package net.ilya.saltanddinnermod.entity.custom;

import net.ilya.saltanddinnermod.entity.ModEntities;
import net.ilya.saltanddinnermod.entity.ai.CarbonCombatHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public class CarbonAquaticEntity extends WaterAnimal implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String swimAnim;

    private int dolphinLeapCooldown = 0;
    private boolean isLeapingFromWater = false;

    public CarbonAquaticEntity(EntityType<? extends WaterAnimal> type, Level level, String swimAnim) {
        super(type, level);
        this.swimAnim = swimAnim;
        this.moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.02F, 0.1F, true);
        this.lookControl = new SmoothSwimmingLookControl(this, 10);
    }

    public static AttributeSupplier.Builder createAttributes(double health, double speed, double attackDamage) {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, speed)
                .add(Attributes.ATTACK_DAMAGE, attackDamage)
                .add(Attributes.FOLLOW_RANGE, 20.0D);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new WaterBoundPathNavigation(this, level);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new TryFindWaterGoal(this));
        double attackDmg = this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        if (attackDmg > 0.0D) {
            this.goalSelector.addGoal(1, new CarbonCombatHelper.LineOfSightMeleeGoal(this, 1.35D, true));
            this.targetSelector.addGoal(1, new HurtByTargetGoal(this) {
                @Override
                public boolean canUse() {
                    LivingEntity attacker = this.mob.getLastHurtByMob();
                    if (attacker != null && attacker.getType() == this.mob.getType()) {
                        return false;
                    }
                    return super.canUse();
                }
            });
            this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, WaterAnimal.class, 10, true, false, target -> {
                EntityType<?> t = target.getType();
                if (t == this.getType()) return false;
                return t == ModEntities.EURYNOTUS.get()
                        || t == ModEntities.TULLIMONSTRUM.get()
                        || t == ModEntities.ADELOGYRINUS.get();
            }));
            this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, true));
        } else {
            this.goalSelector.addGoal(1, new PanicGoal(this, 1.45D));
        }
        this.goalSelector.addGoal(4, new RandomSwimmingGoal(this, 1.0D, 30));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));
    }

    @Override
    public boolean canAttack(LivingEntity target) {
        if (target.getType() == this.getType()) {
            return false;
        }
        return super.canAttack(target);
    }

    @Override
    public void aiStep() {
        if (!this.isInWater() && this.onGround() && this.verticalCollision) {
            this.isLeapingFromWater = false;
            Vec3 waterDir = findNearestWaterDirection();
            double pushX;
            double pushZ;
            if (waterDir != null) {
                pushX = waterDir.x * 0.24D + (this.random.nextFloat() * 2.0F - 1.0F) * 0.14D;
                pushZ = waterDir.z * 0.24D + (this.random.nextFloat() * 2.0F - 1.0F) * 0.14D;
            } else {
                pushX = (this.random.nextFloat() * 2.0F - 1.0F) * 0.22D;
                pushZ = (this.random.nextFloat() * 2.0F - 1.0F) * 0.22D;
            }

            this.setDeltaMovement(this.getDeltaMovement().add(pushX, 0.34D, pushZ));
            this.setOnGround(false);
            this.hasImpulse = true;
            this.setYRot(this.getYRot() + (this.random.nextFloat() - 0.5F) * 140.0F);
            this.yBodyRot = this.getYRot();
            this.playSound(SoundEvents.COD_FLOP, 0.85F, 0.9F + this.random.nextFloat() * 0.2F);
        }
        super.aiStep();
    }

    private Vec3 findNearestWaterDirection() {
        BlockPos origin = this.blockPosition();
        BlockPos bestWater = null;
        double bestDistSq = Double.MAX_VALUE;

        for (BlockPos pos : BlockPos.betweenClosed(origin.offset(-8, -3, -8), origin.offset(8, 2, 8))) {
            if (this.level().getFluidState(pos).is(FluidTags.WATER)) {
                double dSq = pos.distSqr(origin);
                if (dSq < bestDistSq) {
                    bestDistSq = dSq;
                    bestWater = pos.immutable();
                }
            }
        }
        if (bestWater == null) return null;
        Vec3 dir = new Vec3(bestWater.getX() + 0.5D - this.getX(), 0.0D, bestWater.getZ() + 0.5D - this.getZ());
        return dir.lengthSqr() > 1.0E-4D ? dir.normalize() : null;
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) return;

        if (this.dolphinLeapCooldown > 0) {
            this.dolphinLeapCooldown--;
        }

        boolean inDanger = (this.getLastHurtByMob() != null && this.tickCount - this.getLastHurtByMobTimestamp() < 80);
        if (inDanger && this.isInWater() && this.dolphinLeapCooldown == 0) {
            BlockPos pos = this.blockPosition();
            boolean nearSurface = !this.level().getFluidState(pos.above(2)).is(FluidTags.WATER);
            if (nearSurface) {
                Vec3 look = this.getLookAngle();
                Vec3 forward = new Vec3(look.x, 0.0D, look.z);
                if (forward.lengthSqr() < 1.0E-4D) {
                    forward = new Vec3(this.random.nextDouble() - 0.5D, 0.0D, this.random.nextDouble() - 0.5D);
                }
                forward = forward.normalize();

                this.setDeltaMovement(forward.x * 0.82D, 0.58D, forward.z * 0.82D);
                this.isLeapingFromWater = true;
                this.dolphinLeapCooldown = 120;
                this.playSound(SoundEvents.DOLPHIN_JUMP, 0.9F, 0.95F);
            }
        }

        if (this.isLeapingFromWater && !this.isInWater() && this.getDeltaMovement().y < 0.0D) {
            Vec3 m = this.getDeltaMovement();
            this.setDeltaMovement(m.x * 1.02D, m.y - 0.035D, m.z * 1.02D);
        } else if (this.isLeapingFromWater && this.isInWater() && this.dolphinLeapCooldown < 110) {
            Vec3 m = this.getDeltaMovement();
            this.setDeltaMovement(m.x * 1.18D, -0.24D, m.z * 1.18D);
            this.isLeapingFromWater = false;
            this.playSound(SoundEvents.DOLPHIN_SPLASH, 0.8F, 1.0F);
        }
    }

    @Override
    public void travel(Vec3 travelVector) {
        if (this.isEffectiveAi() && this.isInWater()) {
            this.moveRelative(0.015F, travelVector);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.9D));
            if (this.getTarget() == null && !this.isLeapingFromWater) {
                boolean waterAbove = this.level().getFluidState(this.blockPosition().above()).is(FluidTags.WATER);
                double vy = waterAbove ? -0.004D : -0.025D;
                this.setDeltaMovement(this.getDeltaMovement().add(0.0D, vy, 0.0D));
            }
        } else {
            super.travel(travelVector);
        }
    }

    public static boolean checkAquaticSpawn(EntityType<? extends WaterAnimal> type, LevelAccessor level,
                                            MobSpawnType reason, BlockPos pos, RandomSource random) {
        return level.getFluidState(pos).is(FluidTags.WATER);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.COD_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundEvents.COD_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.COD_DEATH;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "swim_controller", 4, state -> {
            float spd = !this.isInWater() ? 2.5F : (this.isLeapingFromWater ? 1.5F : 1.0F);
            state.setControllerSpeed(spd);
            return state.setAndContinue(RawAnimation.begin().thenLoop(swimAnim));
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}