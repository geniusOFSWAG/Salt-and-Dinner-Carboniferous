package net.ilya.saltanddinnermod.worldgen;

import com.mojang.datafixers.util.Pair;
import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.worldgen.biome.ModBiomes;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import net.minecraft.world.level.levelgen.presets.WorldPreset;
import net.minecraft.world.level.levelgen.presets.WorldPresets;

import java.util.List;
import java.util.Map;

public class ModWorldPresets {
    public static final ResourceKey<WorldPreset> CARBON_WORLD = ResourceKey.create(
            Registries.WORLD_PRESET,
            new ResourceLocation(Saltanddinnermod.MOD_ID, "carbon_world")
    );

    public static void bootstrap(BootstapContext<WorldPreset> context) {
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        HolderGetter<DimensionType> dimensionTypes = context.lookup(Registries.DIMENSION_TYPE);
        HolderGetter<NoiseGeneratorSettings> noiseSettings = context.lookup(Registries.NOISE_SETTINGS);
        HolderGetter<MultiNoiseBiomeSourceParameterList> presetLists = context.lookup(Registries.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST);

        Holder<DimensionType> overworldType = dimensionTypes.getOrThrow(BuiltinDimensionTypes.OVERWORLD);
        Holder<NoiseGeneratorSettings> overworldNoise = noiseSettings.getOrThrow(ModNoiseGeneratorSettings.CARBON_OVERWORLD);

        Climate.Parameter fullSpan = Climate.Parameter.span(-1.0F, 1.0F);
        Climate.Parameter zero = Climate.Parameter.point(0.0F);

        Climate.ParameterList<Holder<Biome>> carbonClimate = new Climate.ParameterList<>(List.of(
                Pair.of(Climate.parameters(fullSpan, fullSpan, Climate.Parameter.span(-1.0F, -0.12F), fullSpan, zero, fullSpan, 0.0F),
                        biomes.getOrThrow(ModBiomes.CARBON_SEA)),
                Pair.of(Climate.parameters(fullSpan, Climate.Parameter.span(0.20F, 1.0F), Climate.Parameter.span(-0.12F, 1.0F), fullSpan, zero, fullSpan, 0.0F),
                        biomes.getOrThrow(ModBiomes.CARBON_BIOME)),
                Pair.of(Climate.parameters(fullSpan, Climate.Parameter.span(-0.18F, 0.20F), Climate.Parameter.span(-0.12F, 1.0F), fullSpan, zero, fullSpan, 0.0F),
                        biomes.getOrThrow(ModBiomes.CARBON_UPLAND_FOREST)),
                Pair.of(Climate.parameters(fullSpan, Climate.Parameter.span(-0.34F, -0.18F), Climate.Parameter.span(-0.12F, 0.55F), fullSpan, zero, fullSpan, 0.0F),
                        biomes.getOrThrow(ModBiomes.CARBON_PLAINS)),
                Pair.of(Climate.parameters(fullSpan, Climate.Parameter.span(-1.0F, -0.34F), Climate.Parameter.span(0.15F, 1.0F), fullSpan, zero, fullSpan, 0.0F),
                        biomes.getOrThrow(ModBiomes.CARBON_SEMI_DESERT)),
                Pair.of(Climate.parameters(fullSpan, Climate.Parameter.span(-1.0F, -0.34F), Climate.Parameter.span(-0.12F, 0.15F), fullSpan, zero, fullSpan, 0.0F),
                        biomes.getOrThrow(ModBiomes.CARBON_UPLAND_FOREST))
        ));

        ChunkGenerator carbonOverworld = new NoiseBasedChunkGenerator(
                MultiNoiseBiomeSource.createFromList(carbonClimate),
                overworldNoise
        );

        Holder<DimensionType> netherType = dimensionTypes.getOrThrow(BuiltinDimensionTypes.NETHER);
        Holder<NoiseGeneratorSettings> netherNoise = noiseSettings.getOrThrow(NoiseGeneratorSettings.NETHER);
        ChunkGenerator netherGen = new NoiseBasedChunkGenerator(
                MultiNoiseBiomeSource.createFromPreset(presetLists.getOrThrow(MultiNoiseBiomeSourceParameterLists.NETHER)),
                netherNoise
        );

        Holder<DimensionType> endType = dimensionTypes.getOrThrow(BuiltinDimensionTypes.END);
        Holder<NoiseGeneratorSettings> endNoise = noiseSettings.getOrThrow(NoiseGeneratorSettings.END);
        ChunkGenerator endGen = new NoiseBasedChunkGenerator(
                TheEndBiomeSource.create(biomes),
                endNoise
        );

        context.register(CARBON_WORLD, new WorldPreset(Map.of(
                LevelStem.OVERWORLD, new LevelStem(overworldType, carbonOverworld),
                LevelStem.NETHER, new LevelStem(netherType, netherGen),
                LevelStem.END, new LevelStem(endType, endGen)
        )));
    }
}