package net.ilya.saltanddinnermod.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

public class OxygenSaturationEffect extends MobEffect {
    public OxygenSaturationEffect() {
        super(MobEffectCategory.BENEFICIAL, 0x7DF9FF); // Светло-голубой кислородный цвет
    }

    @Override
    public void applyEffectTick(LivingEntity entity, int amplifier) {
        if (!entity.level().isClientSide()) {
            entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 220, 0, true, false, false));
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 40, 2, true, false, false));
        }
    }

    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return duration % 20 == 0; // Обновляем раз в секунду
    }
}