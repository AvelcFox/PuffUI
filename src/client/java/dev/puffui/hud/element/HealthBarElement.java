package dev.puffui.hud.element;

import dev.puffui.api.element.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;
import java.util.ArrayList;
import java.util.List;

public class HealthBarElement extends HudElement {

    private final List<HeartElement> hearts = new ArrayList<>();

    public HealthBarElement() {
        super("health_bar");
        for (int i = 0; i < 10; i++) {
            hearts.add(new HeartElement(i));
        }
    }

    @Override
    public void render(DrawContext context) {
        // This element itself doesn't render. It manages the heart elements.
        // We need to update the children's state.
        updateHeartStates();
    }

    private void updateHeartStates() {
        PlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) return;

        // Complex logic to determine each heart's state will go here.
        // For now, this is just a placeholder.
    }

    public List<HeartElement> getHeartElements() {
        return hearts;
    }

    @Override
    public int getWidth() {
        return 9 * 10; // 10 hearts, 9 pixels wide each
    }

    @Override
    public int getHeight() {
        return 9; // 9 pixels high
    }
}
