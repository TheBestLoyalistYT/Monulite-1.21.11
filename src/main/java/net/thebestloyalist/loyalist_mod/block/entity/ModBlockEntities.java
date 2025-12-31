package net.thebestloyalist.loyalist_mod.block.entity;


import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.util.math.BlockPos;
import net.thebestloyalist.loyalist_mod.LoyalistMod;
import net.thebestloyalist.loyalist_mod.block.ModBlocks;
import net.thebestloyalist.loyalist_mod.block.custom.AcroteFusionReactor;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.thebestloyalist.loyalist_mod.block.entity.custom.AcroteFusionReactorEntity;

public class ModBlockEntities {

    public static final BlockEntityType<AcroteFusionReactorEntity> ACROTE_FUSION_REACTOR_ENTITY_BLOCK_ENTITY_TYPE =
            Registry.register(Registries.BLOCK_ENTITY_TYPE, Identifier.of(LoyalistMod.MOD_ID, "acrote_fusion_reactor_entity_block_entity_type"),
                    FabricBlockEntityTypeBuilder.create(AcroteFusionReactorEntity::new, ModBlocks.ACROTE_FUSION_REACTOR).build(null));


    public static void registerBlockEntities() {
        LoyalistMod.LOGGER.info("Registering Block Entities for " + LoyalistMod.MOD_ID);
    }
}
