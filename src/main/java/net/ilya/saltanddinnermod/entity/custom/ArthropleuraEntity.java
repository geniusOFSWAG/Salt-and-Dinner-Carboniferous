package net.ilya.saltanddinnermod.entity.custom;

import net.ilya.saltanddinnermod.effect.ModEffects;
import net.ilya.saltanddinnermod.entity.ai.CarbonCombatHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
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
import net.minecraft.world.level.ServerLevelAccessor;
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

public class ArthropleuraEntity extends Monster implements GeoEntity {
    private static final UUID MOMENTUM_MODIFIER_UUID = UUID.fromString("9a4c8d12-3f7b-4e1a-b8c2-112233445566");

    private static final EntityDataAccessor<Integer> DATA_SEGMENT_COUNT =
            SynchedEntityData.defineId(ArthropleuraEntity.class, EntityDataSerializers.INT);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int attackAnimTicks = 0;
    private int attackCooldownTicks = 0;
    private int pendingStrikeTicks = 0;
    @Nullable
    private LivingEntity pendingTarget = null;

    private final ArthropleuraPartEntity[] bodyParts;
    private float currentMomentum = 0.0F;

    public ArthropleuraEntity(EntityType<? extends Monster> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.setMaxUpStep(1.0F);

        this.bodyParts = new ArthropleuraPartEntity[]{
                new ArthropleuraPartEntity(this, "head", 1.1F, 0.7F),
                new ArthropleuraPartEntity(this, "seg_1", 1.2F, 0.7F),
                new ArthropleuraPartEntity(this, "seg_2", 1.25F, 0.7F),
                new ArthropleuraPartEntity(this, "seg_3", 1.25F, 0.7F),
                new ArthropleuraPartEntity(this, "seg_4", 1.1F, 0.65F),
                new ArthropleuraPartEntity(this, "seg_5", 0.95F, 0.6F),
                new ArthropleuraPartEntity(this, "tail", 0.75F, 0.5F)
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
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_SEGMENT_COUNT, 14);
    }

    public int getSegmentCount() {
        return this.entityData.get(DATA_SEGMENT_COUNT);
    }

