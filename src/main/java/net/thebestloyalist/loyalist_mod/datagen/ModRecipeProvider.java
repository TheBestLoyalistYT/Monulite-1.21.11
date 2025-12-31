package net.thebestloyalist.loyalist_mod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.recipe.RecipeExporter;
import net.minecraft.data.recipe.RecipeGenerator;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.MinecartItem;
import net.minecraft.recipe.ShapedRecipe;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.thebestloyalist.loyalist_mod.block.ModBlocks;
import net.thebestloyalist.loyalist_mod.item.ModItems;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeGenerator getRecipeGenerator(RegistryWrapper.WrapperLookup wrapperLookup, RecipeExporter recipeExporter) {
        return new RecipeGenerator(wrapperLookup, recipeExporter) {
            @Override
            public void generate() {
                List<ItemConvertible> MONULITE_SMELTABLES = List.of(ModItems.RAW_MONULITE, ModBlocks.MONULITE_ORE,
                        ModBlocks.DEEPSLATE_MONULITE_ORE);
                List<ItemConvertible> ACROTE_SMELTABLES = List.of(ModItems.RAW_ACROTE);

                offerBlasting(MONULITE_SMELTABLES, RecipeCategory.MISC, ModItems.MONULITE_INGOT, 0.8f, 300, "monulite_ingot");
                offerSmelting(ACROTE_SMELTABLES, RecipeCategory.MISC, ModItems.ACROTE_OOZ, 0.3f, 200, "acrote_ooz");
                offerBlasting(ACROTE_SMELTABLES, RecipeCategory.MISC, ModItems.ACROTE_OOZ, 0.5f, 150, "acrote_ooz");

            }
        };
    }


    @Override
    public String getName() {
        return "Monulite Recipes";
    }
}