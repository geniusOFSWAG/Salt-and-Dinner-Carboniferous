package net.ilya.saltanddinnermod.event;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.effect.ModEffects;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Saltanddinnermod.MOD_ID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onRenderFog(ViewportEvent.RenderFog event) {
        Player player = Minecraft.getInstance().player;
        if (player != null && player.hasEffect(ModEffects.DEHYDRATION.get())) {
            event.setNearPlaneDistance(0.5F);
            event.setFarPlaneDistance(4.5F);
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onComputeFogColor(ViewportEvent.ComputeFogColor event) {
        Player player = Minecraft.getInstance().player;
        if (player != null && player.hasEffect(ModEffects.DEHYDRATION.get())) {
            event.setRed(0.06F);
            event.setGreen(0.05F);
            event.setBlue(0.03F);
        }
    }
}