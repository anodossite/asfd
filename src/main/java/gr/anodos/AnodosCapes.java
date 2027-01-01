package gr.anodos;

import java.nio.file.*;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.gui.components.SpriteIconButton;
import net.minecraft.client.gui.screens.options.SkinCustomizationScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class AnodosCapes implements ClientModInitializer {
    private static final Path OFF = FabricLoader.getInstance().getConfigDir().resolve("anodos-off");
    public static boolean enabled = !Files.exists(OFF);

    public static void setEnabled(boolean on) {
        enabled = on;
        try {
            if (on) Files.deleteIfExists(OFF);
            else if (!Files.exists(OFF)) Files.createFile(OFF);
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void onInitializeClient() {
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (!(screen instanceof SkinCustomizationScreen)) return;
            SpriteIconButton button = SpriteIconButton
                    .builder(Component.literal("Capes"), b -> client.setScreen(new CapeScreen(screen)), true)
                    .size(20, 20)
                    .sprite(Identifier.fromNamespaceAndPath("anodos", "cape"), 16, 16)
                    .build();
            button.setPosition(width - 28, 6);
            Screens.getButtons(screen).add(button);
        });
    }
}
