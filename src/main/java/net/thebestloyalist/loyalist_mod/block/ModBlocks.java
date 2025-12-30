package net.thebestloyalist.loyalist_mod.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.*;
import net.minecraft.block.enums.NoteBlockInstrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;

import java.util.function.Function;
import net.thebestloyalist.loyalist_mod.LoyalistMod;
import net.thebestloyalist.loyalist_mod.block.custom.AcroteFusionReactor;

public class ModBlocks {

    public static final Block DEEPSLATE_MONULITE_ORE = registerBlock("deepslate_monulite_ore_block",
            properties -> new ExperienceDroppingBlock(UniformIntProvider.create(2, 5),
                    properties.strength(3.2f).requiresTool().sounds(BlockSoundGroup.DEEPSLATE)));
    public static final Block MONULITE_ORE = registerBlock("monulite_ore_block",
            properties -> new ExperienceDroppingBlock(UniformIntProvider.create(2, 4),
                    properties.strength(2.2f).requiresTool().sounds(BlockSoundGroup.STONE)));

    public static final Block ACROTE_ORE = registerBlock("acrote_ore_block",
            properties -> new ExperienceDroppingBlock(UniformIntProvider.create(3,7),
                    properties.strength(2.0f).requiresTool().sounds(BlockSoundGroup.STONE)));

    public static final Block MONULITE_BLOCK = registerBlock("monulite_block",
            properties -> new Block(properties.strength(3f)
                    .requiresTool().sounds(BlockSoundGroup.NETHERITE)));

    public static final Block ACROTE_FUSION_REACTOR = registerBlock("acrote_fusion_reactor", AcroteFusionReactor::new);
    private static Block registerBlock(String name, Function<AbstractBlock.Settings, Block> function) {
        Block toRegister = function.apply(AbstractBlock.Settings.create().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(LoyalistMod.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(Registries.BLOCK, Identifier.of(LoyalistMod.MOD_ID, name), toRegister);
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<AbstractBlock.Settings, Block> function) {
        return Registry.register(Registries.BLOCK, Identifier.of(LoyalistMod.MOD_ID, name),
                function.apply(AbstractBlock.Settings.create().registryKey(RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(LoyalistMod.MOD_ID, name)))));
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(LoyalistMod.MOD_ID, name),
                new BlockItem(block, new Item.Settings().useBlockPrefixedTranslationKey()
                        .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(LoyalistMod.MOD_ID, name)))));
    }

    public static void registerModBlocks() {
        LoyalistMod.LOGGER.info("Registering Mod Blocks for " + LoyalistMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(ModBlocks.MONULITE_ORE);
            entries.add(ModBlocks.DEEPSLATE_MONULITE_ORE);
            entries.add(ModBlocks.MONULITE_BLOCK);
        });
    }
}
