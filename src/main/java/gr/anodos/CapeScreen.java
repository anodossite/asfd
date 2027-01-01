package gr.anodos;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CapeScreen extends Screen {
    private final Screen parent;

    public CapeScreen(Screen parent) {
        super(Component.literal("Capes"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        add("NinjaLykos", height / 2 - 34, () -> AnodosCapes.setEnabled(true));
        add("No cape", height / 2 - 10, () -> AnodosCapes.setEnabled(false));
        add("Done", height / 2 + 24, this::onClose);
    }

    private void add(String label, int y, Runnable action) {
        addRenderableWidget(Button.builder(Component.literal(label), b -> action.run())
                .bounds(width / 2 - 75, y, 150, 20).build());
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }
}
