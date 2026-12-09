package net.ilya.saltanddinnermod.worldgen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.worldgen.biome.ModSurfaceRules;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.*;

public class ModNoiseGeneratorSettings {

    public static final ResourceKey<NoiseGeneratorSettings> CARBON_OVERWORLD = ResourceKey.create(
            Registries.NOISE_SETTINGS,
            new ResourceLocation(Saltanddinnermod.MOD_ID, "carbon_overworld")
    );

    public static void bootstrap(BootstapContext<NoiseGeneratorSettings> context) {
        NoiseGeneratorSettings baseSettings = NoiseGeneratorSettings.overworld(context, false, false);
        NoiseRouter base = baseSettings.noiseRouter();

        DensityFunction yCoord = DensityFunctions.yClampedGradient(-64, 320, -64.0D, 320.0D);
        DensityFunction cleanFinalDensity = DensityFunctions.rangeChoice(
                yCoord,
                -64.0D,
                60.0D,
                base.finalDensity(),
                base.initialDensityWithoutJaggedness()
        );

        NoiseRouter carbonRouter = new NoiseRouter(
                base.barrierNoise(),
                base.fluidLevelFloodednessNoise(),
                base.fluidLevelSpreadNoise(),
                base.lavaNoise(),
                base.temperature(),
                base.vegetation(),
                base.continents(),
                base.erosion(),
                base.depth(),
                base.ridges(),
                base.initialDensityWithoutJaggedness(),
                cleanFinalDensity,
                base.veinToggle(),
                base.veinRidged(),
                base.veinGap()
        );

        SurfaceRules.RuleSource surfaceRules = SurfaceRules.sequence(
                ModSurfaceRules.makeRules(),
                baseSettings.surfaceRule()
        );

        context.register(CARBON_OVERWORLD, new NoiseGeneratorSettings(
                baseSettings.noiseSettings(),
                baseSettings.defaultBlock(),
                baseSettings.defaultFluid(),
                carbonRouter,
                surfaceRules,
                baseSettings.spawnTarget(),
                baseSettings.seaLevel(),
                baseSettings.disableMobGeneration(),
                baseSettings.aquifersEnabled(),
                baseSettings.oreVeinsEnabled(),
                baseSettings.useLegacyRandomSource()
        ));
    }
}