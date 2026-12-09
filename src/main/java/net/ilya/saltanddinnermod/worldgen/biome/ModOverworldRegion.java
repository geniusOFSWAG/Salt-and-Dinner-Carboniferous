package net.ilya.saltanddinnermod.worldgen.biome;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.ParameterUtils.*;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

public class ModOverworldRegion extends Region {
    public ModOverworldRegion(ResourceLocation name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();

        Climate.Parameter fullTemp = Climate.Parameter.span(-0.20F, 1.00F);
        Climate.Parameter fullErosion = Climate.Parameter.span(-1.00F, 1.00F);
        Climate.Parameter fullWeirdness = Climate.Parameter.span(-1.00F, 1.00F);
        Climate.Parameter surfaceDepth = Climate.Parameter.point(0.0F);

        new ParameterPointListBuilder()
                .temperature(fullTemp)
                .humidity(Climate.Parameter.span(-1.00F, 1.00F))
                .continentalness(Climate.Parameter.span(-0.85F, -0.10F))
                .erosion(fullErosion)
                .depth(surfaceDepth)
                .weirdness(fullWeirdness)
                .build().forEach(point -> builder.add(point, ModBiomes.CARBON_SEA));

        new ParameterPointListBuilder()
                .temperature(fullTemp)
                .humidity(Climate.Parameter.span(0.25F, 1.00F))
                .continentalness(Climate.Parameter.span(-0.10F, 1.00F))
                .erosion(fullErosion)
                .depth(surfaceDepth)
                .weirdness(fullWeirdness)
                .build().forEach(point -> builder.add(point, ModBiomes.CARBON_BIOME));

        new ParameterPointListBuilder()
                .temperature(fullTemp)
                .humidity(Climate.Parameter.span(-0.15F, 0.25F))
                .continentalness(Climate.Parameter.span(-0.10F, 1.00F))
                .erosion(fullErosion)
                .depth(surfaceDepth)
                .weirdness(fullWeirdness)
                .build().forEach(point -> builder.add(point, ModBiomes.CARBON_UPLAND_FOREST));

        new ParameterPointListBuilder()
                .temperature(fullTemp)
                .humidity(Climate.Parameter.span(-0.32F, -0.15F))
                .continentalness(Climate.Parameter.span(-0.10F, 0.55F))
                .erosion(fullErosion)
                .depth(surfaceDepth)
                .weirdness(fullWeirdness)
                .build().forEach(point -> builder.add(point, ModBiomes.CARBON_PLAINS));

        new ParameterPointListBuilder()
                .temperature(fullTemp)
                .humidity(Climate.Parameter.span(-1.00F, -0.32F))
                .continentalness(Climate.Parameter.span(0.15F, 1.00F))
                .erosion(fullErosion)
                .depth(surfaceDepth)
                .weirdness(fullWeirdness)
                .build().forEach(point -> builder.add(point, ModBiomes.CARBON_SEMI_DESERT));

        new ParameterPointListBuilder()
                .temperature(fullTemp)
                .humidity(Climate.Parameter.span(-1.00F, -0.32F))
                .continentalness(Climate.Parameter.span(-0.10F, 0.15F))
                .erosion(fullErosion)
                .depth(surfaceDepth)
                .weirdness(fullWeirdness)
                .build().forEach(point -> builder.add(point, ModBiomes.CARBON_UPLAND_FOREST));

        builder.build().forEach(mapper);
    }
}