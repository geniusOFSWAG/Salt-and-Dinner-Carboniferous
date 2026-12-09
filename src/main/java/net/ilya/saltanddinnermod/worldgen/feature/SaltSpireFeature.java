package net.ilya.saltanddinnermod.worldgen.feature;

import com.mojang.serialization.Codec;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.block.custom.PointedSaltBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DripstoneThickness;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

import java.util.ArrayList;
import java.util.List;

public class SaltSpireFeature extends Feature<NoneFeatureConfiguration> {
    public SaltSpireFeature(Codec<NoneFeatureConfiguration> pCodec) {
        super(pCodec);
    }

    @Override
    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
        WorldGenLevel level = context.level();
        BlockPos origin = context.origin();
        RandomSource random = context.random();

        if (random.nextFloat() >= 0.70F) {
            return false;
        }

        BlockPos center = findCaveAir(level, origin);
        if (center == null || center.getY() > 42 || level.canSeeSky(center)) {
            return false;
        }

        int radiusX = 9 + random.nextInt(6);  // 9..14 блоков
        int radiusZ = 9 + random.nextInt(6);  // 9..14 блоков
        int radiusY = 6 + random.nextInt(4);  // 6..9 блоков

        List<BlockPos> ceilingSpots = new ArrayList<>();
        List<BlockPos> floorSpots = new ArrayList<>();

        for (int dx = -radiusX; dx <= radiusX; dx++) {
            for (int dz = -radiusZ; dz <= radiusZ; dz++) {
                double normXZ = (double) (dx * dx) / (radiusX * radiusX) + (double) (dz * dz) / (radiusZ * radiusZ);
                if (normXZ > 1.0D) {
                    continue;
                }

                for (int dy = -radiusY; dy <= radiusY; dy++) {
                    double normXYZ = normXZ + (double) (dy * dy) / (radiusY * radiusY);
                    if (normXYZ > 1.0D) {
                        continue;
                    }

                    BlockPos pos = center.offset(dx, dy, dz);
                    BlockState state = level.getBlockState(pos);

                    if (state.isAir()) {
                        BlockPos above = pos.above();
                        BlockState aboveState = level.getBlockState(above);
                        if (isReplaceableStone(aboveState) || aboveState.is(Modblocks.SALT_BLOCK.get())) {
                            replaceWallWithSalt(level, above, random);
                            ceilingSpots.add(pos);
                        }

                        BlockPos below = pos.below();
                        BlockState belowState = level.getBlockState(below);
                        if (isReplaceableStone(belowState) || belowState.is(Modblocks.SALT_BLOCK.get())) {
                            replaceWallWithSalt(level, below, random);
                            floorSpots.add(pos);
                        }
                    } else if (isReplaceableStone(state) && hasAdjacentAir(level, pos)) {
                        replaceWallWithSalt(level, pos, random);
                    }
                }
            }
        }

        int stalactitesPlaced = 0;
        int stalagmitesPlaced = 0;

        for (BlockPos spot : ceilingSpots) {
            if (random.nextFloat() < 0.70F) {
                int len = 2 + random.nextInt(5); // от 2 до 6 блоков
                if (growSpire(level, spot, Direction.DOWN, len) > 0) {
                    stalactitesPlaced++;
                }
            }
        }

        for (BlockPos spot : floorSpots) {
            float roll = random.nextFloat();
            if (roll < 0.70F) {
                int len = 2 + random.nextInt(4); // от 2 до 5 блоков
                if (growSpire(level, spot, Direction.UP, len) > 0) {
                    stalagmitesPlaced++;
                }
            } else if (roll < 0.85F) {
                if (level.getBlockState(spot).isAir()) {
                    level.setBlock(spot, pickSaltCluster(random), 2);
                }
            }
        }

        return (stalactitesPlaced + stalagmitesPlaced) > 0;
    }

    private BlockPos findCaveAir(WorldGenLevel level, BlockPos origin) {
        if (level.getBlockState(origin).isAir()) {
            return origin;
        }
        for (int dy = 1; dy <= 12; dy++) {
            BlockPos up = origin.above(dy);
            if (up.getY() < level.getMaxBuildHeight() - 8 && level.getBlockState(up).isAir()) {
                return up;
            }
            BlockPos down = origin.below(dy);
            if (down.getY() > level.getMinBuildHeight() + 8 && level.getBlockState(down).isAir()) {
                return down;
            }
        }
        return null;
    }

    private boolean isReplaceableStone(BlockState state) {
        return state.is(BlockTags.BASE_STONE_OVERWORLD)
                || state.is(Blocks.TUFF)
                || state.is(Blocks.CALCITE)
                || state.is(Blocks.GRAVEL);
    }

    private boolean hasAdjacentAir(WorldGenLevel level, BlockPos pos) {
        for (Direction dir : Direction.values()) {
            if (level.getBlockState(pos.relative(dir)).isAir()) {
                return true;
            }
        }
        return false;
    }

    private void replaceWallWithSalt(WorldGenLevel level, BlockPos pos, RandomSource random) {
        float roll = random.nextFloat();
        BlockState chosen;
        if (roll < 0.14F) {
            chosen = Modblocks.BUDDING_SALT_BLOCK.get().defaultBlockState();
        } else if (roll < 0.34F) {
            chosen = Modblocks.SALT_CRYSTAL_BLOCK.get().defaultBlockState();
        } else {
            chosen = Modblocks.SALT_BLOCK.get().defaultBlockState();
        }
        level.setBlock(pos, chosen, 2);
    }

    private int growSpire(WorldGenLevel level, BlockPos start, Direction dir, int maxLength) {
        int placed = 0;
        List<BlockPos> chain = new ArrayList<>();

        for (int i = 0; i < maxLength; i++) {
            BlockPos current = start.relative(dir, i);
            if (!level.getBlockState(current).isAir()) {
                break;
            }
            chain.add(current);
        }

        int total = chain.size();
        for (int i = 0; i < total; i++) {
            DripstoneThickness thickness;
            if (total == 1) {
                thickness = DripstoneThickness.TIP;
            } else if (i == total - 1) {
                thickness = DripstoneThickness.TIP;
            } else if (i == total - 2) {
                thickness = DripstoneThickness.FRUSTUM;
            } else if (i == 0) {
                thickness = DripstoneThickness.BASE;
            } else {
                thickness = DripstoneThickness.MIDDLE;
            }

            BlockState spireState = Modblocks.POINTED_SALT.get().defaultBlockState()
                    .setValue(PointedSaltBlock.TIP_DIRECTION, dir)
                    .setValue(PointedSaltBlock.THICKNESS, thickness);

            level.setBlock(chain.get(i), spireState, 2);
            placed++;
        }

        return placed;
    }

    private BlockState pickSaltCluster(RandomSource random) {
        float r = random.nextFloat();
        if (r < 0.30F) {
            return Modblocks.SMALL_SALT_BUD.get().defaultBlockState();
        } else if (r < 0.60F) {
            return Modblocks.MEDIUM_SALT_BUD.get().defaultBlockState();
        } else if (r < 0.85F) {
            return Modblocks.LARGE_SALT_BUD.get().defaultBlockState();
        } else {
            return Modblocks.SALT_CLUSTER.get().defaultBlockState();
        }
    }
}