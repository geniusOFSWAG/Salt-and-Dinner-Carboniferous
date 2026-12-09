package net.ilya.saltanddinnermod.effect;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, Saltanddinnermod.MOD_ID);

    public static final RegistryObject<MobEffect> SLIMY = MOB_EFFECTS.register("slimy",
            () -> new SlimyEffect(MobEffectCategory.HARMFUL, 0x99E633));
    public static final RegistryObject<MobEffect> DEHYDRATION = MOB_EFFECTS.register("dehydration",
            () -> new DehydrationEffect(MobEffectCategory.HARMFUL, 0xE3C58E));
    public static final RegistryObject<MobEffect> OXYGEN_SATURATION = MOB_EFFECTS.register("oxygen_saturation",
            OxygenSaturationEffect::new);

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}