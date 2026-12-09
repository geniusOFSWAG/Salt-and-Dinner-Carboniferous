package net.ilya.saltanddinnermod.datagen;

import net.ilya.saltanddinnermod.Saltanddinnermod;
import net.ilya.saltanddinnermod.block.Modblocks;
import net.ilya.saltanddinnermod.item.Moditems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;
import java.util.function.Consumer;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {
    private static final List<ItemLike> SALT_SMELTABLES = List.of(Moditems.RAW_SALT.get(),
            Modblocks.SALT_ORE.get(), Modblocks.DEEPSLATE_SALT_ORE.get());


    public ModRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        oreSmelting(pWriter,SALT_SMELTABLES, RecipeCategory.MISC, Moditems.SALT.get(), 0.25f, 100, "salt");
        oreBlasting(pWriter,SALT_SMELTABLES, RecipeCategory.MISC, Moditems.SALT.get(), 0.25f, 100, "salt");

        SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(Moditems.RAW_ARTHROPLEURA_MEAT.get()),
                        RecipeCategory.FOOD,
                        Moditems.COOKED_ARTHROPLEURA_MEAT.get(),
                        0.35f, 200)
                .unlockedBy(getHasName(Moditems.RAW_ARTHROPLEURA_MEAT.get()), has(Moditems.RAW_ARTHROPLEURA_MEAT.get()))
                .save(pWriter);

        addCarbonWoodRecipes(pWriter, "lepidodendron",
                Modblocks.LEPIDODENDRON_LOG.get(), Modblocks.LEPIDODENDRON_PLANKS.get());
        addCarbonWoodRecipes(pWriter, "sigillaria",
                Modblocks.SIGILLARIA_LOG.get(), Modblocks.SIGILLARIA_PLANKS.get());

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, Moditems.ARTHROPLEURA_MEAL.get())
                .requires(Moditems.ARTHROPLEURA_SHELL_PIECE.get())
                .requires(Moditems.COOKED_ARTHROPLEURA_MEAT.get())
                .requires(Moditems.SALT.get())
                .unlockedBy(getHasName(Moditems.COOKED_ARTHROPLEURA_MEAT.get()), has(Moditems.COOKED_ARTHROPLEURA_MEAT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Modblocks.SALT_BLOCK.get())
                .pattern("SSS")
                .pattern("SSS")
                .pattern("SSS")
                .define('S', Moditems.SALT.get())
                .unlockedBy(getHasName(Moditems.SALT.get()), has(Moditems.SALT.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Moditems.SALT.get(), 9)
                .requires(Modblocks.SALT_BLOCK.get())
                .unlockedBy(getHasName(Modblocks.SALT_BLOCK.get()), has(Modblocks.SALT_BLOCK.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Modblocks.SALT_CRYSTAL_BLOCK.get())
                .pattern("YYY")
                .pattern("YYY")
                .pattern("YYY")
                .define('Y', Moditems.SALT_CRYSTAL.get())
                .unlockedBy(getHasName(Moditems.SALT_CRYSTAL.get()), has(Moditems.SALT_CRYSTAL.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Moditems.SALT_CRYSTAL.get())
                .pattern("XZX")
                .pattern("ZXZ")
                .pattern("XZX")
                .define('X', Moditems.SALT.get())
                .define('Z', Moditems.CRUSHED_SALT.get())
                .unlockedBy(getHasName(Moditems.SALT.get()), has(Moditems.SALT.get()))
                .unlockedBy(getHasName(Moditems.CRUSHED_SALT.get()), has(Moditems.CRUSHED_SALT.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, Moditems.CARBON_AMBER.get())
                .pattern(" R ")
                .pattern("RSR")
                .pattern(" R ")
                .define('R', Moditems.LEPIDODENDRON_RESIN.get())
                .define('S', Moditems.SPORE_DUST.get())
                .unlockedBy(getHasName(Moditems.LEPIDODENDRON_RESIN.get()), has(Moditems.LEPIDODENDRON_RESIN.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Moditems.ARTHROPLEURA_HELMET.get())
                .pattern("SSS")
                .pattern("S S")
                .define('S', Moditems.ARTHROPLEURA_SHELL_PIECE.get())
                .unlockedBy(getHasName(Moditems.ARTHROPLEURA_SHELL_PIECE.get()), has(Moditems.ARTHROPLEURA_SHELL_PIECE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Moditems.ARTHROPLEURA_CHESTPLATE.get())
                .pattern("S S")
                .pattern("SSS")
                .pattern("SSS")
                .define('S', Moditems.ARTHROPLEURA_SHELL_PIECE.get())
                .unlockedBy(getHasName(Moditems.ARTHROPLEURA_SHELL_PIECE.get()), has(Moditems.ARTHROPLEURA_SHELL_PIECE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Moditems.ARTHROPLEURA_LEGGINGS.get())
                .pattern("SSS")
                .pattern("S S")
                .pattern("S S")
                .define('S', Moditems.ARTHROPLEURA_SHELL_PIECE.get())
                .unlockedBy(getHasName(Moditems.ARTHROPLEURA_SHELL_PIECE.get()), has(Moditems.ARTHROPLEURA_SHELL_PIECE.get()))
                .save(pWriter);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, Moditems.ARTHROPLEURA_BOOTS.get())
                .pattern("S S")
                .pattern("S S")
                .define('S', Moditems.ARTHROPLEURA_SHELL_PIECE.get())
                .unlockedBy(getHasName(Moditems.ARTHROPLEURA_SHELL_PIECE.get()), has(Moditems.ARTHROPLEURA_SHELL_PIECE.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, Moditems.SHARK_FIN_SOUP.get())
                .requires(Items.BOWL)
                .requires(Moditems.RAW_SHARK_MEAT.get())
                .requires(Moditems.CRUSHED_SALT.get())
                .requires(Modblocks.CARBON_FERN.get())
                .unlockedBy(getHasName(Moditems.RAW_SHARK_MEAT.get()), has(Moditems.RAW_SHARK_MEAT.get()))
                .save(pWriter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, Items.BONE_MEAL, 3)
                .requires(Moditems.PHOLIDERPETON_RIB.get())
                .unlockedBy(getHasName(Moditems.PHOLIDERPETON_RIB.get()), has(Moditems.PHOLIDERPETON_RIB.get()))
                .save(pWriter, new ResourceLocation(Saltanddinnermod.MOD_ID, "bone_meal_from_pholiderpeton_rib"));

        addFoodCookingRecipes(pWriter, Moditems.RAW_SHARK_MEAT.get(), Moditems.COOKED_SHARK_MEAT.get(), 0.35F);
        addFoodCookingRecipes(pWriter, Moditems.RAW_CARBON_FISH.get(), Moditems.COOKED_CARBON_FISH.get(), 0.35F);
        addFoodCookingRecipes(pWriter, Moditems.RAW_TRISTICHIUS.get(), Moditems.COOKED_TRISTICHIUS.get(), 0.35F);
        addFoodCookingRecipes(pWriter, Moditems.RAW_AMPHIBIAN_LEG.get(), Moditems.COOKED_AMPHIBIAN_LEG.get(), 0.35F);
        addFoodCookingRecipes(pWriter, Moditems.RAW_NEWT_TAIL.get(), Moditems.COOKED_NEWT_TAIL.get(), 0.25F);
    }
    protected static void oreSmelting(Consumer<FinishedRecipe> p_250654_, List<ItemLike> p_250172_, RecipeCategory p_250588_, ItemLike p_251868_, float p_250789_, int p_252144_, String p_251687_) {
        oreCooking(p_250654_, RecipeSerializer.SMELTING_RECIPE, p_250172_, p_250588_, p_251868_, p_250789_, p_252144_, p_251687_, "_from_smelting");
    }

    private static void addFoodCookingRecipes(Consumer<FinishedRecipe> writer, ItemLike raw, ItemLike cooked, float xp) {
        String name = ForgeRegistries.ITEMS.getKey(cooked.asItem()).getPath();
        SimpleCookingRecipeBuilder.smelting(Ingredient.of(raw), RecipeCategory.FOOD, cooked, xp, 200)
                .unlockedBy(getHasName(raw), has(raw))
                .save(writer, new ResourceLocation(Saltanddinnermod.MOD_ID, name + "_from_smelting"));
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(raw), RecipeCategory.FOOD, cooked, xp, 100)
                .unlockedBy(getHasName(raw), has(raw))
                .save(writer, new ResourceLocation(Saltanddinnermod.MOD_ID, name + "_from_smoking"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(raw), RecipeCategory.FOOD, cooked, xp, 600)
                .unlockedBy(getHasName(raw), has(raw))
                .save(writer, new ResourceLocation(Saltanddinnermod.MOD_ID, name + "_from_campfire"));
    }

    protected static void oreBlasting(Consumer<FinishedRecipe> p_248775_, List<ItemLike> p_251504_, RecipeCategory p_248846_, ItemLike p_249735_, float p_248783_, int p_250303_, String p_251984_) {
        oreCooking(p_248775_, RecipeSerializer.BLASTING_RECIPE, p_251504_, p_248846_, p_249735_, p_248783_, p_250303_, p_251984_, "_from_blasting");
    }

    private static void addCarbonWoodRecipes(Consumer<FinishedRecipe> pWriter, String woodName,
                                             ItemLike log, ItemLike planks) {
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, planks, 4)
                .requires(log)
                .group("planks")
                .unlockedBy(getHasName(log), has(log))
                .save(pWriter, new ResourceLocation(Saltanddinnermod.MOD_ID, woodName + "_planks_from_log"));

        ShapedRecipeBuilder.shaped(RecipeCategory.TRANSPORTATION, Items.SPRUCE_BOAT)
                .pattern("# #")
                .pattern("###")
                .define('#', planks)
                .group("boat")
                .unlockedBy(getHasName(planks), has(planks))
                .save(pWriter, new ResourceLocation(Saltanddinnermod.MOD_ID, "boat_from_" + woodName));

        ShapelessRecipeBuilder.shapeless(RecipeCategory.REDSTONE, Items.SPRUCE_BUTTON)
                .requires(planks)
                .group("wooden_button")
                .unlockedBy(getHasName(planks), has(planks))
                .save(pWriter, new ResourceLocation(Saltanddinnermod.MOD_ID, "button_from_" + woodName));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Items.SPRUCE_PRESSURE_PLATE)
                .pattern("##")
                .define('#', planks)
                .group("wooden_pressure_plate")
                .unlockedBy(getHasName(planks), has(planks))
                .save(pWriter, new ResourceLocation(Saltanddinnermod.MOD_ID, "pressure_plate_from_" + woodName));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Items.SPRUCE_DOOR, 3)
                .pattern("##")
                .pattern("##")
                .pattern("##")
                .define('#', planks)
                .group("wooden_door")
                .unlockedBy(getHasName(planks), has(planks))
                .save(pWriter, new ResourceLocation(Saltanddinnermod.MOD_ID, "door_from_" + woodName));

        ShapedRecipeBuilder.shaped(RecipeCategory.REDSTONE, Items.SPRUCE_TRAPDOOR, 2)
                .pattern("###")
                .pattern("###")
                .define('#', planks)
                .group("wooden_trapdoor")
                .unlockedBy(getHasName(planks), has(planks))
                .save(pWriter, new ResourceLocation(Saltanddinnermod.MOD_ID, "trapdoor_from_" + woodName));
    }

    protected static void oreCooking(Consumer<FinishedRecipe> p_250791_, RecipeSerializer<? extends AbstractCookingRecipe> p_251817_, List<ItemLike> p_249619_, RecipeCategory p_251154_, ItemLike p_250066_, float p_251871_, int p_251316_, String p_251450_, String p_249236_) {
        for(ItemLike itemlike : p_249619_) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(new ItemLike[]{itemlike}), p_251154_, p_250066_,
                    p_251871_, p_251316_, p_251817_)
                    .group(p_251450_).unlockedBy(getHasName(itemlike), has(itemlike))
                    .save(p_250791_,  Saltanddinnermod.MOD_ID + ":" + getItemName(p_250066_) + p_249236_ + "_" + getItemName(itemlike));
        }

    }
}
