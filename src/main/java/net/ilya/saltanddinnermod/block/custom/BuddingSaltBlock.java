package net.ilya.saltanddinnermod.block.custom;

import net.ilya.saltanddinnermod.block.Modblocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.AmethystClusterBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BuddingAmethystBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluids;

public class BuddingSaltBlock extends BuddingAmethystBlock {
    private static final Direction[] DIRECTIONS = Direction.values();

    public BuddingSaltBlock(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public void randomTick(BlockState pState, ServerLevel pLevel, BlockPos pPos, RandomSource pRandom) {
        if (pRandom.nextInt(5) == 0) {
            Direction direction = DIRECTIONS[pRandom.nextInt(DIRECTIONS.length)];
            BlockPos blockpos = pPos.relative(direction);
            BlockState blockstate = pLevel.getBlockState(blockpos);
            Block block = null;

            if (canClusterGrowAtState(blockstate)) {
                block = Modblocks.SMALL_SALT_BUD.get();
            } else if (blockstate.is(Modblocks.SMALL_SALT_BUD.get()) && blockstate.getValue(AmethystClusterBlock.FACING) == direction) {
                block = Modblocks.MEDIUM_SALT_BUD.get();
            } else if (blockstate.is(Modblocks.MEDIUM_SALT_BUD.get()) && blockstate.getValue(AmethystClusterBlock.FACING) == direction) {
                block = Modblocks.LARGE_SALT_BUD.get();
            } else if (blockstate.is(Modblocks.LARGE_SALT_BUD.get()) && blockstate.getValue(AmethystClusterBlock.FACING) == direction) {
                block = Modblocks.SALT_CLUSTER.get();
            }

            if (block != null) {
                BlockState newBlockState = block.defaultBlockState()
                        .setValue(AmethystClusterBlock.FACING, direction)
                        .setValue(AmethystClusterBlock.WATERLOGGED, blockstate.getFluidState().getType() == Fluids.WATER);
                pLevel.setBlockAndUpdate(blockpos, newBlockState);
            }
        }
    }
}