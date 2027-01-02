package gr.anodos;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.joml.Quaternionf;
import org.joml.Vector3f;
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
        add("NinjaLykos", height / 2 - 46, () -> AnodosCapes.setCape("ninjalykos"));
        add("Glitch", height / 2 - 22, () -> AnodosCapes.setCape("glitch"));
        add("No cape", height / 2 + 2, () -> AnodosCapes.setCape(""));
        add("Done", height / 2 + 36, this::onClose);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
        super.render(graphics, mouseX, mouseY, delta);
        LocalPlayer player = minecraft.player;
        if (player == null) {
            graphics.drawCenteredString(font, "Join a world to see the 3D preview", width / 2, height - 24, 0xFFAAAAAA);
            return;
        }
        EntityRenderer<? super LocalPlayer, ?> renderer = minecraft.getEntityRenderDispatcher().getRenderer(player);
        EntityRenderState state = renderer.createRenderState(player, 1.0F);
        state.lightCoords = 15728880;
        state.shadowPieces.clear();
        state.outlineColor = 0;
        if (state instanceof LivingEntityRenderState living) {
            living.bodyRot = (System.currentTimeMillis() % 7200L) / 20.0F;
            living.yRot = 0;
            living.xRot = 0;
        }
        int right = width / 2 - 85;
        graphics.submitEntityRenderState(state, 60.0F, new Vector3f(0.0F, 0.95F, 0.0F),
                new Quaternionf().rotateZ((float) Math.PI), null,
                right - 110, height / 2 - 80, right, height / 2 + 80);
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
