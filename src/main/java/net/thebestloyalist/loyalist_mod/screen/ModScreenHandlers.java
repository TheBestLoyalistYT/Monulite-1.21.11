package net.thebestloyalist.loyalist_mod.screen;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.screen.ScreenHandlerType;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.thebestloyalist.loyalist_mod.LoyalistMod;
import net.thebestloyalist.loyalist_mod.screen.custom.AcroteFusionReactorScreenHandler;

public class ModScreenHandlers {
    public static final ScreenHandlerType<AcroteFusionReactorScreenHandler> ACROTE_FUSION_REACTOR_SCREEN_HANDLER_SCREEN_HANDLER_TYPE =
            Registry.register(Registries.SCREEN_HANDLER, Identifier.of(LoyalistMod.MOD_ID, "acrote_fusion_reactor_entity_block_entity_type"),
                    new ExtendedScreenHandlerType<>(AcroteFusionReactorScreenHandler::new, BlockPos.PACKET_CODEC));


    public static void registerScreenHandlers() {
        LoyalistMod.LOGGER.info("Registering Screen Handlers for " + LoyalistMod.MOD_ID);
    }
}