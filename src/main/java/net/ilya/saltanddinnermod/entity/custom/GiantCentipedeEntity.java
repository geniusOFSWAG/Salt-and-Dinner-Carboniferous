package net.ilya.saltanddinnermod.entity.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.entity.PartEntity;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.UUID;

public class GiantCentipedeEntity extends Monster implements GeoEntity {
    private static final UUID CENTIPEDE_MOMENTUM_UUID = UUID.fromString("4d7e9a21-8b3c-4f5a-9e1d-778899aabbcc");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int attackAnimTicks = 0;
    private int attackCooldownTicks = 0;
    private float currentMomentum = 0.0F;

    private final GiantCentipedePartEntity[] bodyParts;

    public GiantCentipedeEntity(EntityType<? extends Monster> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.setMaxUpStep(1.2F);

        this.bodyParts = new GiantCentipedePartEntity[]{
                new GiantCentipedePartEntity(this, "head", 1.35F, 0.85F),
                new GiantCentipedePartEntity(this, "seg_1", 1.45F, 0.85F),
                new GiantCentipedePartEntity(this, "seg_2", 1.55F, 0.9F),
                new GiantCentipedePartEntity(this, "seg_3", 1.6F, 0.9F),
                new GiantCentipedePartEntity(this, "seg_4", 1.6F, 0.9F),
                new GiantCentipedePartEntity(this, "seg_5", 1.55F, 0.9F),
                new GiantCentipedePartEntity(this, "seg_6", 1.45F, 0.85F),
                new GiantCentipedePartEntity(this, "seg_7", 1.35F, 0.8F),
                new GiantCentipedePartEntity(this, "seg_8", 1.2F, 0.75F),
                new GiantCentipedePartEntity(this, "tail", 1.0F, 0.65F)
        };
    }

    @Override
    public void setId(int pId) {
        super.setId(pId);
        if (this.bodyParts != null) {
            for (int i = 0; i < this.bodyParts.length; i++) {
                this.bodyParts[i].setId(pId + i + 1);
            }
        }
    }

    @Override
    public boolean isMultipartEntity() {
        return true;
    }

