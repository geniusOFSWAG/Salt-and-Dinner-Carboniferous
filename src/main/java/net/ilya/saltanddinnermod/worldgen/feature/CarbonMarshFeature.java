package net.ilya.saltanddinnermod.worldgen.feature;

import com.mojang.serialization.Codec;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.worldgen.biome.ModBiomes;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class CarbonMarshFeature extends Feature<NoneFeatureConfiguration> {
    public CarbonMarshFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();

        if (!level.getBiome(origin).is(ModBiomes.CARBON_BIOME)) {
            return false;
        }

        int groundY = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, origin.getX(), origin.getZ());
        if (groundY < 63 || groundY > 65) {
            return false;
        }
        if (level.getFluidState(new BlockPos(origin.getX(), 62, origin.getZ())).is(FluidTags.WATER)) {
            return false;
        }

        int waterY = 62;
        int rx = 3 + random.nextInt(3);
        int rz = 3 + random.nextInt(3);
        for (int dx = -rx - 1; dx <= rx + 1; dx++) {
            for (int dz = -rz - 1; dz <= rz + 1; dz++) {
                int checkY = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, origin.getX() + dx, origin.getZ() + dz);
                if (checkY < 62 || checkY > 66) {
                    return false;
                }
            }
        }

        for (int dx = -rx; dx <= rx; dx++) {
            for (int dz = -rz; dz <= rz; dz++) {
                double nx = dx / (double) rx;
                double nz = dz / (double) rz;
                double dist = nx * nx + nz * nz;

                int x = origin.getX() + dx;
                int z = origin.getZ() + dz;
                int localY = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, x, z);

                if (dist <= 0.85D) {
                    int bottomY = (dist <= 0.40D) ? waterY - 2 : waterY - 1;

                    for (int y = waterY + 1; y <= localY + 1; y++) {
                        BlockPos p = new BlockPos(x, y, z);
                        if (!level.getBlockState(p).is(BlockTags.LOGS)) {
                            level.setBlock(p, Blocks.AIR.defaultBlockState(), 2);
                        }
                    }

                    for (int y = bottomY + 1; y <= waterY; y++) {
                        level.setBlock(new BlockPos(x, y, z), Blocks.WATER.defaultBlockState(), 2);
                    }

                    BlockPos bedPos = new BlockPos(x, bottomY, z);
                    level.setBlock(bedPos, Blocks.MUD.defaultBlockState(), 2);

                    if (random.nextFloat() < 0.22F && level.getBlockState(bedPos.above()).is(Blocks.WATER)) {
                        level.setBlock(bedPos.above(), random.nextBoolean()
                                ? Modblocks.PALAEOCHARA.get().defaultBlockState()
                                : Modblocks.ASTEROPHYLLITES.get().defaultBlockState(), 2);
                    } else if (random.nextFloat() < 0.14F && level.isEmptyBlock(new BlockPos(x, waterY + 1, z))) {
                        level.setBlock(new BlockPos(x, waterY + 1, z), Blocks.LILY_PAD.defaultBlockState(), 2);
                    }
                } else if (dist <= 1.15D && localY == waterY + 1) {
                    BlockPos shorePos = new BlockPos(x, waterY, z);
                    if (level.getBlockState(shorePos).isSolid()) {
                        level.setBlock(shorePos, Blocks.MUD.defaultBlockState(), 2);
                    }
                }
            }
        }
        return true;
    }
}