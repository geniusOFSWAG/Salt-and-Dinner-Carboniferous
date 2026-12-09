package net.ilya.saltanddinnermod.event;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.worldgen.biome.ModBiomes;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Saltanddinnermod.MOD_ID, value = Dist.CLIENT)
public class CarbonAtmosphereEvents {
    private static float carbonFogFactor = 0.0F;

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;

        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        Level level = mc.level;
        if (player == null || level == null || mc.isPaused()) return;

        boolean inCarbon = level.getBiome(player.blockPosition()).is(ModBiomes.CARBON_BIOME);

        float target = inCarbon ? 1.0F : 0.0F;
        carbonFogFactor = Mth.lerp(0.03F, carbonFogFactor, target);

        if (!inCarbon) return;

        RandomSource random = level.random;
        BlockPos center = player.blockPosition();

        for (int i = 0; i < 4; i++) {
            int dx = random.nextInt(25) - 12;
            int dy = random.nextInt(12) - 4;
            int dz = random.nextInt(25) - 12;
            BlockPos pos = center.offset(dx, dy, dz);

            if (level.getFluidState(pos).is(FluidTags.WATER) && level.isEmptyBlock(pos.above())) {
                level.addParticle(ParticleTypes.BUBBLE_POP,
                        pos.getX() + random.nextDouble(),
                        pos.getY() + 1.02D,
                        pos.getZ() + random.nextDouble(),
                        0.0D, 0.02D, 0.0D);
            } else if (level.isEmptyBlock(pos) && random.nextFloat() < 0.45F) {
                level.addParticle(ParticleTypes.MYCELIUM,
                        pos.getX() + random.nextDouble(),
                        pos.getY() + random.nextDouble(),
                        pos.getZ() + random.nextDouble(),
                        (random.nextDouble() - 0.5D) * 0.01D,
                        0.008D,
                        (random.nextDouble() - 0.5D) * 0.01D);
            }
        }

        if (random.nextInt(160) == 0) {
            double sx = player.getX() + (random.nextDouble() - 0.5D) * 24.0D;
            double sy = player.getY() + (random.nextDouble() - 0.5D) * 6.0D;
            double sz = player.getZ() + (random.nextDouble() - 0.5D) * 24.0D;

            int soundRoll = random.nextInt(4);
            if (soundRoll == 0) {
                level.playLocalSound(sx, sy, sz, SoundEvents.BEE_LOOP, SoundSource.AMBIENT, 0.25F, 0.55F, false);
            } else if (soundRoll == 1) {
                level.playLocalSound(sx, sy, sz, SoundEvents.FROG_AMBIENT, SoundSource.AMBIENT, 0.35F, 0.45F, false);
            } else if (soundRoll == 2) {
                level.playLocalSound(sx, sy, sz, SoundEvents.AZALEA_LEAVES_STEP, SoundSource.AMBIENT, 0.4F, 0.7F, false);
            } else {
                level.playLocalSound(sx, sy, sz, SoundEvents.SNIFFER_IDLE, SoundSource.AMBIENT, 0.3F, 0.5F, false);
            }
        }
    }

    @SubscribeEvent
    public static void onRenderFog(ViewportEvent.RenderFog event) {
        if (carbonFogFactor <= 0.01F) return;

        float defaultStart = event.getNearPlaneDistance();
        float defaultEnd = event.getFarPlaneDistance();

        float carbonStart = Math.min(defaultStart, 18.0F);
        float carbonEnd = Math.min(defaultEnd, 110.0F);

        event.setNearPlaneDistance(Mth.lerp(carbonFogFactor, defaultStart, carbonStart));
        event.setFarPlaneDistance(Mth.lerp(carbonFogFactor, defaultEnd, carbonEnd));
        event.setCanceled(true);
    }
}