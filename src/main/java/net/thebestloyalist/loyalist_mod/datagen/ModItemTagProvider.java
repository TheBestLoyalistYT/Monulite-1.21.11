package net.thebestloyalist.loyalist_mod.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import net.thebestloyalist.loyalist_mod.item.ModItems;
import net.thebestloyalist.loyalist_mod.utils.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup wrapperLookup) {
        valueLookupBuilder(ModTags.Items.MONULITE_REPAIR_ITEMS)
                .add(ModItems.MONULITE_INGOT);

        valueLookupBuilder(ItemTags.SWORDS)
                .add(ModItems.MONULITE_SWORD);

        valueLookupBuilder(ItemTags.PICKAXES)
                .add(ModItems.MONULITE_PICKAXE);

        valueLookupBuilder(ItemTags.SHOVELS)
                .add(ModItems.MONULITE_SHOVEL);

        valueLookupBuilder(ItemTags.AXES)
                .add(ModItems.MONULITE_AXE);

        valueLookupBuilder(ItemTags.HOES)
                .add(ModItems.MONULITE_HOE);

        valueLookupBuilder(ItemTags.SPEARS)
                .add(ModItems.MONULITE_SPEAR);
    }
}
