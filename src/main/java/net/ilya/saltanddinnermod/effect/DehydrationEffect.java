package net.ilya.saltanddinnermod.effect;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;

public class DehydrationEffect extends MobEffect {
    public DehydrationEffect(MobEffectCategory pCategory, int pColor) {
        super(pCategory, pColor);
        this.addAttributeModifier(
                Attributes.MOVEMENT_SPEED,
                "7107DE5E-7CE8-4030-940E-514C1F160890",
                -0.35D,
                AttributeModifier.Operation.MULTIPLY_TOTAL
        );
    }

    @Override
    public void applyEffectTick(LivingEntity pLivingEntity, int pAmplifier) {
        if (pLivingEntity instanceof Player player) {
            if (!player.level().isClientSide()) {
                player.causeFoodExhaustion(0.45F * (pAmplifier + 1));
            }

            if (player.level().isClientSide() && player.getRandom().nextFloat() < 0.45F) {
                SoundEvent[] sounds = new SoundEvent[]{
                        SoundEvents.SILVERFISH_AMBIENT,
                        SoundEvents.SILVERFISH_STEP,
                        SoundEvents.SILVERFISH_HURT,
                        SoundEvents.SPIDER_AMBIENT,
                        SoundEvents.SLIME_SQUISH
                };
                SoundEvent sound = sounds[player.getRandom().nextInt(sounds.length)];
                double ox = (player.getRandom().nextDouble() - 0.5D) * 3.0D;
                double oz = (player.getRandom().nextDouble() - 0.5D) * 3.0D;
                float pitch = 0.75F + player.getRandom().nextFloat() * 0.35F;

                player.level().playLocalSound(
                        player.getX() + ox, player.getY(), player.getZ() + oz,
                        sound, SoundSource.HOSTILE, 0.9F, pitch, false
                );
            }
        }
    }

    @Override
    public boolean isDurationEffectTick(int pDuration, int pAmplifier) {
        return pDuration % 20 == 0; // срабатывает ровно раз в секунду
    }
}