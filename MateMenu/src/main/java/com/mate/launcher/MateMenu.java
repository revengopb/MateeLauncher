package com.mate.launcher;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screens.TitleScreen;

public final class MateMenu implements ClientModInitializer {

    private static boolean openingMenu = false;

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof TitleScreen && !openingMenu) {
                openingMenu = true;
                client.execute(() -> {
                    client.setScreen(new MateMenuScreen());
                    openingMenu = false;
                });
            }
        });
    }
}
