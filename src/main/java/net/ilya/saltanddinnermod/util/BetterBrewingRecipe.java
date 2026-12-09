package net.ilya.saltanddinnermod.util;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.alchemy.Potion;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraftforge.common.brewing.IBrewingRecipe;

public class BetterBrewingRecipe implements IBrewingRecipe {
    private final Potion input;
    private final Item ingredient;
    private final Potion output;

    public BetterBrewingRecipe(Potion input, Item ingredient, Potion output) {
        this.input = input;
        this.ingredient = ingredient;
        this.output = output;
    }

    @Override
    public boolean isInput(ItemStack inputStack) {
        return PotionUtils.getPotion(inputStack) == this.input;
    }

    @Override
    public boolean isIngredient(ItemStack ingredientStack) {
        return ingredientStack.getItem() == this.ingredient;
    }

    @Override
    public ItemStack getOutput(ItemStack inputStack, ItemStack ingredientStack) {
        if (!this.isInput(inputStack) || !this.isIngredient(ingredientStack)) {
            return ItemStack.EMPTY;
        }
        ItemStack result = new ItemStack(inputStack.getItem());
        result.setTag(new CompoundTag());
        PotionUtils.setPotion(result, this.output);
        return result;
    }
}