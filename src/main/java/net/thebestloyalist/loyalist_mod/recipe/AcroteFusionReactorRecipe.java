package net.thebestloyalist.loyalist_mod.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.recipe.*;
import net.minecraft.recipe.book.RecipeBookCategories;
import net.minecraft.recipe.book.RecipeBookCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.world.World;

public record AcroteFusionReactorRecipe(Ingredient inputItem, ItemStack output) implements Recipe<AcroteFusionReactorRecipeInput> {
    public DefaultedList<Ingredient> getIngredients() {
        DefaultedList<Ingredient> list = DefaultedList.of();
        list.add(this.inputItem);
        return list;
    }

    // read Recipe JSON files --> new GrowthChamberRecipe

    @Override
    public boolean matches(AcroteFusionReactorRecipeInput input, World world) {
        if(world.isClient()) {
            return false;
        }

        return inputItem.test(input.getStackInSlot(0));
    }

    @Override
    public ItemStack craft(AcroteFusionReactorRecipeInput input, RegistryWrapper.WrapperLookup lookup) {
        return output.copy();
    }

    @Override
    public RecipeSerializer<? extends Recipe<AcroteFusionReactorRecipeInput>> getSerializer() {
        return ModRecipes.ACROTE_FUSION_REACTOR_RECIPE_RECIPE_SERIALIZER;
    }

    @Override
    public RecipeType<? extends Recipe<AcroteFusionReactorRecipeInput>> getType() {
        return ModRecipes.ACROTE_FUSION_REACTOR_RECIPE_RECIPE_TYPE;
    }

    @Override
    public IngredientPlacement getIngredientPlacement() {
        return IngredientPlacement.forSingleSlot(inputItem);
    }

    @Override
    public RecipeBookCategory getRecipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }

    public static class Serializer implements RecipeSerializer<AcroteFusionReactorRecipe> {
        public static final MapCodec<AcroteFusionReactorRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Ingredient.CODEC.fieldOf("ingredient").forGetter(AcroteFusionReactorRecipe::inputItem),
                ItemStack.CODEC.fieldOf("result").forGetter(AcroteFusionReactorRecipe::output)
        ).apply(inst, AcroteFusionReactorRecipe::new));

        public static final PacketCodec<RegistryByteBuf, AcroteFusionReactorRecipe> STREAM_CODEC =
                PacketCodec.tuple(
                        Ingredient.PACKET_CODEC, AcroteFusionReactorRecipe::inputItem,
                        ItemStack.PACKET_CODEC, AcroteFusionReactorRecipe::output,
                        AcroteFusionReactorRecipe::new);

        @Override
        public MapCodec<AcroteFusionReactorRecipe> codec() {
            return CODEC;
        }

        @Override
        public PacketCodec<RegistryByteBuf, AcroteFusionReactorRecipe> packetCodec() {
            return STREAM_CODEC;
        }
    }
}