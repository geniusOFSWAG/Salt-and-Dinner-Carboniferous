package net.ilya.saltanddinnermod.worldgen.feature;

import com.mojang.serialization.Codec;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.worldgen.biome.ModBiomes;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class CarbonStreamFeature extends Feature<NoneFeatureConfiguration> {
    public CarbonStreamFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos start = context.origin();

        if (!level.getBiome(start).is(ModBiomes.CARBON_BIOME)) {
            return false;
        }

        int groundY = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, start.getX(), start.getZ());
        if (groundY < 63 || groundY > 66) {
            return false;
        }
        if (level.getFluidState(new BlockPos(start.getX(), 62, start.getZ())).is(FluidTags.WATER)) {
            return false;
        }

        float angle = random.nextFloat() * ((float) Math.PI * 2F);
        double curX = start.getX();
        double curZ = start.getZ();
        int length = 24 + random.nextInt(18);
        int waterLevel = 62;

        for (int step = 0; step < length; step++) {
            angle += (random.nextFloat() - 0.5F) * 0.4F;
            curX += Mth.cos(angle);
            curZ += Mth.sin(angle);

            int cx = Mth.floor(curX);
            int cz = Mth.floor(curZ);
            int radius = 2;

            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    double distSq = dx * dx + dz * dz;
                    if (distSq <= radius * radius + 0.5D) {
                        int x = cx + dx;
                        int z = cz + dz;

                        int localGround = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, x, z);
                        if (localGround < 60 || localGround > 66) {
                            continue;
                        }

                        int depth = (distSq <= 1.2D) ? 2 : 1;
                        int bottomY = waterLevel - depth;

                        if (!level.getBlockState(new BlockPos(x, bottomY - 1, z)).isSolid()) {
                            continue;
                        }

                        for (int y = waterLevel + 1; y <= localGround + 1; y++) {
                            BlockPos airPos = new BlockPos(x, y, z);
                            BlockState st = level.getBlockState(airPos);
                            if (!st.is(BlockTags.LOGS) && !st.is(BlockTags.LEAVES)) {
                                level.setBlock(airPos, Blocks.AIR.defaultBlockState(), 2);
                            }
                        }

                        for (int y = bottomY + 1; y <= waterLevel; y++) {
                            level.setBlock(new BlockPos(x, y, z), Blocks.WATER.defaultBlockState(), 2);
                        }

                        BlockPos bedPos = new BlockPos(x, bottomY, z);
                        level.setBlock(bedPos, random.nextFloat() < 0.65F
                                ? Blocks.SAND.defaultBlockState()
                                : Blocks.MUD.defaultBlockState(), 2);

                        BlockPos plantPos = bedPos.above();
                        if (level.getBlockState(plantPos).is(Blocks.WATER) && random.nextFloat() < 0.22F) {
                            level.setBlock(plantPos, random.nextBoolean()
                                    ? Modblocks.PALAEOCHARA.get().defaultBlockState()
                                    : Modblocks.ASTEROPHYLLITES.get().defaultBlockState(), 2);
                        }
                    }
                }
            }
        }
        return true;
    }
}