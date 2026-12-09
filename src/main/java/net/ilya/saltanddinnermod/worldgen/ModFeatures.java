package net.ilya.saltanddinnermod.worldgen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.worldgen.feature.*;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, Saltanddinnermod.MOD_ID);

    public static final RegistryObject<Feature<NoneFeatureConfiguration>> CARBON_MARSH_FEATURE =
            FEATURES.register("carbon_marsh_feature",
                    () -> new CarbonMarshFeature(NoneFeatureConfiguration.CODEC));

    public static final RegistryObject<Feature<NoneFeatureConfiguration>> SALT_SPIRE_FEATURE =
            FEATURES.register("salt_spire_feature",
                    () -> new SaltSpireFeature(NoneFeatureConfiguration.CODEC));

    public static final RegistryObject<Feature<NoneFeatureConfiguration>> LEPIDODENDRON_TREE_FEATURE =
            FEATURES.register("lepidodendron_tree_feature",
                    () -> new LepidodendronTreeFeature(NoneFeatureConfiguration.CODEC));

    public static final RegistryObject<Feature<NoneFeatureConfiguration>> SIGILLARIA_TREE_FEATURE =
            FEATURES.register("sigillaria_tree_feature",
                    () -> new SigillariaTreeFeature(NoneFeatureConfiguration.CODEC));

    public static final RegistryObject<Feature<NoneFeatureConfiguration>> FALLEN_TREE_FEATURE =
            FEATURES.register("fallen_tree_feature",
                    () -> new FallenTreeFeature(NoneFeatureConfiguration.CODEC));

    public static final RegistryObject<Feature<NoneFeatureConfiguration>> CARBON_STREAM_FEATURE =
            FEATURES.register("carbon_stream_feature",
                    () -> new CarbonStreamFeature(NoneFeatureConfiguration.CODEC));

    public static final RegistryObject<Feature<NoneFeatureConfiguration>> CARBON_CORAL_REEF_FEATURE =
            FEATURES.register("carbon_coral_reef_feature", () -> new CarbonCoralReefFeature(NoneFeatureConfiguration.CODEC));

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }
}