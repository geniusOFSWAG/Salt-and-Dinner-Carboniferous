package net.ilya.saltanddinnermod.worldgen.feature;

import com.mojang.serialization.Codec;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class SigillariaTreeFeature extends Feature<NoneFeatureConfiguration> {
    public SigillariaTreeFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        BlockState ground = level.getBlockState(origin.below());
        if (!ground.is(Blocks.GRASS_BLOCK) && !ground.is(Blocks.DIRT)
                && !ground.is(Blocks.PODZOL) && !ground.is(Blocks.MUD)) {
            return false;
        }
        if (!level.getBlockState(origin.below(2)).isSolid()) {
            return false;
        }
        if (!level.isEmptyBlock(origin)) {
            return false;
        }

        BlockState logVertical = Modblocks.SIGILLARIA_LOG.get().defaultBlockState();
        BlockState leaves = Modblocks.SIGILLARIA_LEAVES.get().defaultBlockState()
                .setValue(LeavesBlock.PERSISTENT, true);

        Direction[] cardinals = {Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST};
        for (Direction dir : cardinals) {
            BlockState rootLog = logVertical.setValue(RotatedPillarBlock.AXIS, dir.getAxis());
            int rootLen = 3 + random.nextInt(2); // 3..4 блока в сторону
            int curY = origin.getY();

            BlockPos collarPos = origin.relative(dir);
            if (canReplace(level, collarPos) && level.getBlockState(collarPos.below()).isSolid()) {
                level.setBlock(collarPos, logVertical, 2);
            }

            for (int step = 1; step <= rootLen; step++) {
                int rx = origin.getX() + dir.getStepX() * step;
                int rz = origin.getZ() + dir.getStepZ() * step;

                BlockPos atCur = new BlockPos(rx, curY, rz);
                if (!level.getBlockState(atCur.below()).isSolid()) {
                    if (level.getBlockState(atCur.below(2)).isSolid()) {
                        curY--;
                    } else {
                        break;
                    }
                } else if (level.getBlockState(atCur).isSolid() && canReplace(level, atCur.above())) {
                    curY++;
                }

                BlockPos placePos = new BlockPos(rx, curY, rz);
                if (canReplace(level, placePos)) {
                    level.setBlock(placePos, rootLog, 2);
                }
            }
        }

        int trunkHeight = 12 + random.nextInt(4);
        level.setBlock(origin.below(), logVertical, 2);

        for (int y = 0; y < trunkHeight; y++) {
            BlockPos p = origin.above(y);
            if (canReplace(level, p)) {
                level.setBlock(p, logVertical, 2);
            } else {
                trunkHeight = y;
                break;
            }
        }

        if (trunkHeight < 8) {
            return true;
        }

        BlockPos forkBase = origin.above(trunkHeight - 1);

        boolean splitAlongX = random.nextBoolean();
        int[] sides = {-1, 1};

        for (int side : sides) {
            int dx = splitAlongX ? side : 0;
            int dz = splitAlongX ? 0 : side;

            BlockPos b1 = forkBase.offset(dx, 1, dz);
            BlockPos b2 = forkBase.offset(dx * 2, 2, dz * 2);
            BlockPos crownBase = forkBase.offset(dx * 3, 3, dz * 3);

            placeLogSafe(level, b1, logVertical);
            placeLogSafe(level, b2, logVertical);
            placeLogSafe(level, crownBase, logVertical);

            int plumeHeight = 6 + random.nextInt(3);

            for (int py = 1; py <= plumeHeight - 2; py++) {
                placeLogSafe(level, crownBase.above(py), logVertical);
            }

            for (int py = 0; py <= plumeHeight; py++) {
                BlockPos layerCenter = crownBase.above(py);
                for (int lx = -1; lx <= 1; lx++) {
                    for (int lz = -1; lz <= 1; lz++) {
                        int manhattan = Math.abs(lx) + Math.abs(lz);

                        if (py == 0) {
                            if (manhattan == 1) {
                                placeLeafSafe(level, layerCenter.offset(lx, 0, lz), leaves);
                            }
                        } else if (py >= 1 && py <= plumeHeight - 2) {
                            if (manhattan == 1 || (manhattan == 2 && random.nextFloat() < 0.55F)) {
                                placeLeafSafe(level, layerCenter.offset(lx, 0, lz), leaves);
                            }
                        } else if (py == plumeHeight - 1) {
                            if (manhattan <= 1) {
                                placeLeafSafe(level, layerCenter.offset(lx, 0, lz), leaves);
                            }
                        } else {
                            if (manhattan == 0) {
                                placeLeafSafe(level, layerCenter, leaves);
                            }
                        }
                    }
                }
            }
        }

        return true;
    }

    private void placeLogSafe(WorldGenLevel level, BlockPos pos, BlockState log) {
        if (canReplace(level, pos)) {
            level.setBlock(pos, log, 2);
        }
    }

    private void placeLeafSafe(WorldGenLevel level, BlockPos pos, BlockState leaves) {
        if (level.isEmptyBlock(pos) || level.getBlockState(pos).is(BlockTags.REPLACEABLE)) {
            level.setBlock(pos, leaves, 2);
        }
    }

    private boolean canReplace(WorldGenLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return state.isAir() || state.is(BlockTags.LEAVES)
                || state.getFluidState().is(FluidTags.WATER) || state.canBeReplaced();
    }
}