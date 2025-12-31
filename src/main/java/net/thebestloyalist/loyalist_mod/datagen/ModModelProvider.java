package net.thebestloyalist.loyalist_mod.datagen;

import com.ibm.icu.text.Normalizer2;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.*;
import net.minecraft.client.item.ItemAsset;
import net.minecraft.client.render.item.model.ConditionItemModel;
import net.minecraft.client.render.item.model.ItemModel;
import net.minecraft.client.render.item.model.SelectItemModel;
import net.minecraft.client.render.item.property.bool.HasComponentProperty;
import net.minecraft.client.render.item.property.select.DisplayContextProperty;
import net.minecraft.client.render.model.json.ModelVariant;
import net.minecraft.client.render.model.json.WeightedVariant;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.util.Identifier;
import net.minecraft.util.collection.Pool;
import net.thebestloyalist.loyalist_mod.block.ModBlocks;
import net.thebestloyalist.loyalist_mod.item.ModArmorMaterials;
import net.thebestloyalist.loyalist_mod.item.ModItems;

import java.util.List;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {

        blockStateModelGenerator.registerSingleton(ModBlocks.DEEPSLATE_MONULITE_ORE, TexturedModel.CUBE_COLUMN);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MONULITE_ORE);

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.ACROTE_ORE);

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.MONULITE_BLOCK);

        blockStateModelGenerator.registerSingleton(ModBlocks.ACROTE_FUSION_REACTOR, TexturedModel.CUBE_COLUMN);

    }


    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.COIN_MOLD, Models.GENERATED);
        itemModelGenerator.register(ModItems.MONULITE_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.MONULITE_COIN, Models.GENERATED);
        itemModelGenerator.register(ModItems.MONULITE_COIN_STACK, Models.GENERATED);
        itemModelGenerator.register(ModItems.ACROTE_COIN, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_MONULITE, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_ACROTE, Models.GENERATED);
        itemModelGenerator.register(ModItems.MONULITE_OOZ, Models.GENERATED);
        itemModelGenerator.register(ModItems.ACROTE_OOZ, Models.GENERATED);

        itemModelGenerator.register(ModItems.MONULITE_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.MONULITE_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.MONULITE_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.MONULITE_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.MONULITE_HOE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.MONULITE_SPEAR, Models.SPEAR_IN_HAND);

        itemModelGenerator.registerArmor(ModItems.MONULITE_HELMET, ModArmorMaterials.MONULITE_ARMOR_KEY, ItemModelGenerator.HELMET_TRIM_ID_PREFIX, false);
        itemModelGenerator.registerArmor(ModItems.MONULITE_CHESTPLATE, ModArmorMaterials.MONULITE_ARMOR_KEY, ItemModelGenerator.CHESTPLATE_TRIM_ID_PREFIX, false);
        itemModelGenerator.registerArmor(ModItems.MONULITE_LEGGINGS, ModArmorMaterials.MONULITE_ARMOR_KEY, ItemModelGenerator.LEGGINGS_TRIM_ID_PREFIX, false);
        itemModelGenerator.registerArmor(ModItems.MONULITE_BOOTS, ModArmorMaterials.MONULITE_ARMOR_KEY, ItemModelGenerator.BOOTS_TRIM_ID_PREFIX, false);
    }

}
