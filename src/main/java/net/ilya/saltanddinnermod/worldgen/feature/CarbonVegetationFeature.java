package net.ilya.saltanddinnermod.worldgen.feature;

import com.mojang.serialization.Codec;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.block.custom.GiantHorsetailBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

public class CarbonVegetationFeature extends Feature<NoneFeatureConfiguration> {
    public CarbonVegetationFeature(Codec<NoneFeatureConfiguration> codec) {
        super(codec);
    }


    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        BlockState ground = level.getBlockState(origin.below());
        if (!ground.is(BlockTags.DIRT) && !ground.is(net.minecraft.world.level.block.Blocks.MUD)) {
            return false;
        }

        int choice = random.nextInt(10);
        if (choice < 3) {
            placeLepidodendron(level, origin, random);
        } else if (choice < 6) {
            placeSigillaria(level, origin, random);
        } else if (choice < 8) {
            placeCalamitesPatch(level, origin, random);
        } else {
            placeGiantHorsetailPatch(level, origin, random);
        }

        return true;
    }

    private void placeGiantHorsetail(WorldGenLevel level, BlockPos startPos, RandomSource random) {
        int height = 2 + random.nextInt(4);
        BlockState body = Modblocks.GIANT_HORSETAIL.get().defaultBlockState().setValue(GiantHorsetailBlock.TOP, false);
        BlockState top = Modblocks.GIANT_HORSETAIL.get().defaultBlockState().setValue(GiantHorsetailBlock.TOP, true);

        if (!top.canSurvive(level, startPos)) return;

        int placed = 0;
        for (int i = 0; i < height; i++) {
            BlockPos pos = startPos.above(i);
            if (!level.isEmptyBlock(pos)) break;
            level.setBlock(pos, body, 2);
            placed++;
        }
        if (placed > 0) {
            level.setBlock(startPos.above(placed - 1), top, 2);
        }
    }

    private void placeGiantHorsetailPatch(WorldGenLevel level, BlockPos center, RandomSource random) {
        int count = 4 + random.nextInt(4);
        for (int i = 0; i < count; i++) {
            BlockPos target = center.offset(random.nextInt(7) - 3, 0, random.nextInt(7) - 3);
            for (int dy = 2; dy >= -2; dy--) {
                BlockPos pos = target.above(dy);
                BlockState below = level.getBlockState(pos.below());
                if (level.isEmptyBlock(pos) && (below.is(BlockTags.DIRT) || below.is(net.minecraft.world.level.block.Blocks.MUD))) {
                    placeGiantHorsetail(level, pos, random);
                    break;
                }
            }
        }
    }

    private void placeLepidodendron(WorldGenLevel level, BlockPos base, RandomSource random) {
        int height = 10 + random.nextInt(6);
        BlockState log = Modblocks.LEPIDODENDRON_LOG.get().defaultBlockState();
        BlockState leaves = Modblocks.LEPIDODENDRON_LEAVES.get().defaultBlockState()
                .setValue(LeavesBlock.PERSISTENT, true);

        for (int y = 0; y < height; y++) {
            BlockPos pos = base.above(y);
            if (!level.getBlockState(pos).isAir() && y > 0) return;
            level.setBlock(pos, log, 2);
        }

        BlockPos top = base.above(height);
        for (int dx = -2; dx <= 2; dx++) {
            for (int dz = -2; dz <= 2; dz++) {
                for (int dy = -1; dy <= 2; dy++) {
                    if (Math.abs(dx) + Math.abs(dz) + Math.abs(dy) <= 3) {
                        BlockPos leafPos = top.offset(dx, dy, dz);
                        if (level.getBlockState(leafPos).isAir()) {
                            level.setBlock(leafPos, leaves, 2);
                        }
                    }
                }
            }
        }
    }

    private void placeSigillaria(WorldGenLevel level, BlockPos base, RandomSource random) {
        int height = 7 + random.nextInt(5);
        BlockState log = Modblocks.SIGILLARIA_LOG.get().defaultBlockState();
        BlockState leaves = Modblocks.SIGILLARIA_LEAVES.get().defaultBlockState()
                .setValue(LeavesBlock.PERSISTENT, true);

        for (int y = 0; y < height; y++) {
            BlockPos pos = base.above(y);
            if (!level.getBlockState(pos).isAir() && y > 0) return;
            level.setBlock(pos, log, 2);
        }

        BlockPos crown = base.above(height - 1);
        for (int dy = 0; dy <= 2; dy++) {
            int radius = (dy == 1) ? 2 : 1;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dz = -radius; dz <= radius; dz++) {
                    BlockPos leafPos = crown.offset(dx, dy, dz);
                    if (level.getBlockState(leafPos).isAir()) {
                        level.setBlock(leafPos, leaves, 2);
                    }
                }
            }
        }
    }

    private void placeCalamitesPatch(WorldGenLevel level, BlockPos center, RandomSource random) {
        BlockState stalk = Modblocks.CALAMITES_STALK.get().defaultBlockState();
        BlockState fern = Modblocks.CARBON_FERN.get().defaultBlockState();

        for (int i = 0; i < 12; i++) {
            BlockPos pos = center.offset(random.nextInt(7) - 3, 0, random.nextInt(7) - 3);
            if (level.getBlockState(pos).isAir() && level.getBlockState(pos.below()).is(BlockTags.DIRT)) {
                if (random.nextBoolean()) {
                    int h = 4 + random.nextInt(4);
                    for (int y = 0; y < h && level.getBlockState(pos.above(y)).isAir(); y++) {
                        level.setBlock(pos.above(y), stalk, 2);
                    }
                } else {
                    level.setBlock(pos, fern, 2);
                }
            }
        }
    }
}