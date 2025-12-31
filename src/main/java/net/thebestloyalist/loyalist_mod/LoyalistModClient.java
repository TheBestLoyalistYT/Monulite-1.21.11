package net.thebestloyalist.loyalist_mod;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;
import net.thebestloyalist.loyalist_mod.block.ModBlocks;
import net.thebestloyalist.loyalist_mod.screen.ModScreenHandlers;
import net.thebestloyalist.loyalist_mod.screen.custom.AcroteFusionReactorScreen;

public class LoyalistModClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {

        HandledScreens.register(ModScreenHandlers.ACROTE_FUSION_REACTOR_SCREEN_HANDLER_SCREEN_HANDLER_TYPE, AcroteFusionReactorScreen::new);

    }
}
