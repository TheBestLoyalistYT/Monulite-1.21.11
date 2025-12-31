package net.thebestloyalist.loyalist_mod.item;

import com.google.common.base.Suppliers;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.MaceItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.tag.TagKey;
import net.thebestloyalist.loyalist_mod.utils.ModTags;

import javax.tools.Tool;
import java.util.function.Supplier;

public class ModToolMaterials {
    public static ToolMaterial MONULITE_SWORD = new ToolMaterial(ModTags.Blocks.INCORRECT_MONULITE_TOOL,
            2721, 1.2F, 3.5F, 20, ModTags.Items.MONULITE_REPAIR_ITEMS);

    public static ToolMaterial MONULITE_PICKAXE = new ToolMaterial(ModTags.Blocks.INCORRECT_MONULITE_TOOL,
            2731, 40.0F, 3.0F, 20, ModTags.Items.MONULITE_REPAIR_ITEMS);

    public static ToolMaterial MONULITE_SHOVEL = new ToolMaterial(ModTags.Blocks.INCORRECT_MONULITE_TOOL,
            2721, 40.0F, 3.5F, 20, ModTags.Items.MONULITE_REPAIR_ITEMS);

    public static ToolMaterial MONULITE_AXE = new ToolMaterial(ModTags.Blocks.INCORRECT_MONULITE_TOOL,
            2731, 40.0F, 3.5F, 20, ModTags.Items.MONULITE_REPAIR_ITEMS);

    public static ToolMaterial MONULITE_HOE = new ToolMaterial(ModTags.Blocks.INCORRECT_MONULITE_TOOL,
            2721, 1.2F, 0.1F, 20, ModTags.Items.MONULITE_REPAIR_ITEMS);

    public static ToolMaterial MONULITE_SPEAR = new ToolMaterial(ModTags.Blocks.INCORRECT_MONULITE_TOOL,
            2721, 1.4F,5.5F, 20, ModTags.Items.MONULITE_REPAIR_ITEMS);}