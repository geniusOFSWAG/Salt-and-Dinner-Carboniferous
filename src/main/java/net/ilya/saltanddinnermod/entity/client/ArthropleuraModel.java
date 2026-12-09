package net.ilya.saltanddinnermod.entity.client;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.entity.custom.ArthropleuraEntity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;

public class ArthropleuraModel extends GeoModel<ArthropleuraEntity> {
    @Override
    public ResourceLocation getModelResource(ArthropleuraEntity animatable) {
        return new ResourceLocation(Saltanddinnermod.MOD_ID, "geo/arthropleura.geo.json");
    }

    @Override
    public ResourceLocation getTextureResource(ArthropleuraEntity animatable) {
        return new ResourceLocation(Saltanddinnermod.MOD_ID, "textures/entity/arthropleura.png");
    }

    @Override
    public ResourceLocation getAnimationResource(ArthropleuraEntity animatable) {
        return new ResourceLocation(Saltanddinnermod.MOD_ID, "animations/arthropleura.animation.json");
    }

    @Override
    public void setCustomAnimations(ArthropleuraEntity animatable, long instanceId, AnimationState<ArthropleuraEntity> animationState) {
        super.setCustomAnimations(animatable, instanceId, animationState);

        int activeSegments = Mth.clamp(animatable.getSegmentCount(), 10, 14);
        int taperCount = 6;
        int taperStart = activeSegments - taperCount + 1;

        for (int i = 1; i <= 14; i++) {
            CoreGeoBone seg = getAnimationProcessor().getBone("segment_" + i);
            if (seg != null) {
                boolean isVisible = (i <= activeSegments);
                seg.setHidden(!isVisible);

                if (isVisible) {
                    if (i >= taperStart) {
                        float t = (float) (i - taperStart + 1) / (float) taperCount;
                        float smooth = t * t * (3.0F - 2.0F * t);

                        float scaleX = Mth.lerp(smooth, 1.0F, 0.56F);
                        float scaleY = Mth.lerp(smooth, 1.0F, 0.72F);

                        seg.setScaleX(scaleX);
                        seg.setScaleY(scaleY);
                    } else {
                        seg.setScaleX(1.0F);
                        seg.setScaleY(1.0F);
                    }
                }
            }
        }

        CoreGeoBone tail = getAnimationProcessor().getBone("tail");
        if (tail != null) {
            tail.setHidden(false);
            int missingSegments = 14 - activeSegments;
            tail.setPosZ(-missingSegments * 7.0F);
            tail.setScaleX(0.78F);
            tail.setScaleY(0.84F);
        }
    }
}