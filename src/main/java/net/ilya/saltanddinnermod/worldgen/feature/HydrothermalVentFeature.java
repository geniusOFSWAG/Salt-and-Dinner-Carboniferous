package net.ilya.saltanddinnermod.worldgen.feature;

import com.mojang.serialization.Codec;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.block.custom.PointedSaltBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DripstoneThickness;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class HydrothermalVentFeature extends Feature<NoneFeatureConfiguration> {

    public HydrothermalVentFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> ctx) {
        WorldGenLevel level = ctx.level();
        BlockPos origin = ctx.origin();
        RandomSource random = ctx.random();

        if (!level.getFluidState(origin).is(FluidTags.WATER)) {
            return false;
        }
        if (!level.getBlockState(origin.below()).isSolid()) {
            return false;
        }

        int height = 2 + random.nextInt(4);

        for (Direction dir : Direction.Plane.HORIZONTAL) {
            BlockPos side = origin.relative(dir);
            if (level.getFluidState(side).is(FluidTags.WATER)) {
                level.setBlock(side, pickVentBlock(random), 2);
                if (random.nextBoolean() && level.getFluidState(side.above()).is(FluidTags.WATER)) {
                    level.setBlock(side.above(), pickVentBlock(random), 2);
                }
            }
        }

        for (int y = 0; y < height - 1; y++) {
            BlockPos p = origin.above(y);
            if (level.getFluidState(p).is(FluidTags.WATER)) {
                level.setBlock(p, pickVentBlock(random), 2);
            }
        }

        BlockPos top = origin.above(height - 1);
        if (level.getFluidState(top).is(FluidTags.WATER)) {
            level.setBlock(top, Modblocks.BLACK_SMOKER.get().defaultBlockState(), 2);
        }

        int stalagmites = 3 + random.nextInt(5);
        for (int i = 0; i < stalagmites; i++) {
            int dx = random.nextInt(7) - 3;
            int dz = random.nextInt(7) - 3;
            if (Math.abs(dx) <= 1 && Math.abs(dz) <= 1) continue;

            BlockPos base = origin.offset(dx, 0, dz);
            for (int dy = 2; dy >= -2; dy--) {
                BlockPos check = base.above(dy);
                if (level.getFluidState(check).is(FluidTags.WATER) && level.getBlockState(check.below()).isSolid()) {
                    placeSaltStalagmite(level, check, 1 + random.nextInt(3));
                    break;
                }
            }
        }

        return true;
    }

    private BlockState pickVentBlock(RandomSource random) {
        float r = random.nextFloat();
        if (r < 0.22F) return Modblocks.SALT_ORE.get().defaultBlockState();
        if (r < 0.50F) return Modblocks.SALT_BLOCK.get().defaultBlockState();
        return Blocks.ANDESITE.defaultBlockState();
    }

    private void placeSaltStalagmite(WorldGenLevel level, BlockPos base, int h) {
        for (int i = 0; i < h; i++) {
            BlockPos p = base.above(i);
            if (!level.getFluidState(p).is(FluidTags.WATER)) break;

            DripstoneThickness thickness;
            if (i == h - 1) {
                thickness = DripstoneThickness.TIP;
            } else if (i == h - 2) {
                thickness = DripstoneThickness.FRUSTUM;
            } else {
                thickness = DripstoneThickness.BASE;
            }

            BlockState state = Modblocks.POINTED_SALT.get().defaultBlockState()
                    .setValue(PointedSaltBlock.TIP_DIRECTION, Direction.UP)
                    .setValue(PointedSaltBlock.THICKNESS, thickness);
            level.setBlock(p, state, 2);
        }
    }
}