package net.ilya.saltanddinnermod.item;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.effect.ModEffects;
import net.ilya.saltanddinnermod.entity.ModEntities;
import net.ilya.saltanddinnermod.fluid.ModFluids;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class Moditems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Saltanddinnermod.MOD_ID);

    public static final RegistryObject<Item> SALT = ITEMS.register("salt",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> RAW_SALT = ITEMS.register("raw_salt",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CRUSHED_SALT = ITEMS.register("crushed_salt",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(0)
                    .saturationMod(0.0F)
                    .alwaysEat()
                    .effect(() -> new MobEffectInstance(ModEffects.DEHYDRATION.get(), 300, 0), 1.0F)
                    .build())));

    public static final RegistryObject<Item> SALT_CRYSTAL = ITEMS.register("salt_crystal",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> HYDROCHLORIC_ACID_BUCKET = ITEMS.register("hydrochloric_acid_bucket",
            () -> new BucketItem(ModFluids.SOURCE_HYDROCHLORIC_ACID,
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

    public static final RegistryObject<Item> SALT_SOLUTION_BUCKET = ITEMS.register("salt_solution_bucket",
            () -> new BucketItem(ModFluids.SOURCE_SALT_SOLUTION,
                    new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

    public static final RegistryObject<Item> SALT_SOLUTION_BOTTLE = ITEMS.register("salt_solution_bottle",
            () -> new Item(new Item.Properties().stacksTo(16).food(new FoodProperties.Builder()
                    .alwaysEat()
                    .effect(() -> new MobEffectInstance(ModEffects.DEHYDRATION.get(), 400, 0), 1.0F)
                    .build())) {
                @Override
                public UseAnim getUseAnimation(ItemStack pStack) {
                    return UseAnim.DRINK;
                }

                @Override
                public SoundEvent getDrinkingSound() {
                    return SoundEvents.GENERIC_DRINK;
                }

                @Override
                public ItemStack finishUsingItem(ItemStack pStack, Level pLevel, LivingEntity pEntity) {
                    ItemStack result = super.finishUsingItem(pStack, pLevel, pEntity);
                    if (pEntity instanceof Player player && !player.getAbilities().instabuild) {
                        ItemStack emptyBottle = new ItemStack(Items.GLASS_BOTTLE);
                        if (result.isEmpty()) return emptyBottle;
                        if (!player.getInventory().add(emptyBottle)) {
                            player.drop(emptyBottle, false);
                        }
                    }
                    return result;
                }
            });

    public static final RegistryObject<Item> RAW_ARTHROPLEURA_MEAT = ITEMS.register("raw_arthropleura_meat",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(3).saturationMod(0.3F).meat()
                    .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 200, 0), 0.6F)
                    .build())));

    public static final RegistryObject<Item> COOKED_ARTHROPLEURA_MEAT = ITEMS.register("cooked_arthropleura_meat",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(8).saturationMod(0.8F).meat()
                    .build())));

    public static final RegistryObject<Item> ARTHROPLEURA_SHELL_PIECE = ITEMS.register("arthropleura_shell_piece",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ARTHROPLEURA_MEAL = ITEMS.register("arthropleura_meal",
            () -> new BowlFoodItem(new Item.Properties().stacksTo(1).food(new FoodProperties.Builder()
                    .nutrition(12).saturationMod(0.9F)
                    .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0), 1.0F)
                    .build())));

    public static final RegistryObject<Item> CENTIPEDE_FANG = ITEMS.register("centipede_fang",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SALT_LARVA_SPAWN_EGG = ITEMS.register("salt_larva_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SALT_LARVA, 0xE6B8A2, 0x6E3538, new Item.Properties()));

    public static final RegistryObject<Item> ARTHROPLEURA_SPAWN_EGG = ITEMS.register("arthropleura_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ARTHROPLEURA, 0x1D4E5F, 0xD96B27, new Item.Properties()));

    public static final RegistryObject<Item> GIANT_CENTIPEDE_SPAWN_EGG = ITEMS.register("giant_centipede_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GIANT_CENTIPEDE, 0x3D1E1E, 0xA83232, new Item.Properties()));

    public static final RegistryObject<Item> KING_LARVA_SPAWN_EGG = ITEMS.register("king_larva_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.KING_LARVA, 0xC99A86, 0x8CE3FF, new Item.Properties()));
    public static final RegistryObject<Item> MEGANEURA_SPAWN_EGG = ITEMS.register("meganeura_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MEGANEURA, 0x227C5E, 0xD64E26,
                    new Item.Properties()));

    public static final RegistryObject<Item> PULMONOSCORPIUS_SPAWN_EGG = ITEMS.register("pulmonoscorpius_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PULMONOSCORPIUS, 0x362A26, 0xE4AE34,
                    new Item.Properties()));
    public static final RegistryObject<Item> XENACANTHUS_SPAWN_EGG = ITEMS.register("xenacanthus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.XENACANTHUS, 0x2F4454, 0x8F4238,
                    new Item.Properties()));

    public static final RegistryObject<Item> DIPLOCAULUS_SPAWN_EGG = ITEMS.register("diplocaulus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.DIPLOCAULUS, 0x4E663B, 0x2A3822,
                    new Item.Properties()));

    public static final RegistryObject<Item> MEGANEUROPSIS_SPAWN_EGG = ITEMS.register("meganeuropsis_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MEGANEUROPSIS, 0x284B36, 0xA8C66C, new Item.Properties()));
    public static final RegistryObject<Item> BOJOPHLEBIA_SPAWN_EGG = ITEMS.register("bojophlebia_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BOJOPHLEBIA, 0x5C6B4E, 0xD4C88A, new Item.Properties()));
    public static final RegistryObject<Item> PROTOPHASMA_SPAWN_EGG = ITEMS.register("protophasma_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PROTOPHASMA, 0x4E5D3E, 0x8FA373, new Item.Properties()));
    public static final RegistryObject<Item> PROTEROGYRINUS_SPAWN_EGG = ITEMS.register("proterogyrinus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PROTEROGYRINUS, 0x3A4A36, 0x8C7A52, new Item.Properties()));
    public static final RegistryObject<Item> GREERERPETON_SPAWN_EGG = ITEMS.register("greererpeton_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.GREERERPETON, 0x2F3E38, 0x6D8276, new Item.Properties()));
    public static final RegistryObject<Item> PHOLIDERPETON_SPAWN_EGG = ITEMS.register("pholiderpeton_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PHOLIDERPETON, 0x353E2D, 0x7A6648, new Item.Properties()));
    public static final RegistryObject<Item> PEDERPES_SPAWN_EGG = ITEMS.register("pederpes_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PEDERPES, 0x4A543B, 0x9CA686, new Item.Properties()));
    public static final RegistryObject<Item> HYLONOMUS_SPAWN_EGG = ITEMS.register("hylonomus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HYLONOMUS, 0x594A36, 0x8C9E6E, new Item.Properties()));
    public static final RegistryObject<Item> AMPHIBAMUS_SPAWN_EGG = ITEMS.register("amphibamus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.AMPHIBAMUS, 0x485E42, 0xA8B87C, new Item.Properties()));
    public static final RegistryObject<Item> EUPHOBERIA_SPAWN_EGG = ITEMS.register("euphoberia_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EUPHOBERIA, 0x3B2B23, 0x8A5A3C, new Item.Properties()));
    public static final RegistryObject<Item> CTENACANTHUS_SPAWN_EGG = ITEMS.register("ctenacanthus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CTENACANTHUS, 0x36424A, 0x9AA6AD, new Item.Properties()));
    public static final RegistryObject<Item> TULLIMONSTRUM_SPAWN_EGG = ITEMS.register("tullimonstrum_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TULLIMONSTRUM, 0x5C4856, 0xB89AA8, new Item.Properties()));
    public static final RegistryObject<Item> ADELOGYRINUS_SPAWN_EGG = ITEMS.register("adelogyrinus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ADELOGYRINUS, 0x384A3C, 0x6E8572, new Item.Properties()));
    public static final RegistryObject<Item> EURYNOTUS_SPAWN_EGG = ITEMS.register("eurynotus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EURYNOTUS, 0x4A5E68, 0xB5C4B8, new Item.Properties()));
    public static final RegistryObject<Item> ANTHRACOSAURUS_SPAWN_EGG = ITEMS.register("anthracosaurus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ANTHRACOSAURUS, 0x2B241E, 0x8F472B, new Item.Properties()));
    public static final RegistryObject<Item> CRASSIGYRINUS_SPAWN_EGG = ITEMS.register("crassigyrinus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CRASSIGYRINUS, 0x1F3633, 0x6D998E, new Item.Properties()));
    public static final RegistryObject<Item> EOGYRINUS_SPAWN_EGG = ITEMS.register("eogyrinus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EOGYRINUS, 0x243326, 0x7A8C56, new Item.Properties()));
    public static final RegistryObject<Item> ERYOPS_SPAWN_EGG = ITEMS.register("eryops_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ERYOPS, 0x4A3A28, 0xB87338, new Item.Properties()));
    public static final RegistryObject<Item> MEGALOCEPHALUS_SPAWN_EGG = ITEMS.register("megalocephalus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.MEGALOCEPHALUS, 0x333D3B, 0x8FA39E, new Item.Properties()));
    public static final RegistryObject<Item> EDOPS_SPAWN_EGG = ITEMS.register("edops_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EDOPS, 0x3D2E24, 0x9E7B56, new Item.Properties()));
    public static final RegistryObject<Item> HELICOPRION_BESSONOWI_SPAWN_EGG = ITEMS.register("helicoprion_bessonowi_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HELICOPRION_BESSONOWI, 0x1E3244, 0xC4CED2, new Item.Properties()));

    public static final RegistryObject<Item> HELICOPRION_DAVISII_SPAWN_EGG = ITEMS.register("helicoprion_davisii_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HELICOPRION_DAVISII, 0x16263A, 0x9FB2BE, new Item.Properties()));

    public static final RegistryObject<Item> EDESTUS_SPAWN_EGG = ITEMS.register("edestus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.EDESTUS, 0x2C3842, 0xE6E2D6, new Item.Properties()));

    public static final RegistryObject<Item> HYBODUS_SPAWN_EGG = ITEMS.register("hybodus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.HYBODUS, 0x4A402E, 0xD2C8B2, new Item.Properties()));

    public static final RegistryObject<Item> STETHACANTHUS_SPAWN_EGG = ITEMS.register("stethacanthus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.STETHACANTHUS, 0x323846, 0xB8C0CC, new Item.Properties()));

    public static final RegistryObject<Item> ORODUS_SPAWN_EGG = ITEMS.register("orodus_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ORODUS, 0x544836, 0xD6CCB8, new Item.Properties()));

    public static final RegistryObject<Item> TRISTICHIUS_SPAWN_EGG = ITEMS.register("tristychius_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.TRISTICHIUS, 0x384C3A, 0xC6D4C2, new Item.Properties()));
    public static final RegistryObject<Item> ARTHROPLEURA_HELMET = ITEMS.register("arthropleura_helmet",
            () -> new ArmorItem(ModArmorMaterials.ARTHROPLEURA_CHITIN, ArmorItem.Type.HELMET, new Item.Properties()));

    public static final RegistryObject<Item> ARTHROPLEURA_CHESTPLATE = ITEMS.register("arthropleura_chestplate",
            () -> new ArmorItem(ModArmorMaterials.ARTHROPLEURA_CHITIN, ArmorItem.Type.CHESTPLATE, new Item.Properties()));

    public static final RegistryObject<Item> ARTHROPLEURA_LEGGINGS = ITEMS.register("arthropleura_leggings",
            () -> new ArmorItem(ModArmorMaterials.ARTHROPLEURA_CHITIN, ArmorItem.Type.LEGGINGS, new Item.Properties()));

    public static final RegistryObject<Item> ARTHROPLEURA_BOOTS = ITEMS.register("arthropleura_boots",
            () -> new ArmorItem(ModArmorMaterials.ARTHROPLEURA_CHITIN, ArmorItem.Type.BOOTS, new Item.Properties()));

    public static final RegistryObject<Item> RAW_SHARK_MEAT = ITEMS.register("raw_shark_meat",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(3).saturationMod(0.3F).meat()
                    .effect(() -> new MobEffectInstance(MobEffects.HUNGER, 200, 0), 0.3F).build())));

    public static final RegistryObject<Item> COOKED_SHARK_MEAT = ITEMS.register("cooked_shark_meat",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(9).saturationMod(0.85F).meat()
                    .effect(() -> new MobEffectInstance(MobEffects.DAMAGE_BOOST, 300, 0), 1.0F).build())));

    public static final RegistryObject<Item> SHARK_FIN_SOUP = ITEMS.register("shark_fin_soup",
            () -> new BowlFoodItem(new Item.Properties().stacksTo(1).food(new FoodProperties.Builder()
                    .nutrition(11).saturationMod(0.9F)
                    .effect(() -> new MobEffectInstance(MobEffects.WATER_BREATHING, 1200, 0), 1.0F)
                    .effect(() -> new MobEffectInstance(MobEffects.DOLPHINS_GRACE, 600, 0), 1.0F).build())));

    public static final RegistryObject<Item> RAW_CARBON_FISH = ITEMS.register("raw_carbon_fish",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationMod(0.2F).build())));

    public static final RegistryObject<Item> COOKED_CARBON_FISH = ITEMS.register("cooked_carbon_fish",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationMod(0.7F).build())));

    public static final RegistryObject<Item> RAW_TRISTICHIUS = ITEMS.register("raw_tristychius",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder()
                    .nutrition(2).saturationMod(0.2F)
                    .effect(() -> new MobEffectInstance(MobEffects.POISON, 80, 0), 0.8F).build())));

    public static final RegistryObject<Item> COOKED_TRISTICHIUS = ITEMS.register("cooked_tristychius",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationMod(0.6F).build())));

    public static final RegistryObject<Item> RAW_AMPHIBIAN_LEG = ITEMS.register("raw_amphibian_leg",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationMod(0.3F).meat().build())));

    public static final RegistryObject<Item> COOKED_AMPHIBIAN_LEG = ITEMS.register("cooked_amphibian_leg",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationMod(0.8F).meat().build())));

    public static final RegistryObject<Item> RAW_NEWT_TAIL = ITEMS.register("raw_newt_tail",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationMod(0.2F).build())));

    public static final RegistryObject<Item> COOKED_NEWT_TAIL = ITEMS.register("cooked_newt_tail",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationMod(0.5F).build())));

    public static final RegistryObject<Item> ROASTED_INSECT_ABDOMEN = ITEMS.register("roasted_insect_abdomen",
            () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationMod(0.55F).build())));

    public static final RegistryObject<Item> TOOTH_WHORL_FRAGMENT = ITEMS.register("tooth_whorl_fragment", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GIANT_TOOTH_WHORL = ITEMS.register("giant_tooth_whorl", () -> new Item(new Item.Properties().rarity(Rarity.RARE)));
    public static final RegistryObject<Item> EDESTUS_JAW_BLADE = ITEMS.register("edestus_jaw_blade", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HYBODUS_FIN_SPINE = ITEMS.register("hybodus_fin_spine", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> STETHACANTHUS_ANVIL_BRUSH = ITEMS.register("stethacanthus_anvil_brush", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ORODUS_CRUSHING_PLATE = ITEMS.register("orodus_crushing_plate", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> VENOMOUS_FIN_SPINE = ITEMS.register("venomous_fin_spine", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> XENACANTHUS_OCCIPITAL_SPINE = ITEMS.register("xenacanthus_occipital_spine", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CTENACANTHUS_COMB_SPINE = ITEMS.register("ctenacanthus_comb_spine", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TULLIMONSTRUM_PROBOSCIS = ITEMS.register("tullimonstrum_proboscis", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> EURYNOTUS_GANOID_SCALE = ITEMS.register("eurynotus_ganoid_scale", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> ERYOPS_CLAW = ITEMS.register("eryops_claw", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> EDOPS_CRANIAL_PLATE = ITEMS.register("edops_cranial_plate", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> EOGYRINUS_FANG = ITEMS.register("eogyrinus_fang", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ANTHRACOSAURUS_OSTEODERM = ITEMS.register("anthracosaurus_osteoderm", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PROTEROGYRINUS_TAIL_FIN = ITEMS.register("proterogyrinus_tail_fin", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PHOLIDERPETON_RIB = ITEMS.register("pholiderpeton_rib", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CRASSIGYRINUS_JAW_SHARD = ITEMS.register("crassigyrinus_jaw_shard", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> GREERERPETON_LATERAL_SCALE = ITEMS.register("greererpeton_lateral_scale", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MEGALOCEPHALUS_EYE_RING = ITEMS.register("megalocephalus_eye_ring", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> DIPLOCAULUS_BOOMERANG_HORN = ITEMS.register("diplocaulus_boomerang_horn", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> ADELOGYRINUS_SKULL_HORN = ITEMS.register("adelogyrinus_skull_horn", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PEDERPES_SIX_TOED_CLAW = ITEMS.register("pederpes_six_toed_claw", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HYLONOMUS_SHED_SKIN = ITEMS.register("hylonomus_shed_skin", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> AMPHIBAMUS_TYMPANUM = ITEMS.register("amphibamus_tympanum", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> MEGANEURA_IRIDESCENT_WING = ITEMS.register("meganeura_iridescent_wing", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> MEGANEUROPSIS_GIANT_WING = ITEMS.register("meganeuropsis_giant_wing", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> BOJOPHLEBIA_MAYFLY_FILAMENT = ITEMS.register("bojophlebia_mayfly_filament", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> PROTOPHASMA_LEAF_WING = ITEMS.register("protophasma_leaf_wing", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> EUPHOBERIA_FORKED_SPINE = ITEMS.register("euphoberia_forked_spine", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> SCORPION_STINGER = ITEMS.register("scorpion_stinger", () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> SPORE_DUST = ITEMS.register("spore_dust",
            () -> new BoneMealItem(new Item.Properties()) {
                @Override
                public InteractionResult useOn(UseOnContext context) {
                    Level level = context.getLevel();
                    BlockPos center = context.getClickedPos();
                    boolean anyGrew = false;
                    for (BlockPos pos : BlockPos.betweenClosed(center.offset(-1, 0, -1), center.offset(1, 0, 1))) {
                        if (BoneMealItem.applyBonemeal(context.getItemInHand().copy(), level, pos, context.getPlayer())) {
                            anyGrew = true;
                            if (!level.isClientSide) {
                                level.levelEvent(1505, pos, 0);
                            }
                        }
                    }
                    if (anyGrew) {
                        if (context.getPlayer() == null || !context.getPlayer().getAbilities().instabuild) {
                            context.getItemInHand().shrink(1);
                        }
                        return InteractionResult.sidedSuccess(level.isClientSide);
                    }
                    return super.useOn(context);
                }
            });

    public static final RegistryObject<Item> LEPIDODENDRON_RESIN = ITEMS.register("lepidodendron_resin",
            () -> new Item(new Item.Properties()));

    public static final RegistryObject<Item> CARBON_AMBER = ITEMS.register("carbon_amber",
            () -> new Item(new Item.Properties().stacksTo(16).rarity(Rarity.RARE)));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}