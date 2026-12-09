package net.ilya.saltanddinnermod.entity.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.entity.custom.SaltLarvaEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class SaltLarvaRenderer extends GeoEntityRenderer<SaltLarvaEntity> {
    public SaltLarvaRenderer(EntityRendererProvider.Context renderManager) {
        super(renderManager, new GeoModel<SaltLarvaEntity>() {
            @Override
            public ResourceLocation getModelResource(SaltLarvaEntity animatable) {
                return new ResourceLocation(Saltanddinnermod.MOD_ID, "geo/salt_larva.geo.json");
            }

            @Override
            public ResourceLocation getTextureResource(SaltLarvaEntity animatable) {
                return new ResourceLocation(Saltanddinnermod.MOD_ID, "textures/entity/salt_larva.png");
            }

            @Override
            public ResourceLocation getAnimationResource(SaltLarvaEntity animatable) {
                return new ResourceLocation(Saltanddinnermod.MOD_ID, "animations/salt_larva.animation.json");
            }
        });
    }

    @Override
    public void render(SaltLarvaEntity entity, float entityYaw, float partialTick, PoseStack poseStack,
                       MultiBufferSource bufferSource, int packedLight) {
        float scale = (entity.getLarvaSize() == 2) ? 1.75F : 0.85F;
        this.shadowRadius = 0.45F * scale;

        poseStack.pushPose();
        poseStack.scale(scale, scale, scale);
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
        poseStack.popPose();
    }
}