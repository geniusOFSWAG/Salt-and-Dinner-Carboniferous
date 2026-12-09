package net.ilya.saltanddinnermod.entity.custom;

import net.ilya.saltanddinnermod.effect.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.*;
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
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class SaltLarvaEntity extends Monster implements GeoEntity {
    private static final EntityDataAccessor<Integer> DATA_SIZE_ID =
            SynchedEntityData.defineId(SaltLarvaEntity.class, EntityDataSerializers.INT);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int attackAnimTicks = 0;
    private int attackCooldownTicks = 0; // КД на атаку 1.5 секунды (30 тиков)

    public SaltLarvaEntity(EntityType<? extends Monster> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_SIZE_ID, 2);
    }

    public int getLarvaSize() {
        return this.entityData.get(DATA_SIZE_ID);
    }

    public void setLarvaSize(int size, boolean resetHealth) {
        int clamped = Mth.clamp(size, 1, 2);
        this.entityData.set(DATA_SIZE_ID, clamped);
        this.reapplyPosition();
        this.refreshDimensions();

        if (clamped == 2) {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(24.0D);
            this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.26D);
            this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(5.0D);
            this.xpReward = 8;
        } else {
            this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(8.0D);
            this.getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(0.34D);
            this.getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(2.0D);
            this.xpReward = 3;
        }

        if (resetHealth) {
            this.setHealth(this.getMaxHealth());
        }
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> pKey) {
        if (DATA_SIZE_ID.equals(pKey)) {
            this.refreshDimensions();
        }
        super.onSyncedDataUpdated(pKey);
    }

    @Override
    public EntityDimensions getDimensions(Pose pPose) {
        float scale = (this.getLarvaSize() == 2) ? 1.65F : 0.85F;
        return super.getDimensions(pPose).scale(scale);
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty,
                                        MobSpawnType pReason, @Nullable SpawnGroupData pSpawnData,
                                        @Nullable CompoundTag pDataTag) {
        this.setLarvaSize(2, true);
        return super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData, pDataTag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag pCompound) {
        super.addAdditionalSaveData(pCompound);
        pCompound.putInt("LarvaSize", this.getLarvaSize());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag pCompound) {
        super.readAdditionalSaveData(pCompound);
        if (pCompound.contains("LarvaSize")) {
            this.setLarvaSize(pCompound.getInt("LarvaSize"), false);
        }
    }

    @Override
    public void remove(Entity.RemovalReason pReason) {
        int currentSize = this.getLarvaSize();
        if (!this.level().isClientSide() && currentSize > 1 && this.isDeadOrDying() && pReason == Entity.RemovalReason.KILLED) {
            int count = 2 + this.random.nextInt(3);
            for (int i = 0; i < count; i++) {
                float offsetX = ((float) (i % 2) - 0.5F) * 0.7F;
                float offsetZ = ((float) (i / 2) - 0.5F) * 0.7F;
                SaltLarvaEntity miniLarva = (SaltLarvaEntity) this.getType().create(this.level());
                if (miniLarva != null) {
                    if (this.hasCustomName()) {
                        miniLarva.setCustomName(this.getCustomName());
                        miniLarva.setCustomNameVisible(this.isCustomNameVisible());
                    }
                    miniLarva.setPersistenceRequired();
                    miniLarva.setLarvaSize(1, true);
                    miniLarva.moveTo(this.getX() + offsetX, this.getY() + 0.4D, this.getZ() + offsetZ,
                            this.random.nextFloat() * 360.0F, 0.0F);
                    miniLarva.setDeltaMovement(offsetX * 0.4D, 0.3D, offsetZ * 0.4D);
                    this.level().addFreshEntity(miniLarva);
                }
            }
            this.playSound(SoundEvents.SLIME_SQUISH, 1.2F, 0.9F);
        }
        super.remove(pReason);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new LeapAtTargetGoal(this, 0.4F));
        this.goalSelector.addGoal(3, new MeleeAttackGoal(this, 1.15D, false) {
            @Override
            protected void checkAndPerformAttack(LivingEntity pEnemy, double pDistToEnemySqr) {
                double reach = this.getAttackReachSqr(pEnemy);
                if (pDistToEnemySqr <= reach && SaltLarvaEntity.this.attackCooldownTicks <= 0) {
                    SaltLarvaEntity.this.attackCooldownTicks = 30; // КД 1.5 секунды
                    this.mob.doHurtTarget(pEnemy);
                }
            }
        });
        this.goalSelector.addGoal(4, new WaterAvoidingRandomStrollGoal(this, 0.8D));
        this.goalSelector.addGoal(5, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(6, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Animal.class, true));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 24.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.26D)
                .add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.FOLLOW_RANGE, 18.0D);
    }

    @Override
    public boolean canBeAffected(MobEffectInstance pEffectInstance) {
        if (pEffectInstance.getEffect() == MobEffects.POISON || pEffectInstance.getEffect() == ModEffects.SLIMY.get()) {
            return false;
        }
        return super.canBeAffected(pEffectInstance);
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
    }

    @Override
    public boolean doHurtTarget(Entity pEntity) {
        this.attackAnimTicks = 13; // 0.65 секунды — подъем 1/3 тела и укус ртом
        if (super.doHurtTarget(pEntity)) {
            if (pEntity instanceof LivingEntity livingEntity) {
                int duration = (this.getLarvaSize() == 2) ? 100 : 50;
                livingEntity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, duration, 0), this);
                livingEntity.addEffect(new MobEffectInstance(MobEffects.POISON, duration, 0), this);
            }
            return true;
        }
        return false;
    }

    @Override
    protected void playStepSound(BlockPos pPos, BlockState pState) {
        this.playSound(SoundEvents.SILVERFISH_STEP, 0.25F, 0.85F + this.random.nextFloat() * 0.2F);
    }

    @Override
    public MobType getMobType() {
        return MobType.ARTHROPOD;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.SILVERFISH_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return SoundEvents.SILVERFISH_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.SILVERFISH_DEATH;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "movement", 3, state -> {
            if (state.isMoving()) {
                double speed = this.getDeltaMovement().horizontalDistance();
                state.getController().setAnimationSpeed(Mth.clamp(speed * 6.0D, 0.9D, 2.2D));
                return state.setAndContinue(RawAnimation.begin().thenLoop("animation.salt_larva.crawl"));
            }
            state.getController().setAnimationSpeed(1.0D);
            return state.setAndContinue(RawAnimation.begin().thenLoop("animation.salt_larva.idle"));
        }));

        controllers.add(new AnimationController<>(this, "attack", 2, state -> {
            if (this.attackAnimTicks > 0) {
                return state.setAndContinue(RawAnimation.begin().thenPlay("animation.salt_larva.attack"));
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