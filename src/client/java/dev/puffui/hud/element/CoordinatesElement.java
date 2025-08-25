package dev.puffui.hud.element;

import dev.puffui.api.element.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;

public class CoordinatesElement extends HudElement {

    public CoordinatesElement() {
        super("coordinates");
    }

    @Override
    public void render(DrawContext context) {
        PlayerEntity player = MinecraftClient.getInstance().player;
        if (player == null) return;

        String text = String.format("XYZ: %.1f / %.1f / %.1f", player.getX(), player.getY(), player.getZ());
        context.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, text, 0, 0, 0xFFFFFF);
    }

    @Override
    public int getWidth() {
        // Calculate width based on the text
        return MinecraftClient.getInstance().textRenderer.getWidth("XYZ: 0000.0 / 000.0 / 0000.0");
    }

    @Override
    public int getHeight() {
        return MinecraftClient.getInstance().textRenderer.fontHeight;
    }
}
