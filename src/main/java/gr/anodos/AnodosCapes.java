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
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("anodos-cape.txt");
    public static String cape = load();

    private static String load() {
        try {
            return Files.readString(FILE).trim();
        } catch (java.io.IOException e) {
            return "ninjalykos";
        }
    }

    public static void setCape(String id) {
        cape = id;
        try {
            Files.writeString(FILE, id);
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
