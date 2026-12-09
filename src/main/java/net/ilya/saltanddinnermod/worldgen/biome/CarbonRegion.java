package net.ilya.saltanddinnermod.worldgen.biome;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.Region;
import terrablender.api.RegionType;

import java.util.function.Consumer;

public class CarbonRegion extends Region {
    public CarbonRegion(ResourceLocation name, int weight) {
        super(name, RegionType.OVERWORLD, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        Climate.Parameter temp = Climate.Parameter.span(-0.20F, 1.0F);
        Climate.Parameter humidity = Climate.Parameter.span(0.10F, 1.0F);

        Climate.Parameter inlandLowlands = Climate.Parameter.span(0.05F, 0.45F);

        Climate.Parameter flatErosion = Climate.Parameter.span(0.20F, 1.0F);

        Climate.Parameter fullWeirdness = Climate.Parameter.span(-1.0F, 1.0F);
        Climate.Parameter surfaceDepth = Climate.Parameter.point(0.0F);

        this.addBiome(mapper,
                temp,
                humidity,
                inlandLowlands,
                flatErosion,
                fullWeirdness,
                surfaceDepth,
                0.0F,
                ModBiomes.CARBON_BIOME
        );
    }
}