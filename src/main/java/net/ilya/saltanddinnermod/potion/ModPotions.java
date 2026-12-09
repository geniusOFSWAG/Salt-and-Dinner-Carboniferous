package net.ilya.saltanddinnermod.potion;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.effect.ModEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModPotions {
    public static final DeferredRegister<Potion> POTIONS =
            DeferredRegister.create(ForgeRegistries.POTIONS, Saltanddinnermod.MOD_ID);

    public static final RegistryObject<Potion> SLIMY_POTION = POTIONS.register("slimy_potion",
            () -> new Potion(new MobEffectInstance(ModEffects.SLIMY.get(), 900, 0)));

    public static final RegistryObject<Potion> LONG_SLIMY_POTION = POTIONS.register("long_slimy_potion",
            () -> new Potion("slimy_potion", new MobEffectInstance(ModEffects.SLIMY.get(), 1800, 0)));

    public static final RegistryObject<Potion> DEHYDRATION_POTION = POTIONS.register("dehydration_potion",
            () -> new Potion(new MobEffectInstance(ModEffects.DEHYDRATION.get(), 900, 0)));

    public static final RegistryObject<Potion> LONG_DEHYDRATION_POTION = POTIONS.register("long_dehydration_potion",
            () -> new Potion("dehydration_potion", new MobEffectInstance(ModEffects.DEHYDRATION.get(), 1800, 0)));

    public static void register(IEventBus eventBus) {
        POTIONS.register(eventBus);
    }
}