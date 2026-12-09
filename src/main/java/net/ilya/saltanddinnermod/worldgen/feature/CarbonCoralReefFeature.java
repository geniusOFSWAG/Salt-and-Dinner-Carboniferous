package net.ilya.saltanddinnermod.worldgen.feature;

import com.mojang.serialization.Codec;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.List;

public class CarbonCoralReefFeature extends Feature<NoneFeatureConfiguration> {
    public CarbonCoralReefFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        if (!level.getFluidState(origin).is(FluidTags.WATER)
                || !level.getFluidState(origin.above(2)).is(FluidTags.WATER)) {
            return false;
        }
        if (!level.getBlockState(origin.below()).isSolid()) {
            return false;
        }

        List<Block> solidCoralBlocks = List.of(
                Modblocks.FAVOSITES_BLOCK.get(),
                Modblocks.LITHOSTROTION_BLOCK.get(),
                Modblocks.SYRINGOPORIDAE_BLOCK.get(),
                Modblocks.SOLENOPORA_BLOCK.get(),
                Modblocks.RUGOSA_BLOCK.get(),
                Modblocks.CANINIA_BLOCK.get(),
                Modblocks.EUGONOPHYLLUM_BLOCK.get(),
                Modblocks.IVANOVIA_BLOCK.get()
        );

        List<Block> surfaceCorals = List.of(
                Modblocks.RUGOSA.get(),
                Modblocks.CANINIA.get(),
                Modblocks.FAVOSITES.get(),
                Modblocks.LITHOSTROTION.get(),
                Modblocks.SYRINGOPORIDAE.get(),
                Modblocks.SOLENOPORA.get(),
                Modblocks.EUGONOPHYLLUM.get(),
                Modblocks.IVANOVIA.get()
        );

        int mounds = 2 + random.nextInt(3);
        for (int m = 0; m < mounds; m++) {
            int offsetX = (m == 0) ? 0 : random.nextInt(9) - 4;
            int offsetZ = (m == 0) ? 0 : random.nextInt(9) - 4;
            BlockPos moundCenter = origin.offset(offsetX, 0, offsetZ);

            while (moundCenter.getY() > level.getMinBuildHeight() + 5
                    && level.getFluidState(moundCenter.below()).is(FluidTags.WATER)) {
                moundCenter = moundCenter.below();
            }
            if (!level.getBlockState(moundCenter.below()).isSolid()) {
                continue;
            }

            Block primaryBlock = solidCoralBlocks.get(random.nextInt(solidCoralBlocks.size()));
            Block secondaryBlock = solidCoralBlocks.get(random.nextInt(solidCoralBlocks.size()));
            Block accentBlock = solidCoralBlocks.get(random.nextInt(solidCoralBlocks.size()));

            int rx = 3 + random.nextInt(4); // радиус 3..6 блоков
            int rz = 3 + random.nextInt(4);
            int maxHeight = 2 + random.nextInt(3); // высота 2..4 блока

            for (int dx = -rx; dx <= rx; dx++) {
                for (int dz = -rz; dz <= rz; dz++) {
                    double normDist = (double) (dx * dx) / (rx * rx) + (double) (dz * dz) / (rz * rz);
                    if (normDist > 1.05D) {
                        continue;
                    }

                    BlockPos colBase = moundCenter.offset(dx, 0, dz);
                    int drop = 0;
                    while (drop < 3 && level.getFluidState(colBase.below()).is(FluidTags.WATER)) {
                        colBase = colBase.below();
                        drop++;
                    }
                    if (!level.getBlockState(colBase.below()).isSolid()) {
                        continue;
                    }

                    if (normDist < 0.85D && random.nextFloat() < 0.75F) {
                        level.setBlock(colBase.below(), Modblocks.LIMESTONE.get().defaultBlockState(), 2);
                    }

                    int colHeight = (int) Math.round(maxHeight * (1.0D - normDist * 0.72D));
                    if (colHeight < 0) colHeight = 0;

                    BlockPos topSurface = colBase;
                    for (int h = 0; h < colHeight; h++) {
                        BlockPos buildPos = colBase.above(h);
                        if (!level.getFluidState(buildPos).is(FluidTags.WATER)
                                || !level.getFluidState(buildPos.above()).is(FluidTags.WATER)) {
                            break;
                        }

                        BlockState bodyState;
                        if (h == 0 && colHeight > 1 && random.nextFloat() < 0.65F) {
                            bodyState = Modblocks.LIMESTONE.get().defaultBlockState();
                        } else {

                            float roll = random.nextFloat();
                            if (roll < 0.45F) {
                                bodyState = primaryBlock.defaultBlockState();
                            } else if (roll < 0.78F) {
                                bodyState = secondaryBlock.defaultBlockState();
                            } else if (roll < 0.92F) {
                                bodyState = accentBlock.defaultBlockState();
                            } else {
                                bodyState = Modblocks.LIMESTONE.get().defaultBlockState();
                            }
                        }

                        level.setBlock(buildPos, bodyState, 2);
                        topSurface = buildPos.above();
                    }

                    if (level.getFluidState(topSurface).is(FluidTags.WATER)
                            && level.getBlockState(topSurface).is(Blocks.WATER)
                            && level.getBlockState(topSurface.below()).isSolid()
                            && random.nextFloat() < 0.58F) {
                        Block deco = surfaceCorals.get(random.nextInt(surfaceCorals.size()));
                        level.setBlock(topSurface, deco.defaultBlockState(), 2);
                    }
                }
            }
        }

        return true;
    }
}