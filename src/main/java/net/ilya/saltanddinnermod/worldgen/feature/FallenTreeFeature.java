package net.ilya.saltanddinnermod.worldgen.feature;

import com.mojang.serialization.Codec;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.worldgen.biome.ModBiomes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class FallenTreeFeature extends Feature<NoneFeatureConfiguration> {
    public FallenTreeFeature(Codec<NoneFeatureConfiguration> codec) {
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

        int y = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, origin.getX(), origin.getZ());
        BlockPos start = new BlockPos(origin.getX(), y, origin.getZ());

        if (!level.getBiome(start).is(ModBiomes.CARBON_BIOME)) {
            return false;
        }

        if (random.nextFloat() < 0.45F) {
            return placeGiantFallenLepidodendron(level, start, random);
        }

        BlockState below = level.getBlockState(start.below());
        if (!below.isSolid() || below.is(BlockTags.LEAVES)) {
            return false;
        }

        BlockState baseLog = random.nextBoolean()
                ? Modblocks.LEPIDODENDRON_LOG.get().defaultBlockState()
                : Modblocks.SIGILLARIA_LOG.get().defaultBlockState();

        int length = 3 + random.nextInt(3);
        Direction dir = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        BlockState logState = baseLog.setValue(RotatedPillarBlock.AXIS, dir.getAxis());

        for (int i = 0; i < length; i++) {
            BlockPos checkPos = start.relative(dir, i);
            if (!level.getBiome(checkPos).is(ModBiomes.CARBON_BIOME)) return false;
            BlockState support = level.getBlockState(checkPos.below());
            if (!support.isSolid() || support.is(BlockTags.LEAVES)) return false;
        }

        for (int i = 0; i < length; i++) {
            BlockPos logPos = start.relative(dir, i);
            if (canPlaceLog(level, logPos)) {
                level.setBlock(logPos, logState, 2);
                if (level.isEmptyBlock(logPos.above()) && random.nextFloat() < 0.35F) {
                    level.setBlock(logPos.above(), Blocks.MOSS_CARPET.defaultBlockState(), 2);
                }
            }
        }
        return true;
    }

    private boolean placeGiantFallenLepidodendron(WorldGenLevel level, BlockPos start, RandomSource random) {
        Direction dir = Direction.Plane.HORIZONTAL.getRandomDirection(random);
        Direction sideDir = dir.getClockWise();
        int length = 5 + random.nextInt(3); // 5..7 блоков в длину

        BlockState log = Modblocks.LEPIDODENDRON_LOG.get().defaultBlockState()
                .setValue(RotatedPillarBlock.AXIS, dir.getAxis());

        for (int i = 0; i < length; i++) {
            for (int w = 0; w <= 1; w++) {
                BlockPos base = start.relative(dir, i).relative(sideDir, w);
                if (!level.getBiome(base).is(ModBiomes.CARBON_BIOME)) return false;
                BlockState below = level.getBlockState(base.below());
                if (!below.isSolid() || below.is(BlockTags.LEAVES) || below.is(BlockTags.LOGS)) {
                    return false;
                }
            }
        }

        for (int i = 0; i < length; i++) {
            for (int w = 0; w <= 1; w++) {
                for (int h = 0; h <= 1; h++) {
                    // На самом конце (i == length - 1) делаем скошенный облом ствола
                    if (i == length - 1 && h == 1 && random.nextBoolean()) continue;

                    BlockPos p = start.relative(dir, i).relative(sideDir, w).above(h);
                    if (canPlaceLog(level, p)) {
                        level.setBlock(p, log, 2);
                    }
                }
                BlockPos topPos = start.relative(dir, i).relative(sideDir, w).above(2);
                if (level.isEmptyBlock(topPos)) {
                    float r = random.nextFloat();
                    if (r < 0.45F) {
                        level.setBlock(topPos, Blocks.MOSS_CARPET.defaultBlockState(), 2);
                    } else if (r < 0.60F) {
                        level.setBlock(topPos, Modblocks.CARBON_FERN.get().defaultBlockState(), 2);
                    }
                }
            }
        }

        BlockPos[] rootTips = {
                start.relative(sideDir, -1),
                start.relative(sideDir, 2),
                start.relative(sideDir, -1).above(1),
                start.relative(sideDir, 2).above(1)
        };
        for (BlockPos rp : rootTips) {
            if (random.nextFloat() < 0.7F && canPlaceLog(level, rp) && level.getBlockState(rp.below()).isSolid()) {
                level.setBlock(rp, log, 2);
            }
        }
        return true;
    }

    private boolean canPlaceLog(WorldGenLevel level, BlockPos pos) {
        BlockState existing = level.getBlockState(pos);
        return existing.isAir() || existing.getFluidState().is(FluidTags.WATER)
                || existing.is(BlockTags.REPLACEABLE) || existing.is(BlockTags.LEAVES);
    }
}