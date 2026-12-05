package com.mate.launcher;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screens.TitleScreen;

public final class MateMenu implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        System.out.println("[MateLauncher] Fabric menu initialized.");

        ScreenEvents.AFTER_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            if (screen instanceof TitleScreen) {
                System.out.println("[MateLauncher] Minecraft title screen detected.");
            }
        });
    }
}
