package net.ilya.saltanddinnermod.entity.custom;

import net.ilya.saltanddinnermod.entity.ModEntities;
import net.ilya.saltanddinnermod.entity.ai.CarbonCombatHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.GroundPathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

public class CarbonAmphibianEntity extends PathfinderMob implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final String moveAnim;
    private final String swimAnim;
    private final String idleAnim;
    private final boolean semiAquatic;

    protected final WaterBoundPathNavigation waterNavigation;
    protected final GroundPathNavigation groundNavigation;

    private int dolphinLeapCooldown = 0;
    private boolean isLeapingFromWater = false;

    public CarbonAmphibianEntity(EntityType<? extends PathfinderMob> type, Level level, String moveAnim, boolean semiAquatic) {
        super(type, level);
        this.moveAnim = moveAnim;
        this.swimAnim = moveAnim.replace(".move", ".swim");
        this.idleAnim = moveAnim.replace(".move", ".idle");
        this.semiAquatic = semiAquatic;
        this.setMaxUpStep(1.0F);

        if (semiAquatic) {
            this.setPathfindingMalus(BlockPathTypes.WATER, 0.0F);
            this.setPathfindingMalus(BlockPathTypes.WATER_BORDER, 0.0F);
        }

        this.moveControl = new AmphibianMoveControl(this);
        this.waterNavigation = new WaterBoundPathNavigation(this, level);
        this.groundNavigation = new GroundPathNavigation(this, level);
        if (!semiAquatic) {
            this.groundNavigation.setCanFloat(true);
        }
    }

    public static AttributeSupplier.Builder createAttributes(double health, double speed, double attackDamage) {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, speed)
                .add(Attributes.ATTACK_DAMAGE, attackDamage)
                .add(Attributes.FOLLOW_RANGE, 20.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this) {
            @Override
            public boolean canUse() {
                return !CarbonAmphibianEntity.this.semiAquatic && super.canUse();
            }
        });

        double attackDmg = this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        if (attackDmg > 0.0D) {
            this.goalSelector.addGoal(1, new CarbonCombatHelper.LineOfSightMeleeGoal(this, 1.2D, true));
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

            if (this.getType().getCategory() == MobCategory.MONSTER) {
                this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
                this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, PathfinderMob.class, 10, true, false, target -> {
                    EntityType<?> t = target.getType();
                    if (t == this.getType()) return false;
                    return t == ModEntities.DIPLOCAULUS.get()
                            || t == ModEntities.PEDERPES.get()
                            || t == ModEntities.GREERERPETON.get()
                            || t == ModEntities.HYLONOMUS.get()
                            || t == ModEntities.AMPHIBAMUS.get()
                            || t == ModEntities.EUPHOBERIA.get();
                }));
            }
        } else {
            this.goalSelector.addGoal(1, new PanicGoal(this, 1.5D) {
                @Override
                protected boolean findRandomPosition() {
                    if (CarbonAmphibianEntity.this.semiAquatic && this.mob.isInWater()) {
                        Vec3 away = null;
                        if (this.mob.getLastHurtByMob() != null) {
                            Vec3 diff = this.mob.position().subtract(this.mob.getLastHurtByMob().position());
                            if (diff.lengthSqr() > 1.0E-4D) {
                                away = this.mob.position().add(diff.normalize().scale(10.0D));
                            }
                        }
                        if (away == null) {
                            away = BehaviorUtils.getRandomSwimmablePos(this.mob, 10, 4);
                        }
                        if (away != null) {
                            this.posX = away.x;
                            this.posY = away.y;
                            this.posZ = away.z;
                            return true;
                        }
                    }
                    return super.findRandomPosition();
                }
            });
        }

        this.goalSelector.addGoal(2, new RandomSwimmingGoal(this, 1.0D, 40) {
            @Override
            public boolean canUse() {
                return CarbonAmphibianEntity.this.semiAquatic && CarbonAmphibianEntity.this.isInWater() && super.canUse();
            }
        });

        this.goalSelector.addGoal(3, new RandomStrollGoal(this, 1.0D, 40));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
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
        this.setJumping(false);
        super.aiStep();
    }

    @Override
    protected float getJumpPower() {
        return 0.0F;
    }

    @Override
    protected void jumpFromGround() {
    }

    @Override
    protected void jumpInLiquid(TagKey<Fluid> fluidTag) {
    }

    @Override
    public void tick() {
        super.tick();
        if (this.level().isClientSide) return;

        if (this.dolphinLeapCooldown > 0) {
            this.dolphinLeapCooldown--;
        }

        if (this.semiAquatic) {
            boolean inDanger = (this.getLastHurtByMob() != null && this.tickCount - this.getLastHurtByMobTimestamp() < 80)
                    || (this.getHealth() < this.getMaxHealth() * 0.5F && this.getLastHurtByMob() != null);

            if (inDanger && this.isInWater() && this.dolphinLeapCooldown == 0) {
                BlockPos pos = this.blockPosition();
                boolean nearSurface = !this.level().getFluidState(pos.above(2)).is(FluidTags.WATER);
                boolean deepEnough = this.level().getFluidState(pos.below()).is(FluidTags.WATER) || this.level().getFluidState(pos).is(FluidTags.WATER);

                if (nearSurface && deepEnough) {
                    Vec3 look = this.getLookAngle();
                    Vec3 forward = new Vec3(look.x, 0.0D, look.z);
                    if (forward.lengthSqr() < 1.0E-4D) {
                        forward = new Vec3(this.random.nextDouble() - 0.5D, 0.0D, this.random.nextDouble() - 0.5D);
                    }
                    forward = forward.normalize();

                    this.setDeltaMovement(forward.x * 0.80D, 0.56D, forward.z * 0.80D);
                    this.isLeapingFromWater = true;
                    this.dolphinLeapCooldown = 140;
                    this.playSound(SoundEvents.DOLPHIN_JUMP, 0.9F, 0.85F);
                }
            }

            if (this.isLeapingFromWater && !this.isInWater() && this.getDeltaMovement().y < 0.0D) {
                Vec3 m = this.getDeltaMovement();
                this.setDeltaMovement(m.x * 1.02D, m.y - 0.035D, m.z * 1.02D);
            } else if (this.isLeapingFromWater && this.isInWater() && this.dolphinLeapCooldown < 130) {
                Vec3 m = this.getDeltaMovement();
                this.setDeltaMovement(m.x * 1.15D, -0.22D, m.z * 1.15D);
                this.isLeapingFromWater = false;
                this.playSound(SoundEvents.DOLPHIN_SPLASH, 0.8F, 0.9F);
            }
        }
    }

    @Override
    public void updateSwimming() {
        if (!this.level().isClientSide) {
            if (this.semiAquatic && this.isEffectiveAi() && this.isInWater()) {
                this.navigation = this.waterNavigation;
                this.setSwimming(true);
            } else {
                this.navigation = this.groundNavigation;
                this.setSwimming(false);
            }
        }
    }

    @Override
    public void travel(Vec3 travelVector) {
        if (this.semiAquatic && this.isEffectiveAi() && this.isInWater()) {
            this.moveRelative(0.028F, travelVector);
            this.move(MoverType.SELF, this.getDeltaMovement());
            this.setDeltaMovement(this.getDeltaMovement().scale(0.86D));
            if (this.getTarget() == null && !this.isLeapingFromWater) {
                this.setDeltaMovement(this.getDeltaMovement().add(0.0D, -0.01D, 0.0D));
            }
        } else {
            super.travel(travelVector);
        }
    }

    @Override
    public boolean canBreatheUnderwater() {
        return this.semiAquatic;
    }

    @Override
    public boolean isPushedByFluid() {
        return !this.semiAquatic;
    }

    @Override
    public float getWalkTargetValue(BlockPos pos, LevelReader level) {
        if (this.semiAquatic && level.getFluidState(pos).is(FluidTags.WATER)) {
            return 10.0F;
        }
        return super.getWalkTargetValue(pos, level);
    }

    @Override
    public boolean checkSpawnObstruction(LevelReader level) {
        return level.isUnobstructed(this);
    }

    public static boolean checkLandOrShoreSpawn(EntityType<? extends Mob> type, LevelAccessor level,
                                                MobSpawnType reason, BlockPos pos, RandomSource random) {
        if (level.getFluidState(pos).is(FluidTags.WATER)) {
            return true;
        }
        BlockState below = level.getBlockState(pos.below());
        BlockState atPos = level.getBlockState(pos);
        boolean validGround = below.is(Blocks.GRASS_BLOCK) || below.is(Blocks.DIRT)
                || below.is(Blocks.MUD) || below.is(Blocks.PODZOL)
                || below.is(Blocks.MOSS_BLOCK) || below.is(Blocks.SAND)
                || below.is(Blocks.CLAY) || below.is(Blocks.GRAVEL);
        return validGround && (atPos.isAir() || atPos.canBeReplaced());
    }

    @Override
    protected SoundEvent getAmbientSound() {
        EntityType<?> t = this.getType();
        if (t == ModEntities.EUPHOBERIA.get()) {
            return SoundEvents.SILVERFISH_AMBIENT;
        }
        if (t == ModEntities.AMPHIBAMUS.get() || t == ModEntities.HYLONOMUS.get()) {
            return SoundEvents.FROG_AMBIENT;
        }
        return SoundEvents.SNIFFER_IDLE;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        if (this.getType() == ModEntities.EUPHOBERIA.get()) {
            return SoundEvents.SILVERFISH_HURT;
        }
        return SoundEvents.AXOLOTL_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        if (this.getType() == ModEntities.EUPHOBERIA.get()) {
            return SoundEvents.SILVERFISH_DEATH;
        }
        return SoundEvents.AXOLOTL_DEATH;
    }

    @Override
    public float getVoicePitch() {
        return this.getType().getCategory() == MobCategory.MONSTER ? 0.55F : 0.95F;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "main_controller", 4, state -> {
            if (this.semiAquatic && (this.isInWater() || this.isLeapingFromWater)) {
                state.setControllerSpeed(1.15F);
                return state.setAndContinue(RawAnimation.begin().thenLoop(swimAnim));
            }
            boolean isMoving = state.isMoving() || this.getDeltaMovement().horizontalDistanceSqr() > 1.0E-4D;
            if (isMoving) {
                state.setControllerSpeed(1.0F);
                return state.setAndContinue(RawAnimation.begin().thenLoop(moveAnim));
            }
            state.setControllerSpeed(1.0F);
            return state.setAndContinue(RawAnimation.begin().thenLoop(idleAnim));
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }

    static class AmphibianMoveControl extends MoveControl {
        private final CarbonAmphibianEntity amphibian;

        public AmphibianMoveControl(CarbonAmphibianEntity amphibian) {
            super(amphibian);
            this.amphibian = amphibian;
        }

        @Override
        public void tick() {
            if (this.amphibian.semiAquatic && this.amphibian.isInWater()) {
                if (this.amphibian.isLeapingFromWater) {
                    return;
                }
                if (this.operation != Operation.MOVE_TO || this.amphibian.getNavigation().isDone()) {
                    this.amphibian.setSpeed(0.0F);
                    return;
                }

                double dx = this.wantedX - this.amphibian.getX();
                double dy = this.wantedY - this.amphibian.getY();
                double dz = this.wantedZ - this.amphibian.getZ();
                double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);

                if (dist < 1.0E-5D) {
                    this.amphibian.setSpeed(0.0F);
                    return;
                }

                float targetYaw = (float) (Math.atan2(dz, dx) * (180.0D / Math.PI)) - 90.0F;
                this.amphibian.setYRot(this.rotlerp(this.amphibian.getYRot(), targetYaw, 12.0F));
                this.amphibian.yBodyRot = this.amphibian.getYRot();

                float speed = (float) (this.speedModifier * this.amphibian.getAttributeValue(Attributes.MOVEMENT_SPEED));
                this.amphibian.setSpeed(speed);

                boolean waterAbove = this.amphibian.level().getFluidState(this.amphibian.blockPosition().above()).is(FluidTags.WATER);
                double vy = (dy / dist) * speed * 0.08D;
                if (!waterAbove) {
                    vy = Math.min(vy, -0.01D);
                }
                Vec3 motion = this.amphibian.getDeltaMovement();
                double clampedY = Math.max(-0.12D, Math.min(0.08D, motion.y * 0.8D + vy));
                this.amphibian.setDeltaMovement(motion.x, clampedY, motion.z);
            } else {
                super.tick();
                this.amphibian.setJumping(false);
            }
        }
    }
}