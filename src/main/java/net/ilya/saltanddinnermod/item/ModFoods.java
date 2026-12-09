package net.ilya.saltanddinnermod.item;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

public class ModFoods {
    public static final FoodProperties RAW_ARTHROPLEURA_MEAT = new FoodProperties.Builder()
            .nutrition(3).saturationMod(0.3f).meat()
            .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 200, 0), 0.6f)
            .build();

    public static final FoodProperties COOKED_ARTHROPLEURA_MEAT = new FoodProperties.Builder()
            .nutrition(8).saturationMod(0.8f).meat()
            .build();

    public static final FoodProperties ARTHROPLEURA_MEAL = new FoodProperties.Builder()
            .nutrition(12).saturationMod(1.0f)
            .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0), 1.0f)
            .build();
}