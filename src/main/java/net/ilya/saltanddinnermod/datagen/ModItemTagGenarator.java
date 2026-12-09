package net.ilya.saltanddinnermod.datagen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.item.Moditems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagGenarator extends ItemTagsProvider {

    public static final TagKey<Item> FORGE_RAW_FISHES = ItemTags.create(new ResourceLocation("forge", "raw_fishes"));
    public static final TagKey<Item> FORGE_COOKED_FISHES = ItemTags.create(new ResourceLocation("forge", "cooked_fishes"));
    public static final TagKey<Item> FORGE_RAW_MEATS = ItemTags.create(new ResourceLocation("forge", "raw_meats"));
    public static final TagKey<Item> FORGE_COOKED_MEATS = ItemTags.create(new ResourceLocation("forge", "cooked_meats"));
    public static final TagKey<Item> FORGE_SALT = ItemTags.create(new ResourceLocation("forge", "salt"));
    public static final TagKey<Item> CARBON_TROPHIES = ItemTags.create(new ResourceLocation(Saltanddinnermod.MOD_ID, "carbon_trophies"));

    public ModItemTagGenarator(PackOutput p_275343_, CompletableFuture<HolderLookup.Provider> p_275729_,
                               CompletableFuture<TagLookup<Block>> p_275322_, @Nullable ExistingFileHelper existingFileHelper) {
        super(p_275343_, p_275729_, p_275322_, Saltanddinnermod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(ItemTags.TRIMMABLE_ARMOR)
                .add(Moditems.ARTHROPLEURA_HELMET.get())
                .add(Moditems.ARTHROPLEURA_CHESTPLATE.get())
                .add(Moditems.ARTHROPLEURA_LEGGINGS.get())
                .add(Moditems.ARTHROPLEURA_BOOTS.get());

        this.tag(ItemTags.FISHES)
                .add(Moditems.RAW_CARBON_FISH.get())
                .add(Moditems.COOKED_CARBON_FISH.get())
                .add(Moditems.RAW_TRISTICHIUS.get())
                .add(Moditems.COOKED_TRISTICHIUS.get());

        this.tag(FORGE_RAW_FISHES)
                .add(Moditems.RAW_CARBON_FISH.get())
                .add(Moditems.RAW_TRISTICHIUS.get())
                .add(Moditems.RAW_SHARK_MEAT.get());

        this.tag(FORGE_COOKED_FISHES)
                .add(Moditems.COOKED_CARBON_FISH.get())
                .add(Moditems.COOKED_TRISTICHIUS.get())
                .add(Moditems.COOKED_SHARK_MEAT.get());

        this.tag(FORGE_RAW_MEATS)
                .add(Moditems.RAW_ARTHROPLEURA_MEAT.get())
                .add(Moditems.RAW_SHARK_MEAT.get())
                .add(Moditems.RAW_AMPHIBIAN_LEG.get())
                .add(Moditems.RAW_NEWT_TAIL.get());

        this.tag(FORGE_COOKED_MEATS)
                .add(Moditems.COOKED_ARTHROPLEURA_MEAT.get())
                .add(Moditems.COOKED_SHARK_MEAT.get())
                .add(Moditems.COOKED_AMPHIBIAN_LEG.get())
                .add(Moditems.COOKED_NEWT_TAIL.get())
                .add(Moditems.ROASTED_INSECT_ABDOMEN.get());

        this.tag(FORGE_SALT)
                .add(Moditems.SALT.get())
                .add(Moditems.CRUSHED_SALT.get());

        this.tag(Tags.Items.GEMS)
                .add(Moditems.SALT_CRYSTAL.get())
                .add(Moditems.CARBON_AMBER.get());

        this.tag(CARBON_TROPHIES)
                .add(Moditems.TOOTH_WHORL_FRAGMENT.get())
                .add(Moditems.GIANT_TOOTH_WHORL.get())
                .add(Moditems.EDESTUS_JAW_BLADE.get())
                .add(Moditems.HYBODUS_FIN_SPINE.get())
                .add(Moditems.STETHACANTHUS_ANVIL_BRUSH.get())
                .add(Moditems.ORODUS_CRUSHING_PLATE.get())
                .add(Moditems.VENOMOUS_FIN_SPINE.get())
                .add(Moditems.XENACANTHUS_OCCIPITAL_SPINE.get())
                .add(Moditems.CTENACANTHUS_COMB_SPINE.get())
                .add(Moditems.TULLIMONSTRUM_PROBOSCIS.get())
                .add(Moditems.EURYNOTUS_GANOID_SCALE.get())
                .add(Moditems.ERYOPS_CLAW.get())
                .add(Moditems.EDOPS_CRANIAL_PLATE.get())
                .add(Moditems.EOGYRINUS_FANG.get())
                .add(Moditems.ANTHRACOSAURUS_OSTEODERM.get())
                .add(Moditems.PROTEROGYRINUS_TAIL_FIN.get())
                .add(Moditems.PHOLIDERPETON_RIB.get())
                .add(Moditems.CRASSIGYRINUS_JAW_SHARD.get())
                .add(Moditems.GREERERPETON_LATERAL_SCALE.get())
                .add(Moditems.MEGALOCEPHALUS_EYE_RING.get())
                .add(Moditems.DIPLOCAULUS_BOOMERANG_HORN.get())
                .add(Moditems.ADELOGYRINUS_SKULL_HORN.get())
                .add(Moditems.PEDERPES_SIX_TOED_CLAW.get())
                .add(Moditems.HYLONOMUS_SHED_SKIN.get())
                .add(Moditems.AMPHIBAMUS_TYMPANUM.get())
                .add(Moditems.MEGANEURA_IRIDESCENT_WING.get())
                .add(Moditems.MEGANEUROPSIS_GIANT_WING.get())
                .add(Moditems.BOJOPHLEBIA_MAYFLY_FILAMENT.get())
                .add(Moditems.PROTOPHASMA_LEAF_WING.get())
                .add(Moditems.EUPHOBERIA_FORKED_SPINE.get())
                .add(Moditems.SCORPION_STINGER.get());

        this.tag(ItemTags.LOGS)
                .add(Modblocks.LEPIDODENDRON_LOG.get().asItem())
                .add(Modblocks.SIGILLARIA_LOG.get().asItem());

        this.tag(ItemTags.PLANKS)
                .add(Modblocks.LEPIDODENDRON_PLANKS.get().asItem())
                .add(Modblocks.SIGILLARIA_PLANKS.get().asItem());

        this.tag(ItemTags.LEAVES)
                .add(Modblocks.LEPIDODENDRON_LEAVES.get().asItem())
                .add(Modblocks.SIGILLARIA_LEAVES.get().asItem());
    }
}