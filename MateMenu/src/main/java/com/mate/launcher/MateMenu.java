package com.mate.launcher;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MateMenu implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        ScreenEvents.AFTER_INIT.register(
            (client, screen, scaledWidth, scaledHeight) -> {

                if (!(screen instanceof TitleScreen)) {
                    return;
                }

                int centerX = scaledWidth / 2;
                int buttonY = scaledHeight / 4 + 96;

                ButtonWidget cosmetics = ButtonWidget.builder(
                    Text.literal("Cosmetics"),
                    button -> button.setMessage(
                        Text.literal("COMING SOON")
                    )
                ).dimensions(
                    centerX - 100,
                    buttonY,
                    200,
                    20
                ).build();

                ButtonWidget store = ButtonWidget.builder(
                    Text.literal("Store"),
                    button -> button.setMessage(
                        Text.literal("COMING SOON")
                    )
                ).dimensions(
                    centerX - 100,
                    buttonY + 24,
                    200,
                    20
                ).build();

                screen.addDrawableChild(cosmetics);
                screen.addDrawableChild(store);
            }
        );
    }
}
