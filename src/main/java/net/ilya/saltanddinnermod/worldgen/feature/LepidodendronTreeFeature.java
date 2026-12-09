package net.ilya.saltanddinnermod.worldgen.feature;

import com.mojang.serialization.Codec;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class LepidodendronTreeFeature extends Feature<NoneFeatureConfiguration> {
    public LepidodendronTreeFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        for (int dx = -1; dx <= 2; dx++) {
            for (int dz = -1; dz <= 2; dz++) {
                BlockState ground = level.getBlockState(origin.offset(dx, -1, dz));
                if (!ground.is(Blocks.GRASS_BLOCK) && !ground.is(Blocks.DIRT)
                        && !ground.is(Blocks.PODZOL) && !ground.is(Blocks.MUD)) {
                    return false;
                }
                BlockState subGround = level.getBlockState(origin.offset(dx, -2, dz));
                if (!subGround.isSolid()) {
                    return false;
                }
            }
        }

        BlockState log = Modblocks.LEPIDODENDRON_LOG.get().defaultBlockState();
        BlockState leaves = Modblocks.LEPIDODENDRON_LEAVES.get().defaultBlockState()
                .setValue(LeavesBlock.PERSISTENT, true);

        int height = 15 + random.nextInt(7);

        int[][] buttresses = {
                {-1, 0}, {-1, 1}, {2, 0}, {2, 1},
                {0, -1}, {1, -1}, {0, 2}, {1, 2}
        };
        for (int[] b : buttresses) {
            int rootTop = 2 + random.nextInt(3);
            placeRootColumn(level, origin.offset(b[0], 0, b[1]), rootTop, log);

            if (random.nextFloat() < 0.70F) {
                int ox = b[0] + Integer.compare(b[0], 0);
                int oz = b[1] + Integer.compare(b[1], 0);
                placeRootColumn(level, origin.offset(ox, 0, oz), 1, log);
            }
        }

        int bendX = 0;
        int bendZ = 0;
        for (int y = 0; y < height; y++) {
            if (y == height - 5) {
                bendX = random.nextInt(3) - 1;
                bendZ = random.nextInt(3) - 1;
            }
            for (int dx = 0; dx <= 1; dx++) {
                for (int dz = 0; dz <= 1; dz++) {
                    BlockPos p = origin.offset(dx + bendX, y, dz + bendZ);
                    if (canReplace(level, p)) {
                        level.setBlock(p, log, 2);
                    }
                }
            }
        }


        BlockPos top = origin.offset(bendX, height, bendZ);
        int[][] branches = {{-2, -2}, {3, -2}, {-2, 3}, {3, 3}};
        for (int[] br : branches) {
            int brLen = 3 + random.nextInt(2);
            for (int step = 1; step <= brLen; step++) {
                BlockPos bp = top.offset((br[0] * step) / brLen, step - 1, (br[1] * step) / brLen);
                if (canReplace(level, bp)) {
                    level.setBlock(bp, log, 2);
                }
                if (step >= brLen - 1) {
                    placeLeafCluster(level, bp, 2, leaves, random);
                }
            }
        }
        placeLeafCluster(level, top.above(2), 3, leaves, random);
        return true;
    }

    private void placeRootColumn(WorldGenLevel level, BlockPos basePos, int rootTop, BlockState log) {
        int solidDepth = -1;
        for (int depth = 1; depth <= 3; depth++) {
            BlockState belowState = level.getBlockState(basePos.below(depth));
            if (belowState.isSolid() && !belowState.is(BlockTags.LEAVES)) {
                solidDepth = depth;
                break;
            }
        }
        if (solidDepth == -1) {
            return;
        }

        for (int y = 0; y < rootTop; y++) {
            BlockPos p = basePos.above(y);
            if (canReplace(level, p)) {
                level.setBlock(p, log, 2);
            }
        }

        for (int depth = 1; depth <= solidDepth; depth++) {
            BlockPos belowPos = basePos.below(depth);
            BlockState belowState = level.getBlockState(belowPos);
            if (belowState.getFluidState().is(FluidTags.WATER) || belowState.isAir() || belowState.canBeReplaced()) {
                level.setBlock(belowPos, log, 2);
            } else if (belowState.isSolid()) {
                level.setBlock(belowPos, log, 2);
                break;
            }
        }
    }

    private void placeLeafCluster(WorldGenLevel level, BlockPos center, int radius, BlockState leaves, RandomSource random) {
        for (int dy = -1; dy <= 2; dy++) {
            int r = radius - Math.abs(dy);
            for (int dx = -r; dx <= r + 1; dx++) {
                for (int dz = -r; dz <= r + 1; dz++) {
                    if (dx * dx + dz * dz <= (r + 1) * (r + 1) && random.nextFloat() < 0.88F) {
                        BlockPos lp = center.offset(dx, dy, dz);
                        if (level.isEmptyBlock(lp)) {
                            level.setBlock(lp, leaves, 2);
                        }
                    }
                }
            }
        }
    }

    private boolean canReplace(WorldGenLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.isAir() || state.is(BlockTags.LEAVES) || state.canBeReplaced();
    }
}