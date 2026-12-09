package net.ilya.saltanddinnermod.entity.custom;

import net.ilya.saltanddinnermod.entity.ai.CarbonCombatHelper;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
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
import net.minecraft.world.entity.ai.control.SmoothSwimmingLookControl;
import net.minecraft.world.entity.ai.control.SmoothSwimmingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.navigation.WaterBoundPathNavigation;
import net.minecraft.world.entity.animal.AbstractFish;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.entity.PartEntity;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.UUID;

public class CarbonSharkEntity extends WaterAnimal implements GeoEntity {

    private static final UUID CHASE_SPEED_MODIFIER_UUID = UUID.fromString("4d8e2a10-7c3b-4f91-9e12-5566778899aa");

    public enum SharkSpecies {
        HELICOPRION_BESSONOWI("helicoprion_bessonowi", 1.05F, 1.75F, 2.60F, true, false),
        HELICOPRION_DAVISII("helicoprion_davisii", 1.10F, 1.85F, 2.75F, true, false),
        EDESTUS("edestus", 1.05F, 1.75F, 2.60F, true, false),
        HYBODUS("hybodus", 1.15F, 1.85F, 2.85F, true, false),
        STETHACANTHUS("stethacanthus", 1.15F, 1.85F, 2.90F, true, false),
        ORODUS("orodus", 1.15F, 1.85F, 2.85F, true, false),
        TRISTICHIUS("tristychius", 1.20F, 1.95F, 3.00F, true, false);

        public final String id;
        public final float juvenileScale;
        public final float adultScale;
        public final float giantScale;
        public final boolean aggressiveToPlayers;
        public final boolean neutralDefensive;

        SharkSpecies(String id, float juvenileScale, float adultScale, float giantScale,
                     boolean aggressiveToPlayers, boolean neutralDefensive) {
            this.id = id;
            this.juvenileScale = juvenileScale;
            this.adultScale = adultScale;
            this.giantScale = giantScale;
            this.aggressiveToPlayers = aggressiveToPlayers;
            this.neutralDefensive = neutralDefensive;
        }
    }

