package net.ilya.saltanddinnermod.block.custom;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class BlackSmokerBlock extends Block {

    public BlackSmokerBlock(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        double cx = pos.getX() + 0.5D;
        double cz = pos.getZ() + 0.5D;

        for (int dy = 1; dy <= 3; dy++) {
            BlockPos above = pos.above(dy);
            if (level.getBlockState(above).isSolidRender(level, above)) {
                break;
            }

            int count = (dy == 1) ? 3 : (dy == 2 ? 2 : 1);
            for (int i = 0; i < count; i++) {
                double ox = (random.nextDouble() - 0.5D) * (0.28D + dy * 0.12D);
                double oz = (random.nextDouble() - 0.5D) * (0.28D + dy * 0.12D);
                double y = pos.getY() + dy + random.nextDouble() * 0.45D;

                level.addAlwaysVisibleParticle(
                        ParticleTypes.SQUID_INK,
                        true,
                        cx + ox, y, cz + oz,
                        (random.nextDouble() - 0.5D) * 0.02D,
                        0.06D + random.nextDouble() * 0.03D,
                        (random.nextDouble() - 0.5D) * 0.02D
                );
            }

            if (dy == 1 && random.nextFloat() < 0.65F) {
                level.addAlwaysVisibleParticle(
                        ParticleTypes.LARGE_SMOKE,
                        true,
                        cx + (random.nextDouble() - 0.5D) * 0.25D,
                        pos.getY() + 1.05D,
                        cz + (random.nextDouble() - 0.5D) * 0.25D,
                        0.0D, 0.08D, 0.0D
                );
            }
        }
    }
}