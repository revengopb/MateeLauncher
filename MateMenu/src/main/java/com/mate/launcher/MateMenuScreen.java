package com.mate.launcher;

import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.narration.NarratedElementType;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.network.chat.Component;

public class MateMenuScreen extends Screen {

    private static final int ORANGE = 0xFFFF8C2A;
    private static final int DARK = 0xDD101820;
    private static final int WHITE = 0xFFFFFFFF;

    public MateMenuScreen() {
        super(Component.literal("MateLauncher"));
    }

    private void addMateButton(
            String label,
            int x,
            int y,
            int width,
            int height,
            Runnable action
    ) {
        addRenderableWidget(new AbstractWidget(
                x, y, width, height, Component.literal(label)
        ) {
            @Override
            protected void renderWidget(
                    GuiGraphics graphics,
                    int mouseX,
                    int mouseY,
                    float partialTick
            ) {
                boolean hovered = isHoveredOrFocused();

                int background = hovered
                        ? 0xFFFFA94D
                        : 0xFFDB741F;

                graphics.fill(
                        getX(), getY(),
                        getX() + width, getY() + height,
                        background
                );

                graphics.fill(
                        getX(), getY(),
                        getX() + 3, getY() + height,
                        0xFFFFC078
                );

                graphics.drawCenteredString(
                        MateMenuScreen.this.font,
                        getMessage(),
                        getX() + width / 2,
                        getY() + (height - 8) / 2,
                        WHITE
                );
            }

            @Override
            protected void updateWidgetNarration(
                    NarrationElementOutput output
            ) {
                output.add(NarratedElementType.TITLE, getMessage());
            }

            @Override
            public void onClick(double mouseX, double mouseY) {
                action.run();
            }
        });
    }

    @Override
    protected void init() {
        int center = width / 2;

        int buttonWidth = Math.min(190, (width - 50) / 2);
        int buttonHeight = 30;
        int gap = 12;

        int left = center - buttonWidth - gap / 2;
        int right = center + gap / 2;

        int top = height / 2 - 12;

        addMateButton(
                "SINGLEPLAYER",
                left, top,
                buttonWidth, buttonHeight,
                () -> minecraft.setScreen(new SelectWorldScreen(this))
        );

        addMateButton(
                "MULTIPLAYER",
                right, top,
                buttonWidth, buttonHeight,
                () -> minecraft.setScreen(new JoinMultiplayerScreen(this))
        );

        addMateButton(
                "COSMETICS",
                left, top + 40,
                buttonWidth, buttonHeight,
                () -> minecraft.gui.setOverlayMessage(
                        Component.literal("COMING SOON"), false
                )
        );

        addMateButton(
                "STORE",
                right, top + 40,
                buttonWidth, buttonHeight,
                () -> minecraft.gui.setOverlayMessage(
                        Component.literal("COMING SOON"), false
                )
        );

        addMateButton(
                "MODS",
                left, top + 80,
                buttonWidth, buttonHeight,
                () -> minecraft.gui.setOverlayMessage(
                        Component.literal("MODS MENU COMING SOON"), false
                )
        );

        addMateButton(
                "QUIT GAME",
                right, top + 80,
                buttonWidth, buttonHeight,
                () -> minecraft.stop()
        );

        addMateButton(
                "JOIN OUR DISCORD",
                center - 95,
                top + 125,
                190,
                buttonHeight,
                () -> Util.getPlatform().openUri(
                        "https://discord.gg/wcNEvtkjWV"
                )
        );
    }

    @Override
    public void render(
            GuiGraphics graphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        renderBackground(graphics, mouseX, mouseY, partialTick);

        graphics.fill(
                0, 0, width, height,
                0x88000000
        );

        // Top header
        graphics.fill(0, 0, width, 58, DARK);
        graphics.fill(0, 56, width, 59, ORANGE);

        graphics.drawString(
                font,
                "MateLauncher",
                20, 15,
                ORANGE
        );

        graphics.drawString(
                font,
                "MINECRAFT EXPERIENCE",
                20, 31,
                WHITE
        );

        graphics.drawString(
                font,
                "MATE CLIENT",
                width - 105, 23,
                0xFFCCCCCC
        );
        JVersionList.Version versionInfo = Tools.getVersionInfo(versionId);

String fabricMainClass = versionInfo.mainClass == null
        ? ""
        : versionInfo.mainClass.toLowerCase();

if (versionId.toLowerCase().contains("fabric")
        || fabricMainClass.contains("fabric")) {

    File modsDir = new File(gamedir, "mods");

    if (!modsDir.isDirectory() && !modsDir.mkdirs()) {
        throw new IOException("Unable to create mods directory");
    }

    File mateMenuJar = new File(modsDir, "MateMenu-1.0.0.jar");

    Tools.copyAssetFile(
            activity,
            "components/matemenu/MateMenu-1.0.0.jar",
            mateMenuJar.getAbsolutePath(),
            true
    );

    Log.i("MateLauncher", "MateMenu installed for Fabric");
}

        // Main title
        graphics.drawCenteredString(
                font,
                "MateLauncher",
                width / 2,
                height / 2 - 100,
                ORANGE
        );

        graphics.drawCenteredString(
                font,
                "YOUR GAME. YOUR EXPERIENCE.",
                width / 2,
                height / 2 - 85,
                WHITE
        );

        // Footer
        graphics.fill(
                0, height - 27,
                width, height,
                DARK
        );

        graphics.drawString(
                font,
                "MateLauncher",
                12,
                height - 18,
                ORANGE
        );

        graphics.drawString(
                font,
                "Made for Minecraft",
                width - 125,
                height - 18,
                0xFFBBBBBB
        );

        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
