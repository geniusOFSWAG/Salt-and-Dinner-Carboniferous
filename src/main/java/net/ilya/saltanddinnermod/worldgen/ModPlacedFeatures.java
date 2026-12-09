package net.ilya.saltanddinnermod.worldgen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.world.level.material.Fluids;

import java.util.List;

public class ModPlacedFeatures {
    public static final ResourceKey<PlacedFeature> SALT_ORE_PLACED_KEY = registerKey("salt_ore_placed");
    public static final ResourceKey<PlacedFeature> SALT_GEODE_PLACED_KEY = registerKey("salt_geode_placed");
    public static final ResourceKey<PlacedFeature> SALT_CAVE_SPIRES_PLACED_KEY = registerKey("salt_cave_spires_placed");
    public static final ResourceKey<PlacedFeature> ACID_LAKE_PLACED_KEY = registerKey("acid_lake_placed");
    public static final ResourceKey<PlacedFeature> CARBON_CORAL_REEF_PLACED_KEY = registerKey("carbon_coral_reef_placed");

    public static final ResourceKey<PlacedFeature> CARBON_VEGETATION_PLACED_KEY = registerKey("carbon_vegetation_placed");
    public static final ResourceKey<PlacedFeature> FALLEN_TREE_PLACED_KEY = registerKey("fallen_tree_placed");
    public static final ResourceKey<PlacedFeature> CARBON_FERN_PATCH_PLACED_KEY = registerKey("carbon_fern_patch_placed");
    public static final ResourceKey<PlacedFeature> CARBON_TALL_FERNS_PLACED_KEY = registerKey("carbon_tall_ferns_placed");
    public static final ResourceKey<PlacedFeature> CARBON_FLOATING_PLANTS_PLACED_KEY = registerKey("carbon_floating_plants_placed");
    public static final ResourceKey<PlacedFeature> CARBON_WATER_PLANTS_PLACED_KEY = registerKey("carbon_water_plants_placed");
    public static final ResourceKey<PlacedFeature> CARBON_STREAM_PLACED_KEY = registerKey("carbon_stream_placed");
    public static final ResourceKey<PlacedFeature> CARBON_MARSH_PLACED_KEY = registerKey("carbon_marsh_placed");
    public static final ResourceKey<PlacedFeature> SHORELINE_DEBRIS_PLACED_KEY = registerKey("shoreline_debris_placed");

    public static void bootstrap(BootstapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);

        register(context, CARBON_CORAL_REEF_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CARBON_CORAL_REEF_KEY),
                List.of(RarityFilter.onAverageOnceEvery(4), InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                        BiomeFilter.biome()));

        register(context, SALT_ORE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SALT_ORE_KEY),
                ModOrePlacement.commonOrePlacement(10,
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(-64), VerticalAnchor.absolute(80))));

        register(context, SALT_GEODE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SALT_GEODE_KEY),
                List.of(RarityFilter.onAverageOnceEvery(24), InSquarePlacement.spread(),
                        HeightRangePlacement.uniform(VerticalAnchor.aboveBottom(6), VerticalAnchor.absolute(30)),
                        BiomeFilter.biome()));

        register(context, SALT_CAVE_SPIRES_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.SALT_CAVE_SPIRES_KEY),
                List.of(CountPlacement.of(22), InSquarePlacement.spread(),
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(-56), VerticalAnchor.absolute(48)),
                        BiomeFilter.biome()));

        register(context, ACID_LAKE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.ACID_LAKE_KEY),
                List.of(RarityFilter.onAverageOnceEvery(18), InSquarePlacement.spread(),
                        HeightRangePlacement.uniform(VerticalAnchor.absolute(-50), VerticalAnchor.absolute(35)),
                        BiomeFilter.biome()));

        register(context, CARBON_VEGETATION_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CARBON_VEGETATION_KEY),
                List.of(CountPlacement.of(7), InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG),
                        BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
                                BlockPredicate.ONLY_IN_AIR_PREDICATE,
                                BlockPredicate.anyOf(
                                        BlockPredicate.matchesTag(new Vec3i(0, -1, 0), BlockTags.DIRT),
                                        BlockPredicate.matchesBlocks(new Vec3i(0, -1, 0), Blocks.MUD)
                                ),
                                BlockPredicate.solid(new Vec3i(0, -2, 0))
                        )),
                        BiomeFilter.biome()));

        register(context, FALLEN_TREE_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.FALLEN_TREE_KEY),
                List.of(RarityFilter.onAverageOnceEvery(2), InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                        BiomeFilter.biome()));

        register(context, CARBON_FERN_PATCH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CARBON_FERN_PATCH_KEY),
                List.of(CountPlacement.of(6), InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG),
                        BiomeFilter.biome()));

        register(context, CARBON_TALL_FERNS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CARBON_TALL_FERNS_KEY),
                List.of(CountPlacement.of(4), InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG),
                        BiomeFilter.biome()));

        register(context, CARBON_FLOATING_PLANTS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CARBON_FLOATING_PLANTS_KEY),
                List.of(CountPlacement.of(4), InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG),
                        BiomeFilter.biome()));

        register(context, CARBON_WATER_PLANTS_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CARBON_WATER_PLANTS_KEY),
                List.of(CountPlacement.of(6), InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                        BiomeFilter.biome()));

        register(context, CARBON_STREAM_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CARBON_STREAM_KEY),
                List.of(RarityFilter.onAverageOnceEvery(3), InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                        BiomeFilter.biome()));

        register(context, CARBON_MARSH_PLACED_KEY, configuredFeatures.getOrThrow(ModConfiguredFeatures.CARBON_MARSH_KEY),
                List.of(CountPlacement.of(3), InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.OCEAN_FLOOR_WG),
                        BiomeFilter.biome()));

        BlockPredicate nearWater = BlockPredicate.anyOf(
                BlockPredicate.matchesFluids(new Vec3i(1, -1, 0), Fluids.WATER),
                BlockPredicate.matchesFluids(new Vec3i(-1, -1, 0), Fluids.WATER),
                BlockPredicate.matchesFluids(new Vec3i(0, -1, 1), Fluids.WATER),
                BlockPredicate.matchesFluids(new Vec3i(0, -1, -1), Fluids.WATER),
                BlockPredicate.matchesFluids(new Vec3i(2, -1, 0), Fluids.WATER),
                BlockPredicate.matchesFluids(new Vec3i(-2, -1, 0), Fluids.WATER),
                BlockPredicate.matchesFluids(new Vec3i(0, -1, 2), Fluids.WATER),
                BlockPredicate.matchesFluids(new Vec3i(0, -1, -2), Fluids.WATER)
        );

        register(context, SHORELINE_DEBRIS_PLACED_KEY,
                configuredFeatures.getOrThrow(ModConfiguredFeatures.SHORELINE_DEBRIS_KEY),
                List.of(
                        CountPlacement.of(10),
                        InSquarePlacement.spread(),
                        HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE_WG),
                        BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
                                BlockPredicate.ONLY_IN_AIR_PREDICATE,
                                BlockPredicate.solid(new Vec3i(0, -1, 0)),
                                nearWater
                        )),
                        BiomeFilter.biome()
                ));
    }

    private static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, new ResourceLocation(Saltanddinnermod.MOD_ID, name));
    }

    private static void register(BootstapContext<PlacedFeature> context, ResourceKey<PlacedFeature> key,
                                 Holder<ConfiguredFeature<?, ?>> configuration, List<PlacementModifier> modifiers) {
        context.register(key, new PlacedFeature(configuration, List.copyOf(modifiers)));
    }
}