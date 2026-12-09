package net.ilya.saltanddinnermod.entity.client;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class ModGeoRenderer<T extends LivingEntity & GeoEntity> extends GeoEntityRenderer<T> {
    public ModGeoRenderer(EntityRendererProvider.Context renderManager, String name, float shadowRadius) {
        super(renderManager, new GeoModel<T>() {
            @Override
            public ResourceLocation getModelResource(T animatable) {
                return new ResourceLocation(Saltanddinnermod.MOD_ID, "geo/" + name + ".geo.json");
            }

            @Override
            public ResourceLocation getTextureResource(T animatable) {
                return new ResourceLocation(Saltanddinnermod.MOD_ID, "textures/entity/" + name + ".png");
            }

            @Override
            public ResourceLocation getAnimationResource(T animatable) {
                return new ResourceLocation(Saltanddinnermod.MOD_ID, "animations/" + name + ".animation.json");
            }
        });
        this.shadowRadius = shadowRadius;
    }
}