package com.coi.exchange.emc;

import net.minecraft.recipe.CraftingRecipe;
import net.minecraft.recipe.Recipe;
import net.minecraft.recipe.RecipeManager;
import net.minecraft.item.ItemStack;
import net.minecraft.recipe.Ingredient;
import net.minecraft.server.world.ServerWorld;

public class EMCRecipeHandler {
    public static void registerCraftingEMC(ServerWorld world) {
        RecipeManager recipeManager = world.getRecipeManager();


        for (Recipe<?> recipe : recipeManager.values()) {
            if (recipe instanceof CraftingRecipe craftingRecipe) {


                int emcTotal = 0;
                for (Ingredient ingredient : craftingRecipe.getIngredients()) {

                    for (ItemStack stack : ingredient.getMatchingStacks()) {
                        emcTotal += EMCRegistry.getEMC(stack.getItem());
                    }
                }


                ItemStack output = craftingRecipe.getOutput(world.getRegistryManager());
                EMCRegistry.registerEMC(output.getItem(), emcTotal);
            }
        }
    }
}