    private static final EntityDataAccessor<Integer> DATA_SIZE_STAGE =
            SynchedEntityData.defineId(CarbonSharkEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Float> DATA_CHASE_MOMENTUM =
            SynchedEntityData.defineId(CarbonSharkEntity.class, EntityDataSerializers.FLOAT);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final SharkSpecies species;
    private final CarbonSharkPartEntity[] bodyParts;
    private int attackAnimTicks = 0;
    private int attackCooldown = 0;
    private float chaseMomentum = 0.0F;

    public CarbonSharkEntity(EntityType<? extends WaterAnimal> type, Level level, SharkSpecies species) {
        super(type, level);
        this.species = species;
        this.moveControl = new SmoothSwimmingMoveControl(this, 85, 10, 0.03F, 0.1F, true);
        this.lookControl = new SmoothSwimmingLookControl(this, 10);

        this.bodyParts = new CarbonSharkPartEntity[]{
                new CarbonSharkPartEntity(this, "head", 0.72F, 0.62F),
                new CarbonSharkPartEntity(this, "body", 0.80F, 0.70F),
                new CarbonSharkPartEntity(this, "tail_mid", 0.58F, 0.55F),
                new CarbonSharkPartEntity(this, "tail_tip", 0.42F, 0.48F)
        };

        if (!level.isClientSide()) {
            this.initSpeciesTargetGoals();
        }
    }

    @Override
    public void setId(int id) {
        super.setId(id);
        if (this.bodyParts != null) {
            for (int i = 0; i < this.bodyParts.length; i++) {
                this.bodyParts[i].setId(id + i + 1);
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

    public SharkSpecies getSpecies() {
        return this.species;
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        return new WaterBoundPathNavigation(this, level);
    }

    @Override
    public boolean checkSpawnRules(LevelAccessor level, MobSpawnType spawnType) {
        if (spawnType == MobSpawnType.SPAWN_EGG || spawnType == MobSpawnType.COMMAND || spawnType == MobSpawnType.SPAWNER) {
            return true;
        }
        return level.getFluidState(this.blockPosition()).is(FluidTags.WATER);
    }

    @Override
    public boolean checkSpawnObstruction(LevelReader level) {
        return level.isUnobstructed(this);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        this.entityData.define(DATA_SIZE_STAGE, 1);
        this.entityData.define(DATA_CHASE_MOMENTUM, 0.0F);
    }

    public int getSizeStage() {
        return this.entityData.get(DATA_SIZE_STAGE);
    }

    public float getChaseMomentum() {
        return this.entityData.get(DATA_CHASE_MOMENTUM);
    }

    public float getSpeciesRenderScale() {
        if (this.species == null) return 1.0F;
        return switch (this.getSizeStage()) {
            case 0 -> this.species.juvenileScale;
            case 2 -> this.species.giantScale;
            default -> this.species.adultScale;
        };
    }

    public void setSizeStage(int stage) {
        int clamped = Mth.clamp(stage, 0, 2);
        this.entityData.set(DATA_SIZE_STAGE, clamped);
        this.refreshDimensions();
        if (this.bodyParts != null) {
            for (CarbonSharkPartEntity part : this.bodyParts) {
                part.refreshDimensions();
            }
        }

        double hpMult = (clamped == 0) ? 0.65D : (clamped == 2 ? 2.20D : 1.15D);
        double dmgMult = (clamped == 0) ? 0.65D : (clamped == 2 ? 1.85D : 1.15D);

        AttributeInstance maxHp = this.getAttribute(Attributes.MAX_HEALTH);
        if (maxHp != null) {
            double base = maxHp.getBaseValue();
            maxHp.setBaseValue(base * hpMult);
        }
        AttributeInstance atk = this.getAttribute(Attributes.ATTACK_DAMAGE);
        if (atk != null) {
            double base = atk.getBaseValue();
            atk.setBaseValue(base * dmgMult);
        }
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        float scale = this.getSpeciesRenderScale();
        return EntityDimensions.scalable(0.75F * scale, 0.65F * scale);
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        if (DATA_SIZE_STAGE.equals(key)) {
            this.refreshDimensions();
            if (this.bodyParts != null) {
                for (CarbonSharkPartEntity part : this.bodyParts) {
                    part.refreshDimensions();
                }
            }
        }
        super.onSyncedDataUpdated(key);
    }

    @Nullable
    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty,
                                        MobSpawnType reason, @Nullable SpawnGroupData spawnData,
                                        @Nullable CompoundTag dataTag) {
        int roll = this.random.nextInt(100);
        int stage = (roll < 25) ? 0 : (roll < 85 ? 1 : 2);
        this.setSizeStage(stage);
        this.setHealth(this.getMaxHealth());
        return super.finalizeSpawn(level, difficulty, reason, spawnData, dataTag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("SizeStage", this.getSizeStage());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("SizeStage")) {
            this.setSizeStage(tag.getInt("SizeStage"));
        }
    }

    public static AttributeSupplier.Builder createAttributes(double health, double swimSpeed, double damage, double armor) {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, health)
                .add(Attributes.MOVEMENT_SPEED, swimSpeed)
                .add(Attributes.ATTACK_DAMAGE, damage)
                .add(Attributes.ARMOR, armor)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new TryFindWaterGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.35D, true) {
            @Override
            protected void checkAndPerformAttack(LivingEntity enemy, double distToEnemySqr) {
                Entity head = (CarbonSharkEntity.this.bodyParts != null && CarbonSharkEntity.this.bodyParts.length > 0)
                        ? CarbonSharkEntity.this.bodyParts[0] : CarbonSharkEntity.this;

                boolean inRange;
                if (enemy instanceof Player) {
                    inRange = CarbonCombatHelper.isWithinMeleeRange(CarbonSharkEntity.this, enemy, CarbonCombatHelper.PLAYER_MELEE_RANGE);
                } else {
                    double headDistSqr = head.distanceToSqr(enemy);
                    double effectiveDistSqr = Math.min(distToEnemySqr, headDistSqr);
                    double reach = this.getAttackReachSqr(enemy) + 0.8D;
                    inRange = effectiveDistSqr <= reach;
                }

                if (inRange
                        && CarbonSharkEntity.this.attackCooldown <= 0
                        && (CarbonCombatHelper.hasClearMeleeLineOfSight(head, enemy)
                        || CarbonCombatHelper.hasClearMeleeLineOfSight(CarbonSharkEntity.this, enemy))) {
                    CarbonSharkEntity.this.attackCooldown = 26;
                    CarbonSharkEntity.this.triggerAttackAnimation();
                    CarbonSharkEntity.this.performSpeciesAttack(enemy);
                }
            }
        });
        this.goalSelector.addGoal(3, new RandomSwimmingGoal(this, 1.0D, 35));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
    }

