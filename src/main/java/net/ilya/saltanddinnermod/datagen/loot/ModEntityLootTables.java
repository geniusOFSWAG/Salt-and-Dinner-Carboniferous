package net.ilya.saltanddinnermod.datagen.loot;

import net.ilya.saltanddinnermod.entity.ModEntities;
import net.ilya.saltanddinnermod.item.Moditems;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.LootingEnchantFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.functions.SmeltItemFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithLootingCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.registries.RegistryObject;

import java.util.stream.Stream;

public class ModEntityLootTables extends EntityLootSubProvider {

    public ModEntityLootTables() {
        super(FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    public void generate() {
        this.add(ModEntities.SALT_LARVA.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Moditems.RAW_SALT.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F))))));

        this.add(ModEntities.KING_LARVA.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Moditems.SALT_CRYSTAL.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 5.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(1.0F, 2.0F)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Moditems.RAW_SALT.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(4.0F, 8.0F))))));

        this.add(ModEntities.GIANT_CENTIPEDE.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Moditems.CENTIPEDE_FANG.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Moditems.RAW_ARTHROPLEURA_MEAT.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                                .apply(SmeltItemFunction.smelted().when(LootItemEntityPropertyCondition.hasProperties(
                                        LootContext.EntityTarget.THIS, ENTITY_ON_FIRE))))));

        this.add(ModEntities.ARTHROPLEURA.get(), LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Moditems.RAW_ARTHROPLEURA_MEAT.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(2.0F, 4.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)))
                                .apply(SmeltItemFunction.smelted().when(LootItemEntityPropertyCondition.hasProperties(
                                        LootContext.EntityTarget.THIS, ENTITY_ON_FIRE)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Moditems.ARTHROPLEURA_SHELL_PIECE.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 3.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 2.0F))))));

        addMeatAndTrophy(ModEntities.HELICOPRION_BESSONOWI.get(),
                Moditems.RAW_SHARK_MEAT.get(), 2.0F, 3.0F,
                Moditems.TOOTH_WHORL_FRAGMENT.get(), 0.55F);

        addMeatAndTrophy(ModEntities.HELICOPRION_DAVISII.get(),
                Moditems.RAW_SHARK_MEAT.get(), 3.0F, 5.0F,
                Moditems.GIANT_TOOTH_WHORL.get(), 0.45F);

        addMeatAndTrophy(ModEntities.EDESTUS.get(),
                Moditems.RAW_SHARK_MEAT.get(), 2.0F, 3.0F,
                Moditems.EDESTUS_JAW_BLADE.get(), 0.50F);

        addMeatAndTrophy(ModEntities.HYBODUS.get(),
                Moditems.RAW_SHARK_MEAT.get(), 1.0F, 2.0F,
                Moditems.HYBODUS_FIN_SPINE.get(), 0.55F);

        addMeatAndTrophy(ModEntities.STETHACANTHUS.get(),
                Moditems.RAW_SHARK_MEAT.get(), 1.0F, 2.0F,
                Moditems.STETHACANTHUS_ANVIL_BRUSH.get(), 0.50F);

        addMeatAndTrophy(ModEntities.ORODUS.get(),
                Moditems.RAW_SHARK_MEAT.get(), 1.0F, 3.0F,
                Moditems.ORODUS_CRUSHING_PLATE.get(), 0.55F);

        addMeatAndTrophy(ModEntities.TRISTICHIUS.get(),
                Moditems.RAW_TRISTICHIUS.get(), 1.0F, 1.0F,
                Moditems.VENOMOUS_FIN_SPINE.get(), 0.45F);

        addMeatAndTrophy(ModEntities.XENACANTHUS.get(),
                Moditems.RAW_SHARK_MEAT.get(), 1.0F, 2.0F,
                Moditems.XENACANTHUS_OCCIPITAL_SPINE.get(), 0.50F);

        addMeatAndTrophy(ModEntities.CTENACANTHUS.get(),
                Moditems.RAW_SHARK_MEAT.get(), 1.0F, 3.0F,
                Moditems.CTENACANTHUS_COMB_SPINE.get(), 0.50F);

        addMeatAndTrophy(ModEntities.TULLIMONSTRUM.get(),
                Moditems.RAW_CARBON_FISH.get(), 1.0F, 2.0F,
                Moditems.TULLIMONSTRUM_PROBOSCIS.get(), 0.45F);

        addMeatAndTrophy(ModEntities.EURYNOTUS.get(),
                Moditems.RAW_CARBON_FISH.get(), 1.0F, 1.0F,
                Moditems.EURYNOTUS_GANOID_SCALE.get(), 0.55F);

        addMeatAndTrophy(ModEntities.ERYOPS.get(),
                Moditems.RAW_AMPHIBIAN_LEG.get(), 1.0F, 2.0F,
                Moditems.ERYOPS_CLAW.get(), 0.55F);

        addMeatAndTrophy(ModEntities.EDOPS.get(),
                Moditems.RAW_AMPHIBIAN_LEG.get(), 1.0F, 2.0F,
                Moditems.EDOPS_CRANIAL_PLATE.get(), 0.50F);

        addMeatAndTrophy(ModEntities.EOGYRINUS.get(),
                Moditems.RAW_AMPHIBIAN_LEG.get(), 2.0F, 3.0F,
                Moditems.EOGYRINUS_FANG.get(), 0.55F);

        addMeatAndTrophy(ModEntities.ANTHRACOSAURUS.get(),
                Moditems.RAW_AMPHIBIAN_LEG.get(), 2.0F, 3.0F,
                Moditems.ANTHRACOSAURUS_OSTEODERM.get(), 0.55F);

        addMeatAndTrophy(ModEntities.PROTEROGYRINUS.get(),
                Moditems.RAW_AMPHIBIAN_LEG.get(), 1.0F, 2.0F,
                Moditems.PROTEROGYRINUS_TAIL_FIN.get(), 0.50F);

        addMeatAndTrophy(ModEntities.PHOLIDERPETON.get(),
                Moditems.RAW_AMPHIBIAN_LEG.get(), 1.0F, 2.0F,
                Moditems.PHOLIDERPETON_RIB.get(), 0.50F);

        addMeatAndTrophy(ModEntities.CRASSIGYRINUS.get(),
                Moditems.RAW_AMPHIBIAN_LEG.get(), 1.0F, 2.0F,
                Moditems.CRASSIGYRINUS_JAW_SHARD.get(), 0.50F);

        addMeatAndTrophy(ModEntities.GREERERPETON.get(),
                Moditems.RAW_AMPHIBIAN_LEG.get(), 1.0F, 2.0F,
                Moditems.GREERERPETON_LATERAL_SCALE.get(), 0.50F);

        addMeatAndTrophy(ModEntities.MEGALOCEPHALUS.get(),
                Moditems.RAW_AMPHIBIAN_LEG.get(), 1.0F, 2.0F,
                Moditems.MEGALOCEPHALUS_EYE_RING.get(), 0.50F);

        addMeatAndTrophy(ModEntities.DIPLOCAULUS.get(),
                Moditems.RAW_NEWT_TAIL.get(), 1.0F, 1.0F,
                Moditems.DIPLOCAULUS_BOOMERANG_HORN.get(), 0.45F);

        addMeatAndTrophy(ModEntities.ADELOGYRINUS.get(),
                Moditems.RAW_NEWT_TAIL.get(), 1.0F, 1.0F,
                Moditems.ADELOGYRINUS_SKULL_HORN.get(), 0.45F);

        addMeatAndTrophy(ModEntities.PEDERPES.get(),
                Moditems.RAW_NEWT_TAIL.get(), 1.0F, 1.0F,
                Moditems.PEDERPES_SIX_TOED_CLAW.get(), 0.45F);

        addMeatAndTrophy(ModEntities.HYLONOMUS.get(),
                Moditems.RAW_NEWT_TAIL.get(), 1.0F, 1.0F,
                Moditems.HYLONOMUS_SHED_SKIN.get(), 0.50F);

        addMeatAndTrophy(ModEntities.AMPHIBAMUS.get(),
                Moditems.RAW_NEWT_TAIL.get(), 1.0F, 1.0F,
                Moditems.AMPHIBAMUS_TYMPANUM.get(), 0.50F);

        addInsectLoot(ModEntities.MEGANEURA.get(), Moditems.MEGANEURA_IRIDESCENT_WING.get(), 0.50F);
        addInsectLoot(ModEntities.MEGANEUROPSIS.get(), Moditems.MEGANEUROPSIS_GIANT_WING.get(), 0.55F);
        addInsectLoot(ModEntities.BOJOPHLEBIA.get(), Moditems.BOJOPHLEBIA_MAYFLY_FILAMENT.get(), 0.50F);
        addInsectLoot(ModEntities.PROTOPHASMA.get(), Moditems.PROTOPHASMA_LEAF_WING.get(), 0.50F);

        addMeatAndTrophy(ModEntities.EUPHOBERIA.get(),
                Moditems.RAW_ARTHROPLEURA_MEAT.get(), 1.0F, 1.0F,
                Moditems.EUPHOBERIA_FORKED_SPINE.get(), 0.50F);

        addMeatAndTrophy(ModEntities.PULMONOSCORPIUS.get(),
                Moditems.RAW_ARTHROPLEURA_MEAT.get(), 1.0F, 2.0F,
                Moditems.SCORPION_STINGER.get(), 0.55F);
    }

    private static Item ADELOgYRINUS_FIX() {
        return Moditems.ADELOGYRINUS_SKULL_HORN.get();
    }

    private void addMeatAndTrophy(EntityType<?> type, Item meat, float minMeat, float maxMeat,
                                  Item trophy, float trophyChance) {
        this.add(type, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(meat)
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(minMeat, maxMeat)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)))
                                .apply(SmeltItemFunction.smelted().when(LootItemEntityPropertyCondition.hasProperties(
                                        LootContext.EntityTarget.THIS, ENTITY_ON_FIRE)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(trophy)
                                .when(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(trophyChance, 0.12F)))));
    }

    private void addInsectLoot(EntityType<?> type, Item trophy, float trophyChance) {
        this.add(type, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(Moditems.ROASTED_INSECT_ABDOMEN.get())
                                .apply(SetItemCountFunction.setCount(UniformGenerator.between(1.0F, 2.0F)))
                                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0.0F, 1.0F)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(LootItem.lootTableItem(trophy)
                                .when(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(trophyChance, 0.12F)))));
    }

    @Override
    protected Stream<EntityType<?>> getKnownEntityTypes() {
        return ModEntities.ENTITY_TYPES.getEntries().stream().map(RegistryObject::get);
    }
}