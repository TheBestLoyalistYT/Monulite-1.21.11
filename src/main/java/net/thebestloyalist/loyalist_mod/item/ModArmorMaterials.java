package net.thebestloyalist.loyalist_mod.item;

import net.minecraft.item.Item;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAsset;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.thebestloyalist.loyalist_mod.LoyalistMod;

import java.util.Map;

public class ModArmorMaterials {

    public static final int BASE_DURABILITY = 53;

    public static final TagKey<Item> REPAIRS_MONULITE_ARMOR = TagKey.of(Registries.ITEM.getKey(), Identifier.of(LoyalistMod.MOD_ID, "repairs_monulite_armor"));

    public static final RegistryKey<EquipmentAsset> MONULITE_ARMOR_KEY = RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(LoyalistMod.MOD_ID, "monulite_armor"));

    public static final ArmorMaterial INSTANCE = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    EquipmentType.HELMET, 4,
                    EquipmentType.CHESTPLATE, 9,
                    EquipmentType.LEGGINGS, 7,
                    EquipmentType.BOOTS, 4 //thanks bonnie for textures for all of the monulite armor
            ),
            1,
            SoundEvents.ITEM_ARMOR_EQUIP_GENERIC,
            9.0F,
            0.0F,
            REPAIRS_MONULITE_ARMOR,
            MONULITE_ARMOR_KEY
    );
}