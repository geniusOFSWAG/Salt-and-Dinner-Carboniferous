package net.ilya.saltanddinnermod.datagen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.item.Moditems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, Saltanddinnermod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        simpleItem(Moditems.SALT);
        simpleItem(Moditems.RAW_SALT);
        simpleItem(Moditems.CRUSHED_SALT);
        simpleItem(Moditems.SALT_CRYSTAL);
        simpleItem(Moditems.HYDROCHLORIC_ACID_BUCKET);
        simpleItem(Moditems.SALT_SOLUTION_BUCKET);
        simpleItem(Moditems.SALT_SOLUTION_BOTTLE);
        simpleItem(Moditems.RAW_ARTHROPLEURA_MEAT);
        simpleItem(Moditems.COOKED_ARTHROPLEURA_MEAT);
        simpleItem(Moditems.ARTHROPLEURA_SHELL_PIECE);
        simpleItem(Moditems.ARTHROPLEURA_MEAL);
        simpleItem(Moditems.CENTIPEDE_FANG);

        simpleItem(Moditems.SPORE_DUST);
        simpleItem(Moditems.LEPIDODENDRON_RESIN);
        simpleItem(Moditems.CARBON_AMBER);

        simpleItem(Moditems.ARTHROPLEURA_HELMET);
        simpleItem(Moditems.ARTHROPLEURA_CHESTPLATE);
        simpleItem(Moditems.ARTHROPLEURA_LEGGINGS);
        simpleItem(Moditems.ARTHROPLEURA_BOOTS);

        simpleItem(Moditems.RAW_SHARK_MEAT);
        simpleItem(Moditems.COOKED_SHARK_MEAT);
        simpleItem(Moditems.SHARK_FIN_SOUP);
        simpleItem(Moditems.RAW_CARBON_FISH);
        simpleItem(Moditems.COOKED_CARBON_FISH);
        simpleItem(Moditems.RAW_TRISTICHIUS);
        simpleItem(Moditems.COOKED_TRISTICHIUS);
        simpleItem(Moditems.RAW_AMPHIBIAN_LEG);
        simpleItem(Moditems.COOKED_AMPHIBIAN_LEG);
        simpleItem(Moditems.RAW_NEWT_TAIL);
        simpleItem(Moditems.COOKED_NEWT_TAIL);
        simpleItem(Moditems.ROASTED_INSECT_ABDOMEN);

        simpleItem(Moditems.TOOTH_WHORL_FRAGMENT);
        simpleItem(Moditems.GIANT_TOOTH_WHORL);
        simpleItem(Moditems.EDESTUS_JAW_BLADE);
        simpleItem(Moditems.HYBODUS_FIN_SPINE);
        simpleItem(Moditems.STETHACANTHUS_ANVIL_BRUSH);
        simpleItem(Moditems.ORODUS_CRUSHING_PLATE);
        simpleItem(Moditems.VENOMOUS_FIN_SPINE);
        simpleItem(Moditems.XENACANTHUS_OCCIPITAL_SPINE);
        simpleItem(Moditems.CTENACANTHUS_COMB_SPINE);
        simpleItem(Moditems.TULLIMONSTRUM_PROBOSCIS);
        simpleItem(Moditems.EURYNOTUS_GANOID_SCALE);

        simpleItem(Moditems.ERYOPS_CLAW);
        simpleItem(Moditems.EDOPS_CRANIAL_PLATE);
        simpleItem(Moditems.EOGYRINUS_FANG);
        simpleItem(Moditems.ANTHRACOSAURUS_OSTEODERM);
        simpleItem(Moditems.PROTEROGYRINUS_TAIL_FIN);
        simpleItem(Moditems.PHOLIDERPETON_RIB);
        simpleItem(Moditems.CRASSIGYRINUS_JAW_SHARD);
        simpleItem(Moditems.GREERERPETON_LATERAL_SCALE);
        simpleItem(Moditems.MEGALOCEPHALUS_EYE_RING);
        simpleItem(Moditems.DIPLOCAULUS_BOOMERANG_HORN);
        simpleItem(Moditems.ADELOGYRINUS_SKULL_HORN);
        simpleItem(Moditems.PEDERPES_SIX_TOED_CLAW);
        simpleItem(Moditems.HYLONOMUS_SHED_SKIN);
        simpleItem(Moditems.AMPHIBAMUS_TYMPANUM);

        simpleItem(Moditems.MEGANEURA_IRIDESCENT_WING);
        simpleItem(Moditems.MEGANEUROPSIS_GIANT_WING);
        simpleItem(Moditems.BOJOPHLEBIA_MAYFLY_FILAMENT);
        simpleItem(Moditems.PROTOPHASMA_LEAF_WING);
        simpleItem(Moditems.EUPHOBERIA_FORKED_SPINE);
        simpleItem(Moditems.SCORPION_STINGER);

        Moditems.ITEMS.getEntries().forEach(item -> {
            if (item.get() instanceof SpawnEggItem) {
                withExistingParent(item.getId().getPath(), mcLoc("item/template_spawn_egg"));
            }
        });

        // --- Блоки соли ---
        blockItem(Modblocks.SALT_BLOCK);
        blockItem(Modblocks.RAW_SALT_BLOCK);
        blockItem(Modblocks.SALT_CRYSTAL_BLOCK);
        blockItem(Modblocks.SALT_ORE);
        blockItem(Modblocks.DEEPSLATE_SALT_ORE);
        blockItem(Modblocks.BUDDING_SALT_BLOCK);

        itemGeneratedBlock(Modblocks.SALT_CLUSTER, "block/salt_cluster");
        itemGeneratedBlock(Modblocks.LARGE_SALT_BUD, "block/large_salt_bud");
        itemGeneratedBlock(Modblocks.MEDIUM_SALT_BUD, "block/medium_salt_bud");
        itemGeneratedBlock(Modblocks.SMALL_SALT_BUD, "block/small_salt_bud");
        itemGeneratedBlock(Modblocks.POINTED_SALT, "block/pointed_salt_down_tip");
    }

    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(Saltanddinnermod.MOD_ID, "item/" + item.getId().getPath()));
    }

    private ItemModelBuilder blockItem(RegistryObject<Block> block) {
        return withExistingParent(block.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(Saltanddinnermod.MOD_ID, "block/" + block.getId().getPath()));
    }

    private ItemModelBuilder itemGeneratedBlock(RegistryObject<Block> block, String texturePath) {
        return withExistingParent(block.getId().getPath(),
                new ResourceLocation("item/generated")).texture("layer0",
                new ResourceLocation(Saltanddinnermod.MOD_ID, texturePath));
    }
}