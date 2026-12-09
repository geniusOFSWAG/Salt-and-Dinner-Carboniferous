package net.ilya.saltanddinnermod.worldgen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.block.custom.GiantHorsetailBlock;
import net.minecraft.core.Direction;
import net.minecraft.core.Vec3i;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.random.SimpleWeightedRandomList;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.GeodeBlockSettings;
import net.minecraft.world.level.levelgen.GeodeCrackSettings;
import net.minecraft.world.level.levelgen.GeodeLayerSettings;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.LakeFeature;
import net.minecraft.world.level.levelgen.feature.WeightedPlacedFeature;
import net.minecraft.world.level.levelgen.feature.configurations.*;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class ModConfiguredFeatures {
    public static final ResourceKey<ConfiguredFeature<?, ?>> SALT_ORE_KEY = registerKey("salt_ore");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SALT_GEODE_KEY = registerKey("salt_geode");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SALT_CAVE_SPIRES_KEY = registerKey("salt_cave_spires");
    public static final ResourceKey<ConfiguredFeature<?, ?>> ACID_LAKE_KEY = registerKey("acid_lake");

    public static final ResourceKey<ConfiguredFeature<?, ?>> LEPIDODENDRON_TREE_KEY = registerKey("lepidodendron_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SIGILLARIA_TREE_KEY = registerKey("sigillaria_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> GIANT_HORSETAIL_PATCH_KEY = registerKey("giant_horsetail_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CARBON_VEGETATION_KEY = registerKey("carbon_vegetation");
    public static final ResourceKey<ConfiguredFeature<?, ?>> FALLEN_TREE_KEY = registerKey("fallen_tree");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CARBON_FERN_PATCH_KEY = registerKey("carbon_fern_patch");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CARBON_TALL_FERNS_KEY = registerKey("carbon_tall_ferns");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CARBON_FLOATING_PLANTS_KEY = registerKey("carbon_floating_plants");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CARBON_WATER_PLANTS_KEY = registerKey("carbon_water_plants");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CARBON_STREAM_KEY = registerKey("carbon_stream");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CARBON_MARSH_KEY = registerKey("carbon_marsh");
    public static final ResourceKey<ConfiguredFeature<?, ?>> CARBON_CORAL_REEF_KEY = registerKey("carbon_coral_reef");
    public static final ResourceKey<ConfiguredFeature<?, ?>> SHORELINE_DEBRIS_KEY = registerKey("shoreline_debris");

    public static void bootstrap(BootstapContext<ConfiguredFeature<?, ?>> context) {
        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        register(context, CARBON_CORAL_REEF_KEY, ModFeatures.CARBON_CORAL_REEF_FEATURE.get(), NoneFeatureConfiguration.INSTANCE);

        List<OreConfiguration.TargetBlockState> overworldSaltOres = List.of(
                OreConfiguration.target(stoneReplaceables, Modblocks.SALT_ORE.get().defaultBlockState()),
                OreConfiguration.target(deepslateReplaceables, Modblocks.DEEPSLATE_SALT_ORE.get().defaultBlockState())
        );
        register(context, SALT_ORE_KEY, Feature.ORE, new OreConfiguration(overworldSaltOres, 9));

        register(context, SALT_GEODE_KEY, Feature.GEODE,
                new GeodeConfiguration(
                        new GeodeBlockSettings(
                                BlockStateProvider.simple(Blocks.AIR),
                                BlockStateProvider.simple(Modblocks.SALT_CRYSTAL_BLOCK.get()),
                                BlockStateProvider.simple(Modblocks.BUDDING_SALT_BLOCK.get()),
                                BlockStateProvider.simple(Modblocks.RAW_SALT_BLOCK.get()),
                                BlockStateProvider.simple(Blocks.SMOOTH_BASALT),
                                List.of(
                                        Modblocks.SMALL_SALT_BUD.get().defaultBlockState(),
                                        Modblocks.MEDIUM_SALT_BUD.get().defaultBlockState(),
                                        Modblocks.LARGE_SALT_BUD.get().defaultBlockState(),
                                        Modblocks.SALT_CLUSTER.get().defaultBlockState()
                                ),
                                BlockTags.FEATURES_CANNOT_REPLACE,
                                BlockTags.GEODE_INVALID_BLOCKS
                        ),
                        new GeodeLayerSettings(1.7D, 2.2D, 3.2D, 4.2D),
                        new GeodeCrackSettings(0.95D, 2.0D, 2),
                        0.35D, 0.083D, true,
                        UniformInt.of(4, 6), UniformInt.of(3, 4), UniformInt.of(1, 2),
                        -16, 16, 0.05D, 1
                ));

        register(context, SALT_CAVE_SPIRES_KEY, ModFeatures.SALT_SPIRE_FEATURE.get(), NoneFeatureConfiguration.INSTANCE);

        register(context, ACID_LAKE_KEY, Feature.LAKE,
                new LakeFeature.Configuration(
                        BlockStateProvider.simple(Modblocks.HYDROCHLORIC_ACID_BLOCK.get()),
                        BlockStateProvider.simple(Modblocks.SALT_BLOCK.get())
                ));

        register(context, LEPIDODENDRON_TREE_KEY,
                ModFeatures.LEPIDODENDRON_TREE_FEATURE.get(),
                NoneFeatureConfiguration.INSTANCE);

        register(context, SIGILLARIA_TREE_KEY,
                ModFeatures.SIGILLARIA_TREE_FEATURE.get(),
                NoneFeatureConfiguration.INSTANCE);

        register(context, GIANT_HORSETAIL_PATCH_KEY, Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(
                        16, 5, 3,
                        PlacementUtils.filtered(
                                Feature.BLOCK_COLUMN,
                                new BlockColumnConfiguration(
                                        List.of(
                                                BlockColumnConfiguration.layer(
                                                        UniformInt.of(2, 4),
                                                        BlockStateProvider.simple(Modblocks.GIANT_HORSETAIL.get().defaultBlockState().setValue(GiantHorsetailBlock.TOP, false))
                                                ),
                                                BlockColumnConfiguration.layer(
                                                        ConstantInt.of(1),
                                                        BlockStateProvider.simple(Modblocks.GIANT_HORSETAIL.get().defaultBlockState().setValue(GiantHorsetailBlock.TOP, true))
                                                )
                                        ),
                                        Direction.UP,
                                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                                        true
                                ),
                                BlockPredicate.allOf(
                                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                                        BlockPredicate.anyOf(
                                                BlockPredicate.matchesTag(new Vec3i(0, -1, 0), BlockTags.DIRT),
                                                BlockPredicate.matchesBlocks(new Vec3i(0, -1, 0), Blocks.MUD)
                                        ),
                                        BlockPredicate.solid(new Vec3i(0, -2, 0))
                                )
                        )
                ));

        register(context, CARBON_VEGETATION_KEY, Feature.RANDOM_SELECTOR,
                new RandomFeatureConfiguration(
                        List.of(
                                new WeightedPlacedFeature(
                                        PlacementUtils.inlinePlaced(
                                                context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(LEPIDODENDRON_TREE_KEY)
                                        ), 0.40F),
                                new WeightedPlacedFeature(
                                        PlacementUtils.inlinePlaced(
                                                context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(SIGILLARIA_TREE_KEY)
                                        ), 0.35F),
                                new WeightedPlacedFeature(
                                        PlacementUtils.inlinePlaced(
                                                context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(GIANT_HORSETAIL_PATCH_KEY)
                                        ), 0.25F)
                        ),
                        PlacementUtils.inlinePlaced(
                                context.lookup(Registries.CONFIGURED_FEATURE).getOrThrow(SIGILLARIA_TREE_KEY)
                        )
                ));

        register(context, FALLEN_TREE_KEY, ModFeatures.FALLEN_TREE_FEATURE.get(), NoneFeatureConfiguration.INSTANCE);

        register(context, CARBON_FERN_PATCH_KEY, Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(
                        64, 7, 3,
                        PlacementUtils.onlyWhenEmpty(
                                Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(
                                        new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                                                .add(Modblocks.CARBON_FERN.get().defaultBlockState(), 5)
                                                .add(Modblocks.CALAMITES_STALK.get().defaultBlockState(), 3)
                                                .add(Modblocks.SPHENOPHYLLUM.get().defaultBlockState(), 4)
                                                .add(Modblocks.LYCOPODIOPSIDA.get().defaultBlockState(), 4)
                                                .add(Modblocks.SELAGINELLA.get().defaultBlockState(), 4)
                                                .add(Modblocks.EPIDRYOS.get().defaultBlockState(), 3)
                                                .build())
                                )
                        )
                ));

        register(context, CARBON_TALL_FERNS_KEY, Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(
                        32, 6, 3,
                        PlacementUtils.onlyWhenEmpty(
                                Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(
                                        new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                                                .add(Modblocks.MEDULLOSA.get().defaultBlockState(), 3)
                                                .add(Modblocks.PSARONIUS.get().defaultBlockState(), 3)
                                                .build())
                                )
                        )
                ));

        register(context, CARBON_FLOATING_PLANTS_KEY, Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(
                        24, 6, 2,
                        PlacementUtils.onlyWhenEmpty(
                                Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(BlockStateProvider.simple(Modblocks.ANNULARIA.get()))
                        )
                ));

        register(context, CARBON_WATER_PLANTS_KEY, Feature.RANDOM_PATCH,
                new RandomPatchConfiguration(
                        56, 7, 2,
                        PlacementUtils.filtered(
                                Feature.SIMPLE_BLOCK,
                                new SimpleBlockConfiguration(
                                        new WeightedStateProvider(SimpleWeightedRandomList.<BlockState>builder()
                                                .add(Modblocks.PALAEOCHARA.get().defaultBlockState(), 3)
                                                .add(Modblocks.ASTEROPHYLLITES.get().defaultBlockState(), 3)
                                                .add(Modblocks.CHAROPHYTA.get().defaultBlockState(), 4)
                                                .add(Modblocks.CALAMOSTACHYS.get().defaultBlockState(), 3)
                                                .add(Modblocks.CHALONERIA.get().defaultBlockState(), 2)
                                                .add(Modblocks.DASYCLADALES.get().defaultBlockState(), 3)
                                                .add(Modblocks.RED_ALGAE.get().defaultBlockState(), 3)
                                                .add(Modblocks.ISOETES.get().defaultBlockState(), 3)
                                                .add(Modblocks.EQUISETALES.get().defaultBlockState(), 3)
                                                .add(Modblocks.RUGOSA.get().defaultBlockState(), 3)
                                                .add(Modblocks.FAVOSITES.get().defaultBlockState(), 3)
                                                .add(Modblocks.EUGONOPHYLLUM.get().defaultBlockState(), 3)
                                                .add(Modblocks.IVANOVIA.get().defaultBlockState(), 3)
                                                .add(Modblocks.SYRINGOPORIDAE.get().defaultBlockState(), 3)
                                                .add(Modblocks.LITHOSTROTION.get().defaultBlockState(), 3)
                                                .add(Modblocks.CANINIA.get().defaultBlockState(), 3)
                                                .add(Modblocks.SOLENOPORA.get().defaultBlockState(), 3)
                                                .build())
                                ),
                                BlockPredicate.allOf(
                                        BlockPredicate.matchesBlocks(Blocks.WATER),
                                        BlockPredicate.solid(new Vec3i(0, -1, 0))
                                )
                        )
                ));

        register(context, CARBON_STREAM_KEY, ModFeatures.CARBON_STREAM_FEATURE.get(), NoneFeatureConfiguration.INSTANCE);
        register(context, CARBON_MARSH_KEY, ModFeatures.CARBON_MARSH_FEATURE.get(), NoneFeatureConfiguration.INSTANCE);

        register(context, SHORELINE_DEBRIS_KEY, Feature.SIMPLE_BLOCK,
                new SimpleBlockConfiguration(BlockStateProvider.simple(Modblocks.SHORELINE_DEBRIS.get())));
    }

    public static ResourceKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, new ResourceLocation(Saltanddinnermod.MOD_ID, name));
    }

    private static <FC extends FeatureConfiguration, F extends Feature<FC>> void register(
            BootstapContext<ConfiguredFeature<?, ?>> context,
            ResourceKey<ConfiguredFeature<?, ?>> key,
            F feature,
            FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}