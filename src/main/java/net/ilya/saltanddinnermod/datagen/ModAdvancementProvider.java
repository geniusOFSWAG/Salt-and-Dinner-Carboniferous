package net.ilya.saltanddinnermod.datagen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.entity.ModEntities;
import net.ilya.saltanddinnermod.item.Moditems;
import net.ilya.saltanddinnermod.worldgen.biome.ModBiomes;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.FrameType;
import net.minecraft.advancements.critereon.ConsumeItemTrigger;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.InventoryChangeTrigger;
import net.minecraft.advancements.critereon.KilledTrigger;
import net.minecraft.advancements.critereon.LocationPredicate;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeAdvancementProvider;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModAdvancementProvider extends ForgeAdvancementProvider {

    public ModAdvancementProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries,
                                  ExistingFileHelper existingFileHelper) {
        super(output, registries, existingFileHelper, List.of(new CarbonAdvancements()));
    }

    private static final class CarbonAdvancements implements AdvancementGenerator {

        @Override
        public void generate(HolderLookup.Provider registries, Consumer<Advancement> saver,
                             ExistingFileHelper existingFileHelper) {
            Advancement root = Advancement.Builder.advancement()
                    .display(Moditems.SALT_CRYSTAL.get(),
                            title("root"), desc("root"),
                            new ResourceLocation(Saltanddinnermod.MOD_ID, "textures/block/limestone.png"),
                            FrameType.TASK, true, false, false)
                    .addCriterion("has_salt", InventoryChangeTrigger.TriggerInstance.hasItems(Moditems.RAW_SALT.get()))
                    .save(saver, loc("root"), existingFileHelper);

            Advancement whorl = itemAdv(root, "tooth_whorl_debate", Moditems.GIANT_TOOTH_WHORL.get(),
                    FrameType.GOAL, saver, existingFileHelper);

            itemAdv(whorl, "scissor_mouth", Moditems.EDESTUS_JAW_BLADE.get(),
                    FrameType.TASK, saver, existingFileHelper);

            itemAdv(root, "ironing_board", Moditems.STETHACANTHUS_ANVIL_BRUSH.get(),
                    FrameType.TASK, saver, existingFileHelper);

            itemAdv(root, "tully_mystery", Moditems.TULLIMONSTRUM_PROBOSCIS.get(),
                    FrameType.TASK, saver, existingFileHelper);

            Advancement.Builder.advancement()
                    .parent(whorl)
                    .display(Moditems.TOOTH_WHORL_FRAGMENT.get(),
                            title("rock_bottom"), desc("rock_bottom"),
                            null, FrameType.GOAL, true, true, false)
                    .addCriterion("in_vents", PlayerTrigger.TriggerInstance.located(
                            LocationPredicate.inBiome(ModBiomes.CARBON_HYDROTHERMAL_VENTS)))
                    .save(saver, loc("rock_bottom"), existingFileHelper);

            Advancement boomerang = itemAdv(root, "boomerang_head", Moditems.DIPLOCAULUS_BOOMERANG_HORN.get(),
                    FrameType.TASK, saver, existingFileHelper);

            itemAdv(boomerang, "six_toes", Moditems.PEDERPES_SIX_TOED_CLAW.get(),
                    FrameType.TASK, saver, existingFileHelper);

            itemAdv(boomerang, "moved_out", Moditems.HYLONOMUS_SHED_SKIN.get(),
                    FrameType.TASK, saver, existingFileHelper);

            Advancement oxygen = itemAdv(root, "oxygen_overdose", Moditems.MEGANEUROPSIS_GIANT_WING.get(),
                    FrameType.TASK, saver, existingFileHelper);

            itemAdv(oxygen, "nope_scorpion", Moditems.SCORPION_STINGER.get(),
                    FrameType.TASK, saver, existingFileHelper);

            Advancement.Builder.advancement()
                    .parent(oxygen)
                    .display(Moditems.ARTHROPLEURA_CHESTPLATE.get(),
                            title("carpet_armor"), desc("carpet_armor"),
                            null, FrameType.GOAL, true, true, false)
                    .addCriterion("full_set", InventoryChangeTrigger.TriggerInstance.hasItems(
                            Moditems.ARTHROPLEURA_HELMET.get(),
                            Moditems.ARTHROPLEURA_CHESTPLATE.get(),
                            Moditems.ARTHROPLEURA_LEGGINGS.get(),
                            Moditems.ARTHROPLEURA_BOOTS.get()))
                    .save(saver, loc("carpet_armor"), existingFileHelper);

            Advancement frogs = consumeAdv(root, "french_cuisine", Moditems.COOKED_AMPHIBIAN_LEG.get(),
                    FrameType.TASK, saver, existingFileHelper);

            consumeAdv(frogs, "forbidden_sushi", Moditems.RAW_TRISTICHIUS.get(),
                    FrameType.TASK, saver, existingFileHelper);

            consumeAdv(frogs, "shark_soup_chef", Moditems.SHARK_FIN_SOUP.get(),
                    FrameType.GOAL, saver, existingFileHelper);

            Advancement salty = Advancement.Builder.advancement()
                    .parent(root)
                    .display(Moditems.SALT_CRYSTAL.get(),
                            title("salty_player"), desc("salty_player"),
                            null, FrameType.GOAL, true, true, false)
                    .addCriterion("kill_king_larva", KilledTrigger.TriggerInstance.playerKilledEntity(
                            EntityPredicate.Builder.entity().of(ModEntities.KING_LARVA.get())))
                    .save(saver, loc("salty_player"), existingFileHelper);

            itemAdv(salty, "acid_bath", Moditems.HYDROCHLORIC_ACID_BUCKET.get(),
                    FrameType.TASK, saver, existingFileHelper);

            Advancement spores = itemAdv(root, "ancient_allergy", Moditems.SPORE_DUST.get(),
                    FrameType.TASK, saver, existingFileHelper);

            itemAdv(spores, "carbon_park", Moditems.CARBON_AMBER.get(),
                    FrameType.GOAL, saver, existingFileHelper);

            Advancement.Builder.advancement()
                    .parent(whorl)
                    .display(Moditems.ERYOPS_CLAW.get(),
                            title("paleo_phd"), desc("paleo_phd"),
                            null, FrameType.CHALLENGE, true, true, false)
                    .addCriterion("has_whorl", InventoryChangeTrigger.TriggerInstance.hasItems(Moditems.GIANT_TOOTH_WHORL.get()))
                    .addCriterion("has_eryops", InventoryChangeTrigger.TriggerInstance.hasItems(Moditems.ERYOPS_CLAW.get()))
                    .addCriterion("has_horn", InventoryChangeTrigger.TriggerInstance.hasItems(Moditems.DIPLOCAULUS_BOOMERANG_HORN.get()))
                    .addCriterion("has_brush", InventoryChangeTrigger.TriggerInstance.hasItems(Moditems.STETHACANTHUS_ANVIL_BRUSH.get()))
                    .addCriterion("has_tully", InventoryChangeTrigger.TriggerInstance.hasItems(Moditems.TULLIMONSTRUM_PROBOSCIS.get()))
                    .save(saver, loc("paleo_phd"), existingFileHelper);
        }

        private static Advancement itemAdv(Advancement parent, String id, ItemLike item, FrameType frame,
                                           Consumer<Advancement> saver, ExistingFileHelper helper) {
            return Advancement.Builder.advancement()
                    .parent(parent)
                    .display(item, title(id), desc(id), null, frame, true, true, false)
                    .addCriterion("has_" + id, InventoryChangeTrigger.TriggerInstance.hasItems(item))
                    .save(saver, loc(id), helper);
        }

        private static Advancement consumeAdv(Advancement parent, String id, ItemLike food, FrameType frame,
                                              Consumer<Advancement> saver, ExistingFileHelper helper) {
            return Advancement.Builder.advancement()
                    .parent(parent)
                    .display(food, title(id), desc(id), null, frame, true, true, false)
                    .addCriterion("eat_" + id, ConsumeItemTrigger.TriggerInstance.usedItem(food))
                    .save(saver, loc(id), helper);
        }

        private static ResourceLocation loc(String id) {
            return new ResourceLocation(Saltanddinnermod.MOD_ID, id);
        }

        private static Component title(String id) {
            return Component.translatable("advancements." + Saltanddinnermod.MOD_ID + "." + id + ".title");
        }

        private static Component desc(String id) {
            return Component.translatable("advancements." + Saltanddinnermod.MOD_ID + "." + id + ".description");
        }
    }
}