package net.ilya.saltanddinnermod;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.logging.LogUtils;
import com.mojang.math.Axis;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.effect.ModEffects;
import net.ilya.saltanddinnermod.entity.ModEntities;
import net.ilya.saltanddinnermod.entity.client.ArthropleuraModel;
import net.ilya.saltanddinnermod.entity.client.SaltLarvaRenderer;
import net.ilya.saltanddinnermod.entity.custom.*;
import net.ilya.saltanddinnermod.event.ModEventBusEvents;
import net.ilya.saltanddinnermod.fluid.ModFluidTypes;
import net.ilya.saltanddinnermod.fluid.ModFluids;
import net.ilya.saltanddinnermod.item.ModCreativeModTabs;
import net.ilya.saltanddinnermod.item.Moditems;
import net.ilya.saltanddinnermod.potion.ModPotions;
import net.ilya.saltanddinnermod.util.BetterBrewingRecipe;
import net.ilya.saltanddinnermod.worldgen.ModFeatures;
import net.ilya.saltanddinnermod.worldgen.biome.CarbonRegion;
import net.ilya.saltanddinnermod.worldgen.biome.ModOverworldRegion;
import net.ilya.saltanddinnermod.worldgen.biome.ModSurfaceRules;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.WaterAnimal;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import software.bernie.geckolib.GeckoLib;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;

@Mod(Saltanddinnermod.MOD_ID)
public class Saltanddinnermod {
    public static final String MOD_ID = "saltanddinnermod";
    private static final Logger LOGGER = LogUtils.getLogger();

    public Saltanddinnermod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        GeckoLib.initialize();

        ModEntities.register(modEventBus);
        ModCreativeModTabs.register(modEventBus);
        Moditems.register(modEventBus);
        Modblocks.register(modEventBus);
        ModFluidTypes.register(modEventBus);
        ModFluids.register(modEventBus);
        ModEffects.register(modEventBus);
        ModPotions.register(modEventBus);
        ModFeatures.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(ModEventBusEvents::registerAttributes);
        modEventBus.addListener(ModEventBusEvents::registerSpawnPlacements);

        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            Regions.register(new CarbonRegion(new ResourceLocation(MOD_ID, "overworld"), 4));
            SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.OVERWORLD, MOD_ID, ModSurfaceRules.makeRules());

            BrewingRecipeRegistry.addRecipe(new BetterBrewingRecipe(
                    Potions.AWKWARD, Items.SLIME_BALL, ModPotions.SLIMY_POTION.get()));
            BrewingRecipeRegistry.addRecipe(new BetterBrewingRecipe(
                    ModPotions.SLIMY_POTION.get(), Items.REDSTONE, ModPotions.LONG_SLIMY_POTION.get()));

            BrewingRecipeRegistry.addRecipe(new BetterBrewingRecipe(
                    Potions.AWKWARD, Moditems.CRUSHED_SALT.get(), ModPotions.DEHYDRATION_POTION.get()));
            BrewingRecipeRegistry.addRecipe(new BetterBrewingRecipe(
                    ModPotions.DEHYDRATION_POTION.get(), Items.REDSTONE, ModPotions.LONG_DEHYDRATION_POTION.get()));
            Regions.register(new ModOverworldRegion(new ResourceLocation(MOD_ID, "overworld"), 16));
        });
    }

    @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            ItemBlockRenderTypes.setRenderLayer(ModFluids.SOURCE_HYDROCHLORIC_ACID.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModFluids.FLOWING_HYDROCHLORIC_ACID.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModFluids.SOURCE_SALT_SOLUTION.get(), RenderType.translucent());
            ItemBlockRenderTypes.setRenderLayer(ModFluids.FLOWING_SALT_SOLUTION.get(), RenderType.translucent());

            ItemBlockRenderTypes.setRenderLayer(Modblocks.LEPIDODENDRON_LEAVES.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.SIGILLARIA_LEAVES.get(), RenderType.cutoutMipped());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.CALAMITES_STALK.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.CARBON_FERN.get(), RenderType.cutout());

            ItemBlockRenderTypes.setRenderLayer(Modblocks.PALAEOCHARA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.ASTEROPHYLLITES.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.SPHENOPHYLLUM.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.LYCOPODIOPSIDA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.SELAGINELLA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.EPIDRYOS.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.MEDULLOSA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.PSARONIUS.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.ANNULARIA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.CHAROPHYTA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.CALAMOSTACHYS.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.CHALONERIA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.DASYCLADALES.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.RED_ALGAE.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.ISOETES.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.EQUISETALES.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.RUGOSA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.FAVOSITES.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.EUGONOPHYLLUM.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.IVANOVIA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.SYRINGOPORIDAE.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.LITHOSTROTION.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.CANINIA.get(), RenderType.cutout());
            ItemBlockRenderTypes.setRenderLayer(Modblocks.SOLENOPORA.get(), RenderType.cutout());
        }

        @SubscribeEvent
        public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
            event.registerEntityRenderer(ModEntities.SALT_LARVA.get(), SaltLarvaRenderer::new);

            registerCarbonGeoRenderer(event, ModEntities.ANTHRACOSAURUS.get(), "anthracosaurus", 1.55F);
            registerCarbonGeoRenderer(event, ModEntities.CRASSIGYRINUS.get(), "crassigyrinus", 1.20F);
            registerCarbonGeoRenderer(event, ModEntities.EOGYRINUS.get(), "eogyrinus", 1.75F);
            registerCarbonGeoRenderer(event, ModEntities.ERYOPS.get(), "eryops", 1.30F);
            registerCarbonGeoRenderer(event, ModEntities.MEGALOCEPHALUS.get(), "megalocephalus", 1.15F);
            registerCarbonGeoRenderer(event, ModEntities.EDOPS.get(), "edops", 1.40F);

            registerCarbonSharkRenderer(event, ModEntities.HELICOPRION_BESSONOWI.get(), "helicoprion_bessonowi");
            registerCarbonSharkRenderer(event, ModEntities.HELICOPRION_DAVISII.get(), "helicoprion_davisii");
            registerCarbonSharkRenderer(event, ModEntities.EDESTUS.get(), "edestus");
            registerCarbonSharkRenderer(event, ModEntities.HYBODUS.get(), "hybodus");
            registerCarbonSharkRenderer(event, ModEntities.STETHACANTHUS.get(), "stethacanthus");
            registerCarbonSharkRenderer(event, ModEntities.ORODUS.get(), "orodus");
            registerCarbonSharkRenderer(event, ModEntities.TRISTICHIUS.get(), "tristychius");

            event.registerEntityRenderer(ModEntities.ARTHROPLEURA.get(),
                    ctx -> new GeoEntityRenderer<>(ctx, new ArthropleuraModel()) {{
                        this.shadowRadius = 1.1F;
                    }});

            event.registerEntityRenderer(ModEntities.GIANT_CENTIPEDE.get(),
                    ctx -> new GeoEntityRenderer<>(ctx, new GeoModel<GiantCentipedeEntity>() {
                        @Override
                        public ResourceLocation getModelResource(GiantCentipedeEntity animatable) {
                            return new ResourceLocation(MOD_ID, "geo/giant_centipede.geo.json");
                        }

                        @Override
                        public ResourceLocation getTextureResource(GiantCentipedeEntity animatable) {
                            return new ResourceLocation(MOD_ID, "textures/entity/giant_centipede.png");
                        }

                        @Override
                        public ResourceLocation getAnimationResource(GiantCentipedeEntity animatable) {
                            return new ResourceLocation(MOD_ID, "animations/giant_centipede.animation.json");
                        }
                    }) {{
                        this.shadowRadius = 0.75F;
                    }});

            event.registerEntityRenderer(ModEntities.KING_LARVA.get(),
                    ctx -> new GeoEntityRenderer<>(ctx, new GeoModel<KingLarvaEntity>() {
                        @Override
                        public ResourceLocation getModelResource(KingLarvaEntity animatable) {
                            return new ResourceLocation(MOD_ID, "geo/king_larva.geo.json");
                        }

                        @Override
                        public ResourceLocation getTextureResource(KingLarvaEntity animatable) {
                            return new ResourceLocation(MOD_ID, "textures/entity/king_larva.png");
                        }

                        @Override
                        public ResourceLocation getAnimationResource(KingLarvaEntity animatable) {
                            return new ResourceLocation(MOD_ID, "animations/king_larva.animation.json");
                        }
                    }) {{
                        this.shadowRadius = 1.8F;
                    }});

            event.registerEntityRenderer(ModEntities.MEGANEURA.get(),
                    ctx -> new GeoEntityRenderer<>(ctx, new GeoModel<MeganeuraEntity>() {
                        @Override
                        public ResourceLocation getModelResource(MeganeuraEntity animatable) {
                            return new ResourceLocation(MOD_ID, "geo/meganeura.geo.json");
                        }

                        @Override
                        public ResourceLocation getTextureResource(MeganeuraEntity animatable) {
                            return new ResourceLocation(MOD_ID, "textures/entity/meganeura.png");
                        }

                        @Override
                        public ResourceLocation getAnimationResource(MeganeuraEntity animatable) {
                            return new ResourceLocation(MOD_ID, "animations/meganeura.animation.json");
                        }
                    }) {{
                        this.shadowRadius = 0.65F;
                    }});

            event.registerEntityRenderer(ModEntities.PULMONOSCORPIUS.get(),
                    ctx -> new GeoEntityRenderer<>(ctx, new GeoModel<PulmonoscorpiusEntity>() {
                        @Override
                        public ResourceLocation getModelResource(PulmonoscorpiusEntity animatable) {
                            return new ResourceLocation(MOD_ID, "geo/pulmonoscorpius.geo.json");
                        }

                        @Override
                        public ResourceLocation getTextureResource(PulmonoscorpiusEntity animatable) {
                            return new ResourceLocation(MOD_ID, "textures/entity/pulmonoscorpius.png");
                        }

                        @Override
                        public ResourceLocation getAnimationResource(PulmonoscorpiusEntity animatable) {
                            return new ResourceLocation(MOD_ID, "animations/pulmonoscorpius.animation.json");
                        }
                    }) {{
                        this.shadowRadius = 0.95F;
                    }});

            event.registerEntityRenderer(ModEntities.XENACANTHUS.get(),
                    ctx -> new GeoEntityRenderer<XenacanthusEntity>(ctx, new GeoModel<XenacanthusEntity>() {
                        @Override
                        public ResourceLocation getModelResource(XenacanthusEntity animatable) {
                            return new ResourceLocation(MOD_ID, "geo/xenacanthus.geo.json");
                        }

                        @Override
                        public ResourceLocation getTextureResource(XenacanthusEntity animatable) {
                            return new ResourceLocation(MOD_ID, "textures/entity/xenacanthus.png");
                        }

                        @Override
                        public ResourceLocation getAnimationResource(XenacanthusEntity animatable) {
                            return new ResourceLocation(MOD_ID, "animations/xenacanthus.animation.json");
                        }
                    }) {
                        @Override
                        protected void applyRotations(XenacanthusEntity animatable, PoseStack poseStack, float ageInTicks,
                                                      float rotationYaw, float partialTick) {
                            super.applyRotations(animatable, poseStack, ageInTicks, rotationYaw, partialTick);
                            if (!animatable.isInWater()) {
                                poseStack.translate(0.0D, 0.15D, 0.0D);
                                poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
                            }
                        }

                        @Override
                        public void preRender(PoseStack poseStack, XenacanthusEntity animatable, BakedGeoModel model,
                                              MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender,
                                              float partialTick, int packedLight, int packedOverlay,
                                              float red, float green, float blue, float alpha) {
                            float scale = animatable.isLarge() ? 1.05F : 0.60F;
                            this.shadowRadius = animatable.isLarge() ? 0.95F : 0.55F;
                            poseStack.scale(scale, scale, scale);
                            super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender,
                                    partialTick, packedLight, packedOverlay, red, green, blue, alpha);
                        }
                    });

            event.registerEntityRenderer(ModEntities.DIPLOCAULUS.get(),
                    ctx -> new GeoEntityRenderer<DiplocaulusEntity>(ctx, new GeoModel<DiplocaulusEntity>() {
                        @Override
                        public ResourceLocation getModelResource(DiplocaulusEntity animatable) {
                            return new ResourceLocation(MOD_ID, "geo/diplocaulus.geo.json");
                        }

                        @Override
                        public ResourceLocation getTextureResource(DiplocaulusEntity animatable) {
                            return new ResourceLocation(MOD_ID, "textures/entity/diplocaulus.png");
                        }

                        @Override
                        public ResourceLocation getAnimationResource(DiplocaulusEntity animatable) {
                            return new ResourceLocation(MOD_ID, "animations/diplocaulus.animation.json");
                        }
                    }) {
                        @Override
                        public void preRender(PoseStack poseStack, DiplocaulusEntity animatable, BakedGeoModel model,
                                              MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender,
                                              float partialTick, int packedLight, int packedOverlay,
                                              float red, float green, float blue, float alpha) {
                            float scale = animatable.isLarge() ? 1.05F : 0.58F;
                            this.shadowRadius = animatable.isLarge() ? 0.75F : 0.42F;
                            poseStack.scale(scale, scale, scale);
                            super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender,
                                    partialTick, packedLight, packedOverlay, red, green, blue, alpha);
                        }
                    });
            
            registerCarbonGeoRenderer(event, ModEntities.MEGANEUROPSIS.get(), "meganeuropsis", 1.00F);
            registerCarbonGeoRenderer(event, ModEntities.BOJOPHLEBIA.get(), "bojophlebia", 1.35F);
            registerCarbonGeoRenderer(event, ModEntities.PROTOPHASMA.get(), "protophasma", 1.45F);
            registerCarbonGeoRenderer(event, ModEntities.PROTEROGYRINUS.get(), "proterogyrinus", 1.10F);
            registerCarbonGeoRenderer(event, ModEntities.GREERERPETON.get(), "greererpeton", 1.10F);
            registerCarbonGeoRenderer(event, ModEntities.PHOLIDERPETON.get(), "pholiderpeton", 1.15F);
            registerCarbonGeoRenderer(event, ModEntities.PEDERPES.get(), "pederpes", 1.05F);
            registerCarbonGeoRenderer(event, ModEntities.HYLONOMUS.get(), "hylonomus", 1.75F);
            registerCarbonGeoRenderer(event, ModEntities.AMPHIBAMUS.get(), "amphibamus", 1.85F);
            registerCarbonGeoRenderer(event, ModEntities.EUPHOBERIA.get(), "euphoberia", 1.35F);
            registerCarbonGeoRenderer(event, ModEntities.CTENACANTHUS.get(), "ctenacanthus", 1.15F);
            registerCarbonGeoRenderer(event, ModEntities.TULLIMONSTRUM.get(), "tullimonstrum", 1.40F);
            registerCarbonGeoRenderer(event, ModEntities.ADELOGYRINUS.get(), "adelogyrinus", 1.25F);
            registerCarbonGeoRenderer(event, ModEntities.EURYNOTUS.get(), "eurynotus", 1.60F);
        }

        private static void registerCarbonSharkRenderer(
                EntityRenderersEvent.RegisterRenderers event,
                EntityType<CarbonSharkEntity> entityType,
                String id) {
            event.registerEntityRenderer(entityType, ctx -> new GeoEntityRenderer<CarbonSharkEntity>(ctx, new GeoModel<CarbonSharkEntity>() {
                @Override
                public ResourceLocation getModelResource(CarbonSharkEntity animatable) {
                    return new ResourceLocation(MOD_ID, "geo/" + id + ".geo.json");
                }

                @Override
                public ResourceLocation getTextureResource(CarbonSharkEntity animatable) {
                    return new ResourceLocation(MOD_ID, "textures/entity/" + id + ".png");
                }

                @Override
                public ResourceLocation getAnimationResource(CarbonSharkEntity animatable) {
                    return new ResourceLocation(MOD_ID, "animations/" + id + ".animation.json");
                }
            }) {
                @Override
                public void preRender(PoseStack poseStack, CarbonSharkEntity animatable, BakedGeoModel model,
                                      MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender,
                                      float partialTick, int packedLight, int packedOverlay,
                                      float red, float green, float blue, float alpha) {
                    float scale = animatable.getSpeciesRenderScale();
                    this.shadowRadius = 0.85F * scale;
                    poseStack.scale(scale, scale, scale);
                    super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender,
                            partialTick, packedLight, packedOverlay, red, green, blue, alpha);
                }

                @Override
                protected void applyRotations(CarbonSharkEntity animatable, PoseStack poseStack, float ageInTicks,
                                              float rotationYaw, float partialTick) {
                    super.applyRotations(animatable, poseStack, ageInTicks, rotationYaw, partialTick);
                    if (!animatable.isInWater()) {
                        poseStack.translate(0.0D, 0.20D, 0.0D);
                        poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
                    }
                }
            });
        }

        private static <T extends LivingEntity & GeoEntity> void registerCarbonGeoRenderer(
                EntityRenderersEvent.RegisterRenderers event,
                EntityType<T> entityType,
                String id,
                float scale) {
            event.registerEntityRenderer(entityType, ctx -> new GeoEntityRenderer<T>(ctx, new GeoModel<T>() {
                @Override
                public ResourceLocation getModelResource(T animatable) {
                    return new ResourceLocation(MOD_ID, "geo/" + id + ".geo.json");
                }

                @Override
                public ResourceLocation getTextureResource(T animatable) {
                    return new ResourceLocation(MOD_ID, "textures/entity/" + id + ".png");
                }

                @Override
                public ResourceLocation getAnimationResource(T animatable) {
                    return new ResourceLocation(MOD_ID, "animations/" + id + ".animation.json");
                }
            }) {
                @Override
                public void preRender(PoseStack poseStack, T animatable, BakedGeoModel model,
                                      MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender,
                                      float partialTick, int packedLight, int packedOverlay,
                                      float red, float green, float blue, float alpha) {
                    this.shadowRadius = 0.55F * scale;
                    poseStack.scale(scale, scale, scale);
                    super.preRender(poseStack, animatable, model, bufferSource, buffer, isReRender,
                            partialTick, packedLight, packedOverlay, red, green, blue, alpha);
                }

                @Override
                protected void applyRotations(T animatable, PoseStack poseStack, float ageInTicks,
                                              float rotationYaw, float partialTick) {
                    super.applyRotations(animatable, poseStack, ageInTicks, rotationYaw, partialTick);
                    if (animatable instanceof WaterAnimal && !animatable.isInWater()) {
                        poseStack.translate(0.0D, 0.15D, 0.0D);
                        poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
                    }
                }
            });
        }
    }
}