    public void setSegmentCount(int count) {
        int clamped = Mth.clamp(count, 10, 14);
        this.entityData.set(DATA_SEGMENT_COUNT, clamped);
        AttributeInstance maxHealth = this.getAttribute(Attributes.MAX_HEALTH);
        if (maxHealth != null) {
            maxHealth.setBaseValue(45.0D + (clamped - 10) * 6.0D);
        }
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty,
                                        MobSpawnType pReason, @Nullable SpawnGroupData pSpawnData,
                                        @Nullable CompoundTag pDataTag) {
        int randomSegments = 10 + this.random.nextInt(5);
        this.setSegmentCount(randomSegments);
        this.setHealth(this.getMaxHealth());
        return super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData, pDataTag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
        pCompound.putInt("SegmentCount", this.getSegmentCount());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
        if (pCompound.contains("SegmentCount")) {
            this.setSegmentCount(pCompound.getInt("SegmentCount"));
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
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.25D, true) {
            @Override
            public void tick() {
                LivingEntity target = this.mob.getTarget();
                if (target != null) {
                    this.mob.getLookControl().setLookAt(target, 30.0F, 30.0F);
                    boolean inStopRange = (target instanceof Player)
                            ? CarbonCombatHelper.isWithinMeleeRange(ArthropleuraEntity.this, target, CarbonCombatHelper.PLAYER_MELEE_RANGE)
                            : this.mob.distanceToSqr(target) <= 9.0D;
                    if (inStopRange
                            && ArthropleuraEntity.this.isTargetInFront(target)
                            && ArthropleuraEntity.this.canReachTargetWithoutWalls(target)) {
                        this.mob.getNavigation().stop();
                    }
                }
                super.tick();
            }

            @Override
            protected void checkAndPerformAttack(LivingEntity pEnemy, double pDistToEnemySqr) {
                boolean inRange = (pEnemy instanceof Player)
                        ? CarbonCombatHelper.isWithinMeleeRange(ArthropleuraEntity.this, pEnemy, CarbonCombatHelper.PLAYER_MELEE_RANGE)
                        : pDistToEnemySqr <= this.getAttackReachSqr(pEnemy) + 3.0D;

                if (inRange
                        && ArthropleuraEntity.this.attackCooldownTicks <= 0
                        && ArthropleuraEntity.this.pendingStrikeTicks <= 0
                        && ArthropleuraEntity.this.isTargetInFront(pEnemy)
                        && ArthropleuraEntity.this.canReachTargetWithoutWalls(pEnemy)) {
                    ArthropleuraEntity.this.attackCooldownTicks = 34;
                    ArthropleuraEntity.this.startAttackWindup(pEnemy);
                }
            }
        });
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 0.9D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 16.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Animal.class, true));
    }

    private boolean canReachTargetWithoutWalls(LivingEntity target) {
        Entity headOrBody = (this.bodyParts != null && this.bodyParts.length > 0) ? this.bodyParts[0] : this;
        return CarbonCombatHelper.hasClearMeleeLineOfSight(headOrBody, target)
                || CarbonCombatHelper.hasClearMeleeLineOfSight(this, target);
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

    public void startAttackWindup(LivingEntity target) {
        this.attackAnimTicks = 18;
        this.pendingStrikeTicks = 11;
        this.pendingTarget = target;

        if (!this.level().isClientSide()) {
            this.level().broadcastEntityEvent(this, (byte) 4);
            this.playSound(SoundEvents.SLIME_SQUISH, 1.0F, 0.7F);

            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 14, 3, false, true), this);
            target.addEffect(new MobEffectInstance(ModEffects.SLIMY.get(), 14, 0, false, true), this);
        }
    }

    @Override
    public boolean doHurtTarget(Entity pEntity) {
        if (pEntity instanceof Player && !CarbonCombatHelper.isWithinMeleeRange(this, pEntity, CarbonCombatHelper.PLAYER_MELEE_RANGE)) {
            return false;
        }
        if (pEntity instanceof LivingEntity target && !this.canReachTargetWithoutWalls(target)) {
            return false;
        }
        if (super.doHurtTarget(pEntity)) {
            if (pEntity instanceof LivingEntity living) {
                Vec3 knockDir = living.position().subtract(this.position()).normalize();
                living.push(knockDir.x * 0.85D, 0.35D, knockDir.z * 0.85D);

                living.removeEffect(ModEffects.SLIMY.get());
                living.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
                living.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120, 0), this);
                living.addEffect(new MobEffectInstance(MobEffects.POISON, 100, 1), this);

                if (this.level() instanceof ServerLevel serverLevel) {
                    this.spawnSlimeShockwaveAround(serverLevel, living);
                }
            }
            return true;
        }
        return false;
    }

    private void spawnSlimeShockwaveAround(ServerLevel serverLevel, LivingEntity target) {
        this.playSound(SoundEvents.SLIME_ATTACK, 1.2F, 0.75F);
        int points = 28;
        double radius = 1.65D;
        for (int i = 0; i < points; i++) {
            double angle = (2.0D * Math.PI * i) / points;
            double px = target.getX() + Math.cos(angle) * radius;
            double pz = target.getZ() + Math.sin(angle) * radius;
            double py = target.getY() + 0.25D;

            double vx = Math.cos(angle) * 0.25D;
            double vz = Math.sin(angle) * 0.25D;

            serverLevel.sendParticles(ParticleTypes.ITEM_SLIME, px, py, pz, 2, vx, 0.15D, vz, 0.12D);
        }
        serverLevel.sendParticles(
                ParticleTypes.ITEM_SLIME,
                target.getX(), target.getY() + target.getBbHeight() * 0.5D, target.getZ(),
                18, 0.45D, 0.35D, 0.45D, 0.15D
        );
    }

    private void spawnJawSlimeDripParticles() {
        float rad = this.yBodyRot * Mth.DEG_TO_RAD;
        double forwardX = -Mth.sin(rad);
        double forwardZ = Mth.cos(rad);
        double rightX = Mth.cos(rad);
        double rightZ = Mth.sin(rad);

        double jawBaseX = this.getX() + forwardX * 2.65D;
        double jawBaseZ = this.getZ() + forwardZ * 2.65D;
        double progress = (18 - this.attackAnimTicks) / 18.0D;
        double liftY = Math.sin(progress * Math.PI) * 2.5D;
        double jawY = this.getY() + 0.35D + liftY;

        if (this.level() instanceof ServerLevel serverLevel) {
            for (int side = -1; side <= 1; side += 2) {
                double sx = jawBaseX + rightX * (side * 0.28D);
                double sz = jawBaseZ + rightZ * (side * 0.28D);
                serverLevel.sendParticles(ParticleTypes.ITEM_SLIME, sx, jawY, sz, 2, 0.06D, -0.08D, 0.06D, 0.02D);
            }
        }
    }

    @Override
    public void handleEntityEvent(byte pId) {
        if (pId == 4) {
            this.attackAnimTicks = 18;
        } else {
            super.handleEntityEvent(pId);
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 65.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.30D)
                .add(Attributes.ATTACK_DAMAGE, 8.0D)
                .add(Attributes.ARMOR, 6.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.9D)
                .add(Attributes.FOLLOW_RANGE, 28.0D);
    }

    @Override
    public boolean onClimbable() {
        return false;
    }

    @Override
    public void tick() {
        super.tick();

        if (this.attackAnimTicks > 0) {
            if (!this.level().isClientSide()) {
                this.spawnJawSlimeDripParticles();
            }
            this.attackAnimTicks--;
        }

        if (this.attackCooldownTicks > 0) {
            this.attackCooldownTicks--;
        }

        if (!this.level().isClientSide() && this.pendingStrikeTicks > 0) {
            this.pendingStrikeTicks--;
            if (this.pendingStrikeTicks == 0 && this.pendingTarget != null && this.pendingTarget.isAlive()) {
                boolean inStrikeRange;
                if (this.pendingTarget instanceof Player) {
                    inStrikeRange = CarbonCombatHelper.isWithinMeleeRange(this, this.pendingTarget, CarbonCombatHelper.PLAYER_MELEE_RANGE);
                } else {
                    double baseReach = (this.getBbWidth() * 2.0F * this.getBbWidth() * 2.0F) + this.pendingTarget.getBbWidth();
                    double reach = baseReach + 3.5D;
                    inStrikeRange = this.distanceToSqr(this.pendingTarget) <= reach;
                }

                if (inStrikeRange && this.canReachTargetWithoutWalls(this.pendingTarget)) {
                    this.doHurtTarget(this.pendingTarget);
                } else {
                    this.pendingTarget.removeEffect(ModEffects.SLIMY.get());
                    this.pendingTarget.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
                    this.pendingTarget.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 0), this);
                }
                this.pendingTarget = null;
            }
        }

        if (!this.level().isClientSide) {
            this.updateAccelerationPhysics();
        }

        this.updateSegmentedHitboxes();
    }

    private void updateSegmentedHitboxes() {
        int segCount = this.getSegmentCount();
        float lengthScale = segCount / 14.0F;
        float rad = this.yBodyRot * Mth.DEG_TO_RAD;
        double forwardX = -Mth.sin(rad);
        double forwardZ = Mth.cos(rad);

        for (int i = 0; i < this.bodyParts.length; i++) {
            ArthropleuraPartEntity part = this.bodyParts[i];
            part.xo = part.getX();
            part.yo = part.getY();
            part.zo = part.getZ();
            part.xOld = part.getX();
            part.yOld = part.getY();
            part.zOld = part.getZ();

            double offsetAlongSpine = (2.4D - i * 0.93D) * lengthScale;
            part.setPos(
                    this.getX() + forwardX * offsetAlongSpine,
                    this.getY(),
                    this.getZ() + forwardZ * offsetAlongSpine
            );
        }
    }

    private void updateAccelerationPhysics() {
        double horizSpeed = this.getDeltaMovement().horizontalDistance();
        boolean wantsToMove = this.getNavigation().isInProgress() || this.getTarget() != null || horizSpeed > 0.02D;

        if (wantsToMove) {
            if (this.horizontalCollision) {
                this.currentMomentum = Math.max(0.35F, this.currentMomentum - 0.05F);
            } else {
                float accelRate = (this.getTarget() != null) ? 0.024F : 0.016F;
                this.currentMomentum = Math.min(1.0F, this.currentMomentum + accelRate);
            }
        } else {
            this.currentMomentum = Math.max(0.0F, this.currentMomentum - 0.05F);
        }

        AttributeInstance speedAttr = this.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.removeModifier(MOMENTUM_MODIFIER_UUID);
            double multiplier = -0.60D + (this.currentMomentum * 0.75D);
            speedAttr.addTransientModifier(new AttributeModifier(
                    MOMENTUM_MODIFIER_UUID,
                    "Arthropleura gradual acceleration",
                    multiplier,
                    AttributeModifier.Operation.MULTIPLY_TOTAL
            ));
        }
    }

    @Override
    public int getMaxHeadYRot() {
        return 10;
    }

    @Override
    public int getHeadRotSpeed() {
        return 3;
    }

    @Override
    protected void playStepSound(BlockPos pPos, BlockState pState) {
        float pitch = 0.55F + (this.currentMomentum * 0.25F);
        this.playSound(SoundEvents.SILVERFISH_STEP, 0.35F, pitch);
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
        return SoundEvents.TURTLE_EGG_CRACK;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.SPIDER_DEATH;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "movement", 4, state -> {
            if (state.isMoving()) {
                double speed = this.getDeltaMovement().horizontalDistance();
                float animSpeed = (float) Mth.clamp(speed * 7.5D, 0.5D, 2.4D);
                state.getController().setAnimationSpeed(animSpeed);
                return state.setAndContinue(RawAnimation.begin().thenLoop("animation.arthropleura.walk"));
            }
            state.getController().setAnimationSpeed(1.0D);
            return state.setAndContinue(RawAnimation.begin().thenLoop("animation.arthropleura.idle"));
        }));

        controllers.add(new AnimationController<>(this, "attack", 2, state -> {
            if (this.attackAnimTicks > 0) {
                return state.setAndContinue(RawAnimation.begin().thenPlay("animation.arthropleura.attack"));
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