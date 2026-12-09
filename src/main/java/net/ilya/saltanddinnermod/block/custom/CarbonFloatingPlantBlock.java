package net.ilya.saltanddinnermod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.WaterlilyBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;

public class CarbonFloatingPlantBlock extends WaterlilyBlock {
    public CarbonFloatingPlantBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected boolean mayPlaceOn(BlockState state, BlockGetter level, BlockPos pos) {
        FluidState fluidState = level.getFluidState(pos);
        FluidState aboveFluid = level.getFluidState(pos.above());
        return fluidState.getType() == Fluids.WATER && aboveFluid.getType() == Fluids.EMPTY;
    }
}