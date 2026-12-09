package net.ilya.saltanddinnermod.fluid;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.item.Moditems;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModFluids {
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(ForgeRegistries.FLUIDS, Saltanddinnermod.MOD_ID);

    public static final RegistryObject<FlowingFluid> SOURCE_HYDROCHLORIC_ACID = FLUIDS.register("hydrochloric_acid_fluid",
            () -> new ForgeFlowingFluid.Source(ModFluids.HYDROCHLORIC_ACID_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_HYDROCHLORIC_ACID = FLUIDS.register("flowing_hydrochloric_acid",
            () -> new ForgeFlowingFluid.Flowing(ModFluids.HYDROCHLORIC_ACID_PROPERTIES));

    public static final ForgeFlowingFluid.Properties HYDROCHLORIC_ACID_PROPERTIES = new ForgeFlowingFluid.Properties(
            ModFluidTypes.HYDROCHLORIC_ACID_FLUID_TYPE, SOURCE_HYDROCHLORIC_ACID, FLOWING_HYDROCHLORIC_ACID)
            .slopeFindDistance(3).levelDecreasePerBlock(2)
            .block(Modblocks.HYDROCHLORIC_ACID_BLOCK)
            .bucket(Moditems.HYDROCHLORIC_ACID_BUCKET);

    public static final RegistryObject<FlowingFluid> SOURCE_SALT_SOLUTION = FLUIDS.register("salt_solution_fluid",
            () -> new ForgeFlowingFluid.Source(ModFluids.SALT_SOLUTION_PROPERTIES));
    public static final RegistryObject<FlowingFluid> FLOWING_SALT_SOLUTION = FLUIDS.register("flowing_salt_solution",
            () -> new ForgeFlowingFluid.Flowing(ModFluids.SALT_SOLUTION_PROPERTIES));

    public static final ForgeFlowingFluid.Properties SALT_SOLUTION_PROPERTIES = new ForgeFlowingFluid.Properties(
            ModFluidTypes.SALT_SOLUTION_FLUID_TYPE, SOURCE_SALT_SOLUTION, FLOWING_SALT_SOLUTION)
            .slopeFindDistance(4).levelDecreasePerBlock(1)
            .block(Modblocks.SALT_SOLUTION_BLOCK)
            .bucket(Moditems.SALT_SOLUTION_BUCKET);

    public static void register(IEventBus eventBus) {
        FLUIDS.register(eventBus);
    }
}