package net.ilya.saltanddinnermod.entity.custom;

import net.ilya.saltanddinnermod.effect.ModEffects;
import net.ilya.saltanddinnermod.entity.ModEntities;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.*;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

public class KingLarvaEntity extends Monster implements GeoEntity {
    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.translatable("entity.saltanddinnermod.king_larva"),
            BossEvent.BossBarColor.GREEN,
            BossEvent.BossBarOverlay.PROGRESS
    );
    private int slamAnimTicks = 0;

    public KingLarvaEntity(EntityType<? extends Monster> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.xpReward = 120;
        this.setMaxUpStep(1.5F);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new FloatGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.0D, true));
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 0.7D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 16.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, LivingEntity.class, 10, true, false,
                target -> !(target instanceof SaltLarvaEntity) && !(target instanceof KingLarvaEntity)));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 250.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.22D)
                .add(Attributes.ATTACK_DAMAGE, 12.0D)
                .add(Attributes.ARMOR, 8.0D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0D)
                .add(Attributes.FOLLOW_RANGE, 32.0D);
    }

    // Иммунитет к яду и эффекту склизкости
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
        if (this.slamAnimTicks > 0) {
            this.slamAnimTicks--;
        }
        if (!this.level().isClientSide) {
            this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
        }
    }

    @Override
    public boolean hurt(DamageSource pSource, float pAmount) {
        boolean isHurt = super.hurt(pSource, pAmount);
        if (isHurt && !this.level().isClientSide) {
            if (this.random.nextFloat() < 0.55F) {
                int count = 1 + this.random.nextInt(2);
                for (int i = 0; i < count; i++) {
                    SaltLarvaEntity larva = ModEntities.SALT_LARVA.get().create(this.level());
                    if (larva != null) {
                        double offsetX = (this.random.nextDouble() - 0.5D) * 2.5D;
                        double offsetZ = (this.random.nextDouble() - 0.5D) * 2.5D;
                        larva.setLarvaSize(1, true);
                        larva.moveTo(this.getX() + offsetX, this.getY() + 1.5D, this.getZ() + offsetZ,
                                this.random.nextFloat() * 360F, 0);
                        larva.setDeltaMovement(offsetX * 0.3D, 0.35D, offsetZ * 0.3D);
                        this.level().addFreshEntity(larva);
                    }
                }
                this.playSound(SoundEvents.SLIME_SQUISH, 1.4F, 0.7F);
            }

            if (pSource.getEntity() instanceof LivingEntity attacker) {
                attacker.addEffect(new MobEffectInstance(ModEffects.SLIMY.get(), 140, 0), this);
            }
        }
        return isHurt;
    }

    @Override
    public boolean doHurtTarget(Entity pEntity) {
        this.slamAnimTicks = 18;
        if (super.doHurtTarget(pEntity)) {
            if (pEntity instanceof LivingEntity living) {
                living.addEffect(new MobEffectInstance(ModEffects.SLIMY.get(), 180, 0), this);
            }
            return true;
        }
        return false;
    }

    @Override
    public void startSeenByPlayer(ServerPlayer pServerPlayer) {
        super.startSeenByPlayer(pServerPlayer);
        this.bossEvent.addPlayer(pServerPlayer);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer pServerPlayer) {
        super.stopSeenByPlayer(pServerPlayer);
        this.bossEvent.removePlayer(pServerPlayer);
    }

    @Override
    public MobType getMobType() {
        return MobType.ARTHROPOD;
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.RAVAGER_AMBIENT;
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource pDamageSource) {
        return SoundEvents.SLIME_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.ENDER_DRAGON_GROWL;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "movement", 5, state ->
                state.setAndContinue(RawAnimation.begin().thenLoop("animation.king_larva.move"))));

        controllers.add(new AnimationController<>(this, "attack", 2, state -> {
            if (this.slamAnimTicks > 0) {
                return state.setAndContinue(RawAnimation.begin().thenPlay("animation.king_larva.slam"));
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