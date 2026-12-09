package net.ilya.saltanddinnermod.item;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Saltanddinnermod.MOD_ID);

    public static final RegistryObject<CreativeModeTab> SALT_TAB = CREATIVE_MODE_TABS.register("salt_tab",
            () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(Moditems.SALT_CRYSTAL.get()))
                    .title(Component.translatable("creativetab.salt_tab"))
                    .displayItems((pParameters, pOutput) -> {
                        pOutput.accept(Moditems.SALT.get());
                        pOutput.accept(Moditems.RAW_SALT.get());
                        pOutput.accept(Moditems.CRUSHED_SALT.get());
                        pOutput.accept(Moditems.SALT_CRYSTAL.get());
                        pOutput.accept(Moditems.HYDROCHLORIC_ACID_BUCKET.get());
                        pOutput.accept(Moditems.SALT_SOLUTION_BUCKET.get());
                        pOutput.accept(Moditems.SALT_SOLUTION_BOTTLE.get());
                        pOutput.accept(Moditems.SPORE_DUST.get());
                        pOutput.accept(Moditems.LEPIDODENDRON_RESIN.get());
                        pOutput.accept(Moditems.CARBON_AMBER.get());
                        pOutput.accept(Moditems.ARTHROPLEURA_SHELL_PIECE.get());
                        pOutput.accept(Moditems.CENTIPEDE_FANG.get());

                        pOutput.accept(Moditems.ARTHROPLEURA_HELMET.get());
                        pOutput.accept(Moditems.ARTHROPLEURA_CHESTPLATE.get());
                        pOutput.accept(Moditems.ARTHROPLEURA_LEGGINGS.get());
                        pOutput.accept(Moditems.ARTHROPLEURA_BOOTS.get());

                        pOutput.accept(Moditems.RAW_ARTHROPLEURA_MEAT.get());
                        pOutput.accept(Moditems.COOKED_ARTHROPLEURA_MEAT.get());
                        pOutput.accept(Moditems.ARTHROPLEURA_MEAL.get());
                        pOutput.accept(Moditems.RAW_SHARK_MEAT.get());
                        pOutput.accept(Moditems.COOKED_SHARK_MEAT.get());
                        pOutput.accept(Moditems.SHARK_FIN_SOUP.get());
                        pOutput.accept(Moditems.RAW_CARBON_FISH.get());
                        pOutput.accept(Moditems.COOKED_CARBON_FISH.get());
                        pOutput.accept(Moditems.RAW_TRISTICHIUS.get());
                        pOutput.accept(Moditems.COOKED_TRISTICHIUS.get());
                        pOutput.accept(Moditems.RAW_AMPHIBIAN_LEG.get());
                        pOutput.accept(Moditems.COOKED_AMPHIBIAN_LEG.get());
                        pOutput.accept(Moditems.RAW_NEWT_TAIL.get());
                        pOutput.accept(Moditems.COOKED_NEWT_TAIL.get());
                        pOutput.accept(Moditems.ROASTED_INSECT_ABDOMEN.get());

                        pOutput.accept(Moditems.TOOTH_WHORL_FRAGMENT.get());
                        pOutput.accept(Moditems.GIANT_TOOTH_WHORL.get());
                        pOutput.accept(Moditems.EDESTUS_JAW_BLADE.get());
                        pOutput.accept(Moditems.HYBODUS_FIN_SPINE.get());
                        pOutput.accept(Moditems.STETHACANTHUS_ANVIL_BRUSH.get());
                        pOutput.accept(Moditems.ORODUS_CRUSHING_PLATE.get());
                        pOutput.accept(Moditems.VENOMOUS_FIN_SPINE.get());
                        pOutput.accept(Moditems.XENACANTHUS_OCCIPITAL_SPINE.get());
                        pOutput.accept(Moditems.CTENACANTHUS_COMB_SPINE.get());
                        pOutput.accept(Moditems.TULLIMONSTRUM_PROBOSCIS.get());
                        pOutput.accept(Moditems.EURYNOTUS_GANOID_SCALE.get());
                        pOutput.accept(Moditems.ERYOPS_CLAW.get());
                        pOutput.accept(Moditems.EDOPS_CRANIAL_PLATE.get());
                        pOutput.accept(Moditems.EOGYRINUS_FANG.get());
                        pOutput.accept(Moditems.ANTHRACOSAURUS_OSTEODERM.get());
                        pOutput.accept(Moditems.PROTEROGYRINUS_TAIL_FIN.get());
                        pOutput.accept(Moditems.PHOLIDERPETON_RIB.get());
                        pOutput.accept(Moditems.CRASSIGYRINUS_JAW_SHARD.get());
                        pOutput.accept(Moditems.GREERERPETON_LATERAL_SCALE.get());
                        pOutput.accept(Moditems.MEGALOCEPHALUS_EYE_RING.get());
                        pOutput.accept(Moditems.DIPLOCAULUS_BOOMERANG_HORN.get());
                        pOutput.accept(Moditems.ADELOGYRINUS_SKULL_HORN.get());
                        pOutput.accept(Moditems.PEDERPES_SIX_TOED_CLAW.get());
                        pOutput.accept(Moditems.HYLONOMUS_SHED_SKIN.get());
                        pOutput.accept(Moditems.AMPHIBAMUS_TYMPANUM.get());
                        pOutput.accept(Moditems.MEGANEURA_IRIDESCENT_WING.get());
                        pOutput.accept(Moditems.MEGANEUROPSIS_GIANT_WING.get());
                        pOutput.accept(Moditems.BOJOPHLEBIA_MAYFLY_FILAMENT.get());
                        pOutput.accept(Moditems.PROTOPHASMA_LEAF_WING.get());
                        pOutput.accept(Moditems.EUPHOBERIA_FORKED_SPINE.get());
                        pOutput.accept(Moditems.SCORPION_STINGER.get());

                        for (RegistryObject<Block> blockObj : Modblocks.BLOCKS.getEntries()) {
                            Item blockItem = blockObj.get().asItem();
                            if (blockItem != Items.AIR) {
                                pOutput.accept(blockItem);
                            }
                        }

                        pOutput.accept(Moditems.SALT_LARVA_SPAWN_EGG.get());
                        pOutput.accept(Moditems.ARTHROPLEURA_SPAWN_EGG.get());
                        pOutput.accept(Moditems.GIANT_CENTIPEDE_SPAWN_EGG.get());
                        pOutput.accept(Moditems.KING_LARVA_SPAWN_EGG.get());
                        pOutput.accept(Moditems.MEGANEURA_SPAWN_EGG.get());
                        pOutput.accept(Moditems.PULMONOSCORPIUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.XENACANTHUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.DIPLOCAULUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.MEGANEUROPSIS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.BOJOPHLEBIA_SPAWN_EGG.get());
                        pOutput.accept(Moditems.PROTOPHASMA_SPAWN_EGG.get());
                        pOutput.accept(Moditems.PROTEROGYRINUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.GREERERPETON_SPAWN_EGG.get());
                        pOutput.accept(Moditems.PHOLIDERPETON_SPAWN_EGG.get());
                        pOutput.accept(Moditems.PEDERPES_SPAWN_EGG.get());
                        pOutput.accept(Moditems.HYLONOMUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.AMPHIBAMUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.EUPHOBERIA_SPAWN_EGG.get());
                        pOutput.accept(Moditems.CTENACANTHUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.TULLIMONSTRUM_SPAWN_EGG.get());
                        pOutput.accept(Moditems.ADELOGYRINUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.EURYNOTUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.ANTHRACOSAURUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.CRASSIGYRINUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.EOGYRINUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.ERYOPS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.MEGALOCEPHALUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.EDOPS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.HELICOPRION_BESSONOWI_SPAWN_EGG.get());
                        pOutput.accept(Moditems.HELICOPRION_DAVISII_SPAWN_EGG.get());
                        pOutput.accept(Moditems.EDESTUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.HYBODUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.STETHACANTHUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.ORODUS_SPAWN_EGG.get());
                        pOutput.accept(Moditems.TRISTICHIUS_SPAWN_EGG.get());
                    })
                    .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}