package net.thebestloyalist.loyalist_mod.recipe;

import net.thebestloyalist.loyalist_mod.LoyalistMod;
import net.minecraft.recipe.RecipeSerializer;
import net.minecraft.recipe.RecipeType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModRecipes {
    public static final RecipeSerializer<AcroteFusionReactorRecipe> GROWTH_CHAMBER_SERIALIZER = Registry.register(
            Registries.RECIPE_SERIALIZER, Identifier.of(LoyalistMod.MOD_ID, "growth_chamber"),
            new AcroteFusionReactorRecipe.Serializer());
    public static final RecipeType<AcroteFusionReactorRecipe> GROWTH_CHAMBER_TYPE = Registry.register(
            Registries.RECIPE_TYPE, Identifier.of(LoyalistMod.MOD_ID, "growth_chamber"), new RecipeType<AcroteFusionReactorRecipe>() {
                @Override
                public String toString() {
                    return "growth_chamber";
                }
            });

    public static void registerRecipes() {
        LoyalistMod.LOGGER.info("Registering Custom Recipes for " + LoyalistMod.MOD_ID);
    }
}