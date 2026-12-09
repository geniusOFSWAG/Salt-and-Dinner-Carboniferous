package net.ilya.saltanddinnermod.datagen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.block.custom.GiantHorsetailBlock;
import net.ilya.saltanddinnermod.block.custom.PointedSaltBlock;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.block.state.properties.DripstoneThickness;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Saltanddinnermod.MOD_ID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        logBlock((RotatedPillarBlock) Modblocks.LEPIDODENDRON_LOG.get());
        itemModels().withExistingParent("lepidodendron_log", modLoc("block/lepidodendron_log"));
        blockWithItem(Modblocks.LEPIDODENDRON_PLANKS);
        leavesBlock(Modblocks.LEPIDODENDRON_LEAVES);

        logBlock((RotatedPillarBlock) Modblocks.SIGILLARIA_LOG.get());
        itemModels().withExistingParent("sigillaria_log", modLoc("block/sigillaria_log"));
        blockWithItem(Modblocks.SIGILLARIA_PLANKS);
        leavesBlock(Modblocks.SIGILLARIA_LEAVES);

        crossPlantWithItem(Modblocks.CALAMITES_STALK);
        crossPlantWithItem(Modblocks.CARBON_FERN);

        blockWithItem(Modblocks.SALT_BLOCK);
        blockWithItem(Modblocks.RAW_SALT_BLOCK);
        blockWithItem(Modblocks.SALT_CRYSTAL_BLOCK);
        blockWithItem(Modblocks.SALT_ORE);
        blockWithItem(Modblocks.DEEPSLATE_SALT_ORE);

        simpleBlockWithItem(Modblocks.BUDDING_SALT_BLOCK.get(),
                models().cubeAll("budding_salt_block", modLoc("block/salt_crystal_block")));

        directionalBlock(Modblocks.SALT_CLUSTER.get(),
                models().cross("salt_cluster", modLoc("block/salt_cluster")).renderType("cutout"));
        directionalBlock(Modblocks.LARGE_SALT_BUD.get(),
                models().cross("large_salt_bud", modLoc("block/large_salt_bud")).renderType("cutout"));
        directionalBlock(Modblocks.MEDIUM_SALT_BUD.get(),
                models().cross("medium_salt_bud", modLoc("block/medium_salt_bud")).renderType("cutout"));
        directionalBlock(Modblocks.SMALL_SALT_BUD.get(),
                models().cross("small_salt_bud", modLoc("block/small_salt_bud")).renderType("cutout"));

        getVariantBuilder(Modblocks.POINTED_SALT.get()).forAllStates(state -> {
            Direction dir = state.getValue(PointedSaltBlock.TIP_DIRECTION);
            DripstoneThickness thickness = state.getValue(PointedSaltBlock.THICKNESS);
            String dirStr = (dir == Direction.UP) ? "up" : "down";
            String thickStr = switch (thickness) {
                case TIP_MERGE, TIP -> "tip";
                case FRUSTUM -> "frustum";
                case MIDDLE -> "middle";
                case BASE -> "base";
            };
            String name = "pointed_salt_" + dirStr + "_" + thickStr;
            return ConfiguredModel.builder()
                    .modelFile(models().cross(name, modLoc("block/" + name)).renderType("cutout"))
                    .build();
        });

        getVariantBuilder(Modblocks.GIANT_HORSETAIL.get()).forAllStates(state -> {
            boolean isTop = state.getValue(GiantHorsetailBlock.TOP);
            String modelName = isTop ? "giant_horsetail_top" : "giant_horsetail_body";
            return ConfiguredModel.builder()
                    .modelFile(models().getExistingFile(modLoc("block/" + modelName)))
                    .build();
        });
        itemModels().withExistingParent("giant_horsetail", mcLoc("item/generated"))
                .texture("layer0", modLoc("block/giant_horsetail_top_leaves"));

        blockWithItem(Modblocks.LIMESTONE);
        blockWithItem(Modblocks.RUGOSA_BLOCK);
        blockWithItem(Modblocks.FAVOSITES_BLOCK);
        blockWithItem(Modblocks.CANINIA_BLOCK);
        blockWithItem(Modblocks.LITHOSTROTION_BLOCK);
        blockWithItem(Modblocks.SYRINGOPORIDAE_BLOCK);
        blockWithItem(Modblocks.SOLENOPORA_BLOCK);
        blockWithItem(Modblocks.EUGONOPHYLLUM_BLOCK);
        blockWithItem(Modblocks.IVANOVIA_BLOCK);
        blockWithItem(Modblocks.PALEOZOIC_FOSSIL_DEPOSIT);

        crossPlantWithItem(Modblocks.PALAEOCHARA);
        crossPlantWithItem(Modblocks.ASTEROPHYLLITES);
        existingModelBlock(Modblocks.SPHENOPHYLLUM);
        existingModelBlock(Modblocks.LYCOPODIOPSIDA);
        existingModelBlock(Modblocks.SELAGINELLA);
        existingModelBlock(Modblocks.EPIDRYOS);
        lilyPadPlantWithItem(Modblocks.ANNULARIA);
        existingModelBlock(Modblocks.CHAROPHYTA);
        existingModelBlock(Modblocks.CALAMOSTACHYS);
        existingModelBlock(Modblocks.CHALONERIA);
        existingModelBlock(Modblocks.DASYCLADALES);
        existingModelBlock(Modblocks.RED_ALGAE);
        existingModelBlock(Modblocks.ISOETES);
        existingModelBlock(Modblocks.EQUISETALES);

        existingModelBlock(Modblocks.RUGOSA);
        existingModelBlock(Modblocks.FAVOSITES);
        existingModelBlock(Modblocks.EUGONOPHYLLUM);
        existingModelBlock(Modblocks.IVANOVIA);
        existingModelBlock(Modblocks.SYRINGOPORIDAE);
        existingModelBlock(Modblocks.LITHOSTROTION);
        existingModelBlock(Modblocks.CANINIA);
        existingModelBlock(Modblocks.SOLENOPORA);

        doublePlantWithItem(Modblocks.MEDULLOSA);
        doublePlantWithItem(Modblocks.PSARONIUS);
        simpleBlockWithItem(Modblocks.BLACK_SMOKER.get(),
                models().cubeBottomTop("black_smoker",
                        modLoc("block/black_smoker_side"),
                        modLoc("block/black_smoker_bottom"),
                        modLoc("block/black_smoker_top")));

        horizontalBlock(Modblocks.SHORELINE_DEBRIS.get(),
                models().getExistingFile(modLoc("block/shoreline_debris")));
        itemModels().withExistingParent("shoreline_debris", modLoc("block/shoreline_debris"));
    }

    private void crossPlantWithItem(RegistryObject<Block> blockRegistryObject) {
        Block block = blockRegistryObject.get();
        String path = blockRegistryObject.getId().getPath();
        simpleBlock(block, models().cross(path, modLoc("block/" + path)).renderType("cutout"));
        itemModels().withExistingParent(path, mcLoc("item/generated"))
                .texture("layer0", modLoc("block/" + path));
    }

    private void lilyPadPlantWithItem(RegistryObject<Block> blockRegistryObject) {
        Block block = blockRegistryObject.get();
        String path = blockRegistryObject.getId().getPath();
        simpleBlock(block, models().singleTexture(
                path,
                mcLoc("block/lily_pad"),
                "texture",
                modLoc("block/" + path)
        ).renderType("cutout"));
        itemModels().withExistingParent(path, mcLoc("item/generated"))
                .texture("layer0", modLoc("block/" + path));
    }

    private void doublePlantWithItem(RegistryObject<Block> blockRegistryObject) {
        Block block = blockRegistryObject.get();
        String path = blockRegistryObject.getId().getPath();
        getVariantBuilder(block).forAllStates(state -> {
            DoubleBlockHalf half = state.getValue(DoublePlantBlock.HALF);
            String suffix = (half == DoubleBlockHalf.UPPER) ? "_top" : "_bottom";
            return ConfiguredModel.builder()
                    .modelFile(models().cross(path + suffix, modLoc("block/" + path + suffix)).renderType("cutout"))
                    .build();
        });
        itemModels().withExistingParent(path, mcLoc("item/generated"))
                .texture("layer0", modLoc("block/" + path + "_top"));
    }

    private void existingModelBlock(RegistryObject<Block> blockRegistryObject) {
        String path = blockRegistryObject.getId().getPath();
        simpleBlockWithItem(blockRegistryObject.get(), models().getExistingFile(modLoc("block/" + path)));
    }

    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }

    private void leavesBlock(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(),
                models().singleTexture(ForgeRegistries.BLOCKS.getKey(blockRegistryObject.get()).getPath(),
                        new ResourceLocation("minecraft:block/leaves"),
                        "all", blockTexture(blockRegistryObject.get())).renderType("cutout"));
    }
}