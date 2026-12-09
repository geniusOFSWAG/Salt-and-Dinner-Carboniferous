package net.ilya.saltanddinnermod.fluid;

import com.mojang.blaze3d.shaders.FogShape;
import com.mojang.blaze3d.systems.RenderSystem;
import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;

import java.util.function.Consumer;

public class ModFluidTypes {
    public static final ResourceLocation WATER_STILL_RL = new ResourceLocation("block/water_still");
    public static final ResourceLocation WATER_FLOWING_RL = new ResourceLocation("block/water_flow");
    public static final ResourceLocation WATER_OVERLAY_RL = new ResourceLocation("block/water_overlay");

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(ForgeRegistries.Keys.FLUID_TYPES, Saltanddinnermod.MOD_ID);
    public static final RegistryObject<FluidType> HYDROCHLORIC_ACID_FLUID_TYPE = register(
            "hydrochloric_acid_fluid_type",
            FluidType.Properties.create().lightLevel(2).density(1500).viscosity(1500),
            new Vector3f(0.45f, 0.85f, 0.25f),
            0xCC73D940
    );

    public static final RegistryObject<FluidType> SALT_SOLUTION_FLUID_TYPE = register(
            "salt_solution_fluid_type",
            FluidType.Properties.create().density(1400).viscosity(1200).canDrown(false).canSwim(true),
            new Vector3f(0.72f, 0.91f, 0.95f),
            0xD0B8E8F2
    );

    private static RegistryObject<FluidType> register(String name, FluidType.Properties properties, Vector3f fogColor, int tintColor) {
        return FLUID_TYPES.register(name, () -> new FluidType(properties) {
            @Override
            public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
                consumer.accept(new IClientFluidTypeExtensions() {
                    @Override
                    public ResourceLocation getStillTexture() {
                        return WATER_STILL_RL;
                    }

                    @Override
                    public ResourceLocation getFlowingTexture() {
                        return WATER_FLOWING_RL;
                    }

                    @Override
                    public ResourceLocation getOverlayTexture() {
                        return WATER_OVERLAY_RL;
                    }

                    @Override
                    public int getTintColor() {
                        return tintColor;
                    }

                    @Override
                    public @NotNull Vector3f modifyFogColor(Camera camera, float partialTick, ClientLevel level,
                                                            int renderDistance, float darkenWorldAmount, Vector3f fluidFogColor) {
                        return fogColor;
                    }

                    @Override
                    public void modifyFogRender(Camera camera, FogRenderer.FogMode mode, float renderDistance,
                                                float partialTick, float nearDistance, float farDistance, FogShape shape) {
                        RenderSystem.setShaderFogStart(1.0F);
                        RenderSystem.setShaderFogEnd(6.0F);
                        RenderSystem.setShaderFogShape(FogShape.CYLINDER);
                    }
                });
            }
        });
    }

    public static void register(IEventBus eventBus) {
        FLUID_TYPES.register(eventBus);
    }
}