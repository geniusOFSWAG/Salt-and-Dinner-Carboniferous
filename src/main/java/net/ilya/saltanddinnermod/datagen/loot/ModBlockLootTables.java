package net.ilya.saltanddinnermod.datagen.loot;

import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.item.Moditems;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLootTables extends BlockLootSubProvider {
    public ModBlockLootTables() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        this.dropSelf(Modblocks.LIMESTONE.get());
        this.dropSelf(Modblocks.RUGOSA_BLOCK.get());
        this.dropSelf(Modblocks.FAVOSITES_BLOCK.get());
        this.dropSelf(Modblocks.CANINIA_BLOCK.get());
        this.dropSelf(Modblocks.LITHOSTROTION_BLOCK.get());
        this.dropSelf(Modblocks.SYRINGOPORIDAE_BLOCK.get());
        this.dropSelf(Modblocks.SOLENOPORA_BLOCK.get());
        this.dropSelf(Modblocks.EUGONOPHYLLUM_BLOCK.get());
        this.dropSelf(Modblocks.IVANOVIA_BLOCK.get());

        this.dropSelf(Modblocks.SALT_BLOCK.get());
        this.dropSelf(Modblocks.RAW_SALT_BLOCK.get());
        this.dropSelf(Modblocks.SALT_CRYSTAL_BLOCK.get());
        this.dropSelf(Modblocks.POINTED_SALT.get());

        this.add(Modblocks.BUDDING_SALT_BLOCK.get(), noDrop());
        this.add(Modblocks.SMALL_SALT_BUD.get(), noDrop());
        this.add(Modblocks.MEDIUM_SALT_BUD.get(), noDrop());
        this.add(Modblocks.LARGE_SALT_BUD.get(), noDrop());
        this.add(Modblocks.BLACK_SMOKER.get(), noDrop());
        this.dropSelf(Modblocks.PALEOZOIC_FOSSIL_DEPOSIT.get());

        this.dropSelf(Modblocks.LEPIDODENDRON_LOG.get());
        this.dropSelf(Modblocks.LEPIDODENDRON_PLANKS.get());
        this.add(Modblocks.LEPIDODENDRON_LEAVES.get(), block ->
                createLeavesDrops(block, Modblocks.CARBON_FERN.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        this.dropSelf(Modblocks.SIGILLARIA_LOG.get());
        this.dropSelf(Modblocks.SIGILLARIA_PLANKS.get());
        this.add(Modblocks.SIGILLARIA_LEAVES.get(), block ->
                createLeavesDrops(block, Modblocks.CARBON_FERN.get(), NORMAL_LEAVES_SAPLING_CHANCES));

        this.dropSelf(Modblocks.CALAMITES_STALK.get());
        this.dropSelf(Modblocks.CARBON_FERN.get());

        this.add(Modblocks.SALT_CLUSTER.get(), block ->
                createSilkTouchDispatchTable(block,
                        LootItem.lootTableItem(Moditems.SALT_CRYSTAL.get())
                                .apply(SetItemCountFunction.setCount(ConstantValue.exactly(4.0F)))
                                .apply(ApplyBonusCount.addOreBonusCount(Enchantments.BLOCK_FORTUNE))));

        this.add(Modblocks.SALT_ORE.get(),
                block -> createOreDrop(Modblocks.SALT_ORE.get(), Moditems.RAW_SALT.get()));
        this.add(Modblocks.DEEPSLATE_SALT_ORE.get(),
                block -> createOreDrop(Modblocks.DEEPSLATE_SALT_ORE.get(), Moditems.RAW_SALT.get()));

        this.dropSelf(Modblocks.PALAEOCHARA.get());
        this.dropSelf(Modblocks.ASTEROPHYLLITES.get());
        this.dropSelf(Modblocks.SPHENOPHYLLUM.get());
        this.dropSelf(Modblocks.LYCOPODIOPSIDA.get());
        this.dropSelf(Modblocks.SELAGINELLA.get());
        this.dropSelf(Modblocks.EPIDRYOS.get());
        this.dropSelf(Modblocks.ANNULARIA.get());
        this.dropSelf(Modblocks.CHAROPHYTA.get());
        this.dropSelf(Modblocks.CALAMOSTACHYS.get());
        this.dropSelf(Modblocks.CHALONERIA.get());
        this.dropSelf(Modblocks.DASYCLADALES.get());
        this.dropSelf(Modblocks.RED_ALGAE.get());
        this.dropSelf(Modblocks.ISOETES.get());
        this.dropSelf(Modblocks.EQUISETALES.get());

        this.dropSelf(Modblocks.RUGOSA.get());
        this.dropSelf(Modblocks.FAVOSITES.get());
        this.dropSelf(Modblocks.EUGONOPHYLLUM.get());
        this.dropSelf(Modblocks.IVANOVIA.get());
        this.dropSelf(Modblocks.SYRINGOPORIDAE.get());
        this.dropSelf(Modblocks.LITHOSTROTION.get());
        this.dropSelf(Modblocks.CANINIA.get());
        this.dropSelf(Modblocks.SOLENOPORA.get());
        this.dropSelf(Modblocks.GIANT_HORSETAIL.get());
        this.dropSelf(Modblocks.SHORELINE_DEBRIS.get());
        this.add(Modblocks.SHORELINE_DEBRIS.get(), noDrop());

        this.add(Modblocks.MEDULLOSA.get(), block -> createSinglePropConditionTable(
                block, DoublePlantBlock.HALF, DoubleBlockHalf.LOWER));
        this.add(Modblocks.PSARONIUS.get(), block -> createSinglePropConditionTable(
                block, DoublePlantBlock.HALF, DoubleBlockHalf.LOWER));

    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return Modblocks.BLOCKS.getEntries().stream()
                .map(RegistryObject::get)
                .filter(block -> block != Modblocks.HYDROCHLORIC_ACID_BLOCK.get())::iterator;
    }
}