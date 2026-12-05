package com.mate.launcher;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.TitleScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;

public final class MateMenu implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (!(screen instanceof TitleScreen)) {
                return;
            }

            Screens.getButtons(screen).clear();

            int buttonWidth = 150;
            int buttonHeight = 22;
            int gap = 8;
            int left = width / 2 - buttonWidth - gap / 2;
            int right = width / 2 + gap / 2;
            int top = height / 2 - 35;

            Screens.getButtons(screen).add(Button.builder(
                    Component.literal("Singleplayer"),
                    button -> client.setScreen(new SelectWorldScreen(screen))
            ).bounds(left, top, buttonWidth, buttonHeight).build());

            Screens.getButtons(screen).add(Button.builder(
                    Component.literal("Multiplayer"),
                    button -> client.setScreen(new JoinMultiplayerScreen(screen))
            ).bounds(right, top, buttonWidth, buttonHeight).build());

            Screens.getButtons(screen).add(Button.builder(
                    Component.literal("Cosmetics"),
                    button -> client.gui.setOverlayMessage(
                            Component.literal("COMING SOON")
                    )
            ).bounds(left, top + 30, buttonWidth, buttonHeight).build());

            Screens.getButtons(screen).add(Button.builder(
                    Component.literal("Store"),
                    button -> client.gui.setOverlayMessage(
                            Component.literal("COMING SOON")
                    )
            ).bounds(right, top + 30, buttonWidth, buttonHeight).build());

            Screens.getButtons(screen).add(Button.builder(
                    Component.literal("Mods"),
                    button -> client.gui.setOverlayMessage(
                            Component.literal("MODS MENU COMING SOON")
                    )
            ).bounds(left, top + 60, buttonWidth, buttonHeight).build());

            Screens.getButtons(screen).add(Button.builder(
                    Component.literal("Quit Game"),
                    button -> client.stop()
            ).bounds(right, top + 60, buttonWidth, buttonHeight).build());

            System.out.println("[MateLauncher] Custom menu buttons added.");
        });
    }
}