    private void initSpeciesTargetGoals() {
        if (this.species == null) return;

        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, AbstractFish.class, true));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, DiplocaulusEntity.class, true));
    }

    public void triggerAttackAnimation() {
        this.attackAnimTicks = 14;
        if (!this.level().isClientSide()) {
            this.level().broadcastEntityEvent(this, (byte) 4);
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 4) {
            this.attackAnimTicks = 14;
        } else {
            super.handleEntityEvent(id);
        }
    }

    private void performSpeciesAttack(LivingEntity target) {
        if (target instanceof Player && !CarbonCombatHelper.isWithinMeleeRange(this, target, CarbonCombatHelper.PLAYER_MELEE_RANGE)) {
            return;
        }

        Entity head = (this.bodyParts != null && this.bodyParts.length > 0) ? this.bodyParts[0] : this;
        if (!CarbonCombatHelper.hasClearMeleeLineOfSight(head, target)
                && !CarbonCombatHelper.hasClearMeleeLineOfSight(this, target)) {
            return;
        }

        float baseDamage = (float) this.getAttributeValue(Attributes.ATTACK_DAMAGE);
        Vec3 dirToTarget = target.position().subtract(this.position()).normalize();

        switch (this.species) {
            case HELICOPRION_BESSONOWI -> {
                this.playSound(SoundEvents.RAVAGER_ROAR, 0.7F, 0.50F);
                this.playSound(SoundEvents.PLAYER_ATTACK_SWEEP, 1.0F, 0.75F);
                if (target.hurt(this.damageSources().mobAttack(this), baseDamage)) {
                    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 90, 1), this);
                    target.addEffect(new MobEffectInstance(MobEffects.WITHER, 80, 0), this);
                    this.spawnBloodParticles(target, 16);
                }
            }
            case HELICOPRION_DAVISII -> {
                this.playSound(SoundEvents.ELDER_GUARDIAN_CURSE, 0.75F, 0.55F);
                this.playSound(SoundEvents.WARDEN_ATTACK_IMPACT, 1.0F, 0.70F);
                if (target.hurt(this.damageSources().mobAttack(this), baseDamage)) {
                    target.push(dirToTarget.x * 1.15D, 0.35D, dirToTarget.z * 1.15D);
                    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120, 2), this);
                    target.addEffect(new MobEffectInstance(MobEffects.WITHER, 120, 1), this);
                    if (target instanceof Player player) {
                        for (ItemStack armorPiece : player.getArmorSlots()) {
                            if (!armorPiece.isEmpty()) {
                                armorPiece.hurtAndBreak(4, player, p -> {});
                            }
                        }
                    }
                    this.spawnBloodParticles(target, 24);
                }
            }
            case EDESTUS -> {
                this.playSound(SoundEvents.SHEEP_SHEAR, 1.2F, 0.55F);
                this.playSound(SoundEvents.PHANTOM_BITE, 1.0F, 0.75F);
                this.setDeltaMovement(this.getDeltaMovement().add(dirToTarget.scale(0.55D)));
                target.hurt(this.damageSources().mobAttack(this), baseDamage * 0.60F);
                target.hurt(this.damageSources().magic(), baseDamage * 0.40F);
                this.spawnBloodParticles(target, 14);
            }
            case HYBODUS -> {
                this.playSound(SoundEvents.FOX_BITE, 1.0F, 0.70F);
                if (target.hurt(this.damageSources().mobAttack(this), baseDamage)) {
                    target.push(dirToTarget.x * 0.55D, 0.18D, dirToTarget.z * 0.55D);
                }
            }
            case STETHACANTHUS -> {
                this.playSound(SoundEvents.ANVIL_LAND, 0.45F, 1.35F);
                this.playSound(SoundEvents.DOLPHIN_ATTACK, 1.0F, 0.85F);
                if (target.hurt(this.damageSources().mobAttack(this), baseDamage)) {
                    target.push(dirToTarget.x * 0.85D, 0.55D, dirToTarget.z * 0.85D);
                    target.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 100, 0), this);
                    target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 70, 1), this);
                }
            }
            case ORODUS -> {
                this.playSound(SoundEvents.TURTLE_EGG_CRACK, 1.2F, 0.60F);
                if (target instanceof Player player && player.isBlocking()) {
                    player.disableShield(true);
                }
                if (target.hurt(this.damageSources().mobAttack(this), baseDamage)) {
                    target.addEffect(new MobEffectInstance(MobEffects.DIG_SLOWDOWN, 140, 1), this);
                }
            }
            case TRISTICHIUS -> {
                this.playSound(SoundEvents.PUFFER_FISH_STING, 0.9F, 1.15F);
                if (target.hurt(this.damageSources().mobAttack(this), baseDamage)) {
                    target.addEffect(new MobEffectInstance(MobEffects.POISON, 60, 0), this);
                    this.setDeltaMovement(this.getDeltaMovement().add(dirToTarget.scale(-0.45D)));
                }
            }
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean hurtResult = super.hurt(source, amount);
        if (hurtResult && !this.level().isClientSide()
                && (this.species == SharkSpecies.HYBODUS || this.species == SharkSpecies.TRISTICHIUS)
                && source.getDirectEntity() instanceof LivingEntity attacker
                && !source.isIndirect()) {
            float spineDamage = (this.species == SharkSpecies.HYBODUS) ? 2.5F : 1.5F;
            attacker.hurt(this.damageSources().thorns(this), spineDamage);
            this.playSound(SoundEvents.PUFFER_FISH_STING, 0.8F, 0.95F);
        }
        return hurtResult;
    }

    private void spawnBloodParticles(LivingEntity target, int count) {
        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.sendParticles(
                    new BlockParticleOption(ParticleTypes.BLOCK, Blocks.REDSTONE_BLOCK.defaultBlockState()),
                    target.getX(), target.getY() + target.getBbHeight() * 0.5D, target.getZ(),
                    count, 0.35D, 0.25D, 0.35D, 0.08D
            );
        }
    }

    @Override
    public void tick() {
        super.tick();
        if (this.attackAnimTicks > 0) {
            this.attackAnimTicks--;
        }
        if (this.attackCooldown > 0) {
            this.attackCooldown--;
        }

        if (!this.level().isClientSide()) {
            this.updateChaseAcceleration();
        }

        this.updateSegmentedHitboxes();
    }

    private void updateChaseAcceleration() {
        boolean isChasingInWater = this.isInWater() && this.getTarget() != null && this.getTarget().isAlive();

        if (isChasingInWater) {
            this.chaseMomentum = Math.min(1.0F, this.chaseMomentum + 0.018F);
        } else {
            this.chaseMomentum = Math.max(0.0F, this.chaseMomentum - 0.035F);
        }

        if (Math.abs(this.chaseMomentum - this.getChaseMomentum()) > 0.01F) {
            this.entityData.set(DATA_CHASE_MOMENTUM, this.chaseMomentum);
        }

        AttributeInstance speedAttr = this.getAttribute(Attributes.MOVEMENT_SPEED);
        if (speedAttr != null) {
            speedAttr.removeModifier(CHASE_SPEED_MODIFIER_UUID);
            if (this.chaseMomentum > 0.01F) {
                speedAttr.addTransientModifier(new AttributeModifier(
                        CHASE_SPEED_MODIFIER_UUID,
                        "Shark chase acceleration",
                        this.chaseMomentum * 0.85D,
                        AttributeModifier.Operation.MULTIPLY_TOTAL
                ));
            }
        }
    }

    private void updateSegmentedHitboxes() {
        if (this.bodyParts == null) return;

        float scale = this.getSpeciesRenderScale();
        float yawRad = this.yBodyRot * Mth.DEG_TO_RAD;
        float pitchRad = Mth.clamp(this.getXRot(), -45.0F, 45.0F) * Mth.DEG_TO_RAD;

        double horizCos = Mth.cos(pitchRad);
        double forwardX = -Mth.sin(yawRad) * horizCos;
        double forwardY = -Mth.sin(pitchRad);
        double forwardZ = Mth.cos(yawRad) * horizCos;

        double[] spineOffsets = {0.95D, 0.0D, -0.95D, -1.75D};

        for (int i = 0; i < this.bodyParts.length; i++) {
            CarbonSharkPartEntity part = this.bodyParts[i];
            part.xo = part.getX();
            part.yo = part.getY();
            part.zo = part.getZ();
            part.xOld = part.getX();
            part.yOld = part.getY();
            part.zOld = part.getZ();

            double dist = spineOffsets[i] * scale;
            part.setPos(
                    this.getX() + forwardX * dist,
                    this.getY() + forwardY * dist,
                    this.getZ() + forwardZ * dist
            );
        }
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return switch (this.species) {
            case HELICOPRION_BESSONOWI, HELICOPRION_DAVISII -> SoundEvents.ELDER_GUARDIAN_AMBIENT;
            case EDESTUS, HYBODUS -> SoundEvents.GUARDIAN_AMBIENT;
            case STETHACANTHUS -> SoundEvents.DOLPHIN_AMBIENT_WATER;
            case ORODUS -> SoundEvents.TURTLE_AMBIENT_LAND;
            case TRISTICHIUS -> SoundEvents.COD_AMBIENT;
        };
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return switch (this.species) {
            case HELICOPRION_BESSONOWI, HELICOPRION_DAVISII -> SoundEvents.RAVAGER_HURT;
            case ORODUS -> SoundEvents.TURTLE_HURT;
            default -> SoundEvents.GUARDIAN_HURT;
        };
    }

    @Override
    protected SoundEvent getDeathSound() {
        return switch (this.species) {
            case HELICOPRION_BESSONOWI, HELICOPRION_DAVISII -> SoundEvents.ELDER_GUARDIAN_DEATH;
            default -> SoundEvents.GUARDIAN_DEATH;
        };
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        String id = this.species.id;

        controllers.add(new AnimationController<>(this, "movement", 4, state -> {
            if (this.isDeadOrDying()) {
                state.getController().setAnimationSpeed(1.0D);
                return state.setAndContinue(RawAnimation.begin().thenPlayAndHold("animation." + id + ".death"));
            }
            if (state.isMoving() || this.getDeltaMovement().horizontalDistanceSqr() > 0.002D) {
                double speedMult = 1.0D + (this.getChaseMomentum() * 1.4D);
                state.getController().setAnimationSpeed(speedMult);
                return state.setAndContinue(RawAnimation.begin().thenLoop("animation." + id + ".swim"));
            }
            state.getController().setAnimationSpeed(1.0D);
            return state.setAndContinue(RawAnimation.begin().thenLoop("animation." + id + ".idle"));
        }));

        controllers.add(new AnimationController<>(this, "attack", 2, state -> {
            if (this.attackAnimTicks > 0) {
                return state.setAndContinue(RawAnimation.begin().thenPlay("animation." + id + ".attack"));
            }
            state.getController().forceAnimationReset();
            return PlayState.STOP;
        }));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return this.cache;
    }
}