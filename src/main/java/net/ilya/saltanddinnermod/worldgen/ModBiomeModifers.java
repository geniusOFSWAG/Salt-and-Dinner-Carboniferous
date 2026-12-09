package net.ilya.saltanddinnermod.worldgen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.worldgen.biome.ModBiomes;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.MiscOverworldPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Set;

public class ModBiomeModifers {
    public static final ResourceKey<BiomeModifier> ADD_SALT_ORE = registerKey("add_salt_ore");
    public static final ResourceKey<BiomeModifier> ADD_SALT_GEODE = registerKey("add_salt_geode");
    public static final ResourceKey<BiomeModifier> ADD_SALT_CAVE_SPIRES = registerKey("add_salt_cave_spires");
    public static final ResourceKey<BiomeModifier> ADD_ACID_LAKE = registerKey("add_acid_lake");
    public static final ResourceKey<BiomeModifier> REMOVE_CARBON_LAVA_LAKES = registerKey("remove_carbon_lava_lakes");
    public static final ResourceKey<BiomeModifier> ADD_SHORELINE_DEBRIS = registerKey("add_shoreline_debris");

    public static void bootstrap(BootstapContext<BiomeModifier> context) {
        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);
        var biomes = context.lookup(Registries.BIOME);

        context.register(ADD_SALT_ORE, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.SALT_ORE_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_ORES
        ));

        context.register(ADD_SALT_GEODE, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.SALT_GEODE_PLACED_KEY)),
                GenerationStep.Decoration.LOCAL_MODIFICATIONS
        ));

        context.register(ADD_SALT_CAVE_SPIRES, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.SALT_CAVE_SPIRES_PLACED_KEY)),
                GenerationStep.Decoration.UNDERGROUND_DECORATION
        ));

        context.register(ADD_ACID_LAKE, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(
                biomes.getOrThrow(BiomeTags.IS_OVERWORLD),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.ACID_LAKE_PLACED_KEY)),
                GenerationStep.Decoration.LAKES
        ));

        context.register(REMOVE_CARBON_LAVA_LAKES, new ForgeBiomeModifiers.RemoveFeaturesBiomeModifier(
                HolderSet.direct(biomes.getOrThrow(ModBiomes.CARBON_BIOME)),
                HolderSet.direct(
                        placedFeatures.getOrThrow(MiscOverworldPlacements.LAKE_LAVA_SURFACE),
                        placedFeatures.getOrThrow(MiscOverworldPlacements.LAKE_LAVA_UNDERGROUND)
                ),
                Set.of(GenerationStep.Decoration.LAKES)
        ));

        context.register(ADD_SHORELINE_DEBRIS, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(
                HolderSet.direct(
                        biomes.getOrThrow(ModBiomes.CARBON_BIOME),
                        biomes.getOrThrow(ModBiomes.CARBON_UPLAND_FOREST),
                        biomes.getOrThrow(ModBiomes.CARBON_PLAINS),
                        biomes.getOrThrow(ModBiomes.CARBON_SEMI_DESERT),
                        biomes.getOrThrow(ModBiomes.CARBON_SEA)
                ),
                HolderSet.direct(placedFeatures.getOrThrow(ModPlacedFeatures.SHORELINE_DEBRIS_PLACED_KEY)),
                GenerationStep.Decoration.VEGETAL_DECORATION
        ));
    }

    private static ResourceKey<BiomeModifier> registerKey(String name) {
        return ResourceKey.create(ForgeRegistries.Keys.BIOME_MODIFIERS,
                new ResourceLocation(Saltanddinnermod.MOD_ID, name));
    }
}