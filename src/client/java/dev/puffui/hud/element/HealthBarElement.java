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
        // This element itself doesn't render. It only manages its children.
    }

    @Override
    public void update() {
        updateHeartStates();
    }

    private void updateHeartStates() {
        PlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) return;

        float health = player.getHealth();
        int absorption = Math.round(player.getAbsorptionAmount());

        boolean isHardcore = player.getWorld().getLevelProperties().isHardcore();

        for (int i = 0; i < hearts.size(); i++) {
            HeartElement heart = hearts.get(i);
            int heartValue = i * 2 + 1;

            HeartElement.HeartType type = HeartElement.HeartType.EMPTY;

            if (health >= heartValue + 1) {
                type = HeartElement.HeartType.FULL;
            } else if (health >= heartValue) {
                type = HeartElement.HeartType.HALF;
            }

            // This doesn't handle absorption hearts yet, but it's a start.
            heart.update(type, isHardcore, false, false);
        }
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
