package com.mate.launcher;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.Util;

public class MateMenuScreen extends Screen {

    public MateMenuScreen() {
        super(Component.literal("MateLauncher"));
    }

    @Override
    protected void init() {
        int center = this.width / 2;
        int buttonWidth = 145;
        int buttonHeight = 24;
        int gap = 8;
        int left = center - buttonWidth - gap / 2;
        int right = center + gap / 2;
        int top = this.height / 2 - 25;

        addRenderableWidget(Button.builder(
                Component.literal("Singleplayer"),
                button -> minecraft.setScreen(new SelectWorldScreen(this))
        ).bounds(left, top, buttonWidth, buttonHeight).build());

        addRenderableWidget(Button.builder(
                Component.literal("Multiplayer"),
                button -> minecraft.setScreen(new JoinMultiplayerScreen(this))
        ).bounds(right, top, buttonWidth, buttonHeight).build());

        addRenderableWidget(Button.builder(
                Component.literal("Cosmetics"),
                button -> minecraft.gui.setOverlayMessage(
                        Component.literal("COMING SOON"), false
                )
        ).bounds(left, top + 32, buttonWidth, buttonHeight).build());

        addRenderableWidget(Button.builder(
                Component.literal("Store"),
                button -> minecraft.gui.setOverlayMessage(
                        Component.literal("COMING SOON"), false
                )
        ).bounds(right, top + 32, buttonWidth, buttonHeight).build());

        addRenderableWidget(Button.builder(
                Component.literal("Mods"),
                button -> minecraft.gui.setOverlayMessage(
                        Component.literal("MODS MENU COMING SOON"), false
                )
        ).bounds(left, top + 64, buttonWidth, buttonHeight).build());

        addRenderableWidget(Button.builder(
                Component.literal("Quit Game"),
                button -> minecraft.stop()
        ).bounds(right, top + 64, buttonWidth, buttonHeight).build());

        addRenderableWidget(Button.builder(
                Component.literal("Discord"),
                button -> Util.getPlatform().openUri(
                        "https://discord.gg/wcNEvtkjWV"
                )
        ).bounds(center - 75, top + 100, 150, buttonHeight).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);

        graphics.fill(0, 0, width, 58, 0xCC101820);
        graphics.drawString(font, "MateLauncher", 20, 18, 0xFFFFA500);
        graphics.drawString(font, "Made for your Minecraft experience", 20, 34, 0xFFFFFFFF);

        graphics.fill(0, height - 28, width, height, 0xCC101820);
        graphics.drawString(
                font,
                "MateLauncher  |  Custom Minecraft Menu",
                12,
                height - 18,
                0xFFBBBBBB
        );
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