    @Override
    public @Nullable PartEntity<?>[] getParts() {
        return this.bodyParts;
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.35D, true) {
            @Override
            public void tick() {
                LivingEntity target = this.mob.getTarget();
                if (target != null) {
                    this.mob.getLookControl().setLookAt(target, 30.0F, 30.0F);
                    double distSqr = this.mob.distanceToSqr(target);
                    if (distSqr <= 36.0D && GiantCentipedeEntity.this.isTargetInFront(target)) {
                        this.mob.getNavigation().stop();
                    }
                }
                super.tick();
            }

            @Override
            protected void checkAndPerformAttack(LivingEntity pEnemy, double pDistToEnemySqr) {
                double reach = this.getAttackReachSqr(pEnemy) + 34.0D;
                if (pDistToEnemySqr <= reach
                        && GiantCentipedeEntity.this.attackCooldownTicks <= 0
                        && GiantCentipedeEntity.this.isTargetInFront(pEnemy)) {
                    GiantCentipedeEntity.this.attackCooldownTicks = 30;
                    this.mob.doHurtTarget(pEnemy);
                }
            }
        });
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 16.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Animal.class, true));
    }

    private boolean isTargetInFront(LivingEntity target) {
        Vec3 toTarget = target.position().subtract(this.position());
        Vec3 horizToTarget = new Vec3(toTarget.x, 0.0D, toTarget.z);
        if (horizToTarget.lengthSqr() < 1.0E-4D) {
            return true;
        }
        horizToTarget = horizToTarget.normalize();

        float rad = this.yBodyRot * Mth.DEG_TO_RAD;
        Vec3 forward = new Vec3(-Mth.sin(rad), 0.0D, Mth.cos(rad)).normalize();

        return forward.dot(horizToTarget) > 0.7D;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 95.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.42D)
                .add(Attributes.ATTACK_DAMAGE, 12.0D)
                .add(Attributes.ARMOR, 8.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.85D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    public boolean onClimbable() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.attackAnimTicks > 0) {
            this.attackAnimTicks--;
        }
        if (this.attackCooldownTicks > 0) {
            this.attackCooldownTicks--;
        }

        if (!this.level().isClientSide) {
            this.updateAccelerationPhysics();
        }

        this.updateSegmentedHitboxes();
    }

    private void updateSegmentedHitboxes() {
        float rad = this.yBodyRot * Mth.DEG_TO_RAD;
        double forwardX = -Mth.sin(rad);
        double forwardZ = Mth.cos(rad);
        double rightX = Mth.cos(rad);
        double rightZ = Mth.sin(rad);

        boolean isMoving = this.getDeltaMovement().horizontalDistanceSqr() > 0.002D;

        for (int i = 0; i < this.bodyParts.length; i++) {
            GiantCentipedePartEntity part = this.bodyParts[i];
            part.xo = part.getX();
            part.yo = part.getY();
            part.zo = part.getZ();
            part.xOld = part.getX();
            part.yOld = part.getY();
            part.zOld = part.getZ();

            double offsetAlongSpine = 5.8D - i * 1.4D;

            double lateralWave = 0.0D;
            if (isMoving) {
                float phase = (this.tickCount * 17.0F - i * 55.0F) * Mth.DEG_TO_RAD;
                lateralWave = Mth.sin(phase) * 0.32D;
            }

            part.setPos(
                    this.getX() + forwardX * offsetAlongSpine + rightX * lateralWave,
                    this.getY(),
                    this.getZ() + forwardZ * offsetAlongSpine + rightZ * lateralWave
            );
        }
    }

    private void updateAccelerationPhysics() {
        double horizSpeed = this.getDeltaMovement().horizontalDistance();
        boolean wantsToMove = this.getNavigation().isInProgress() || this.getTarget() != null || horizSpeed > 0.02D;

        if (wantsToMove) {
            if (this.horizontalCollision) {
                this.currentMomentum = Math.max(0.0F, this.currentMomentum - 0.08F);
            } else {
                float accelRate = (this.getTarget() != null) ? 0.03F : 0.015F;
                this.currentMomentum = Math.min(1.0F, this.currentMomentum + accelRate);
            }
        } else {
            this.currentMomentum = Math.max(0.0F, this.currentMomentum - 0.08F);
        }

        AttributeInstance speedAttr = this.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.removeModifier(CENTIPEDE_MOMENTUM_UUID);
            double multiplier = this.currentMomentum * 0.45D;
            speedAttr.addTransientModifier(new AttributeModifier(
                    CENTIPEDE_MOMENTUM_UUID,
                    "Giant centipede gradual acceleration",
                    multiplier,
                    AttributeModifier.Operation.MULTIPLY_TOTAL
            ));
        }
    }

    @Override
    public int getMaxHeadYRot() {
        return 12;
    }

    @Override
    public int getHeadRotSpeed() {
        return 4;
    }

    @Override
    public boolean doHurtTarget(Entity pEntity) {
        this.attackAnimTicks = 13;
        if (!this.level().isClientSide()) {
            this.level().broadcastEntityEvent(this, (byte) 4);
        }
        if (super.doHurtTarget(pEntity)) {
            if (pEntity instanceof LivingEntity living) {
                Vec3 knockDir = living.position().subtract(this.position()).normalize();
                living.push(knockDir.x * 0.9D, 0.35D, knockDir.z * 0.9D);
                living.addEffect(new MobEffectInstance(MobEffects.POISON, 140, 1), this);
                living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 100, 1), this);
            }
            return true;
        }
        return false;
    }

    @Override
    public void handleEntityEvent(byte pId) {
        if (pId == 4) {
            this.attackAnimTicks = 13;
        } else {
            super.handleEntityEvent(pId);
        }
    }

    @Override
    protected void playStepSound(BlockPos pPos, BlockState pState) {
        float pitch = 0.65F + (this.currentMomentum * 0.25F);
        this.playSound(SoundEvents.SILVERFISH_STEP, 0.45F, pitch);
    }

    @Override
    public MobType getMobType() {
        return MobType.ARTHROPOD;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.SPIDER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return SoundEvents.SPIDER_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.SPIDER_DEATH;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "movement", 3, state -> {
            if (state.isMoving()) {
                double speed = this.getDeltaMovement().horizontalDistance();
                float animSpeed = (float) Mth.clamp(speed * 6.2D, 1.15D, 2.4D);
                state.getController().setAnimationSpeed(animSpeed);
                return state.setAndContinue(RawAnimation.begin().thenLoop("animation.giant_centipede.walk"));
            }
            state.getController().setAnimationSpeed(1.0D);
            return state.setAndContinue(RawAnimation.begin().thenLoop("animation.giant_centipede.idle"));
        }));

        controllers.add(new AnimationController<>(this, "attack", 2, state -> {
            if (this.attackAnimTicks > 0) {
                return state.setAndContinue(RawAnimation.begin().thenPlay("animation.giant_centipede.attack"));
            }
            state.getController().forceAnimationReset();
            return PlayState.STOP;
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}