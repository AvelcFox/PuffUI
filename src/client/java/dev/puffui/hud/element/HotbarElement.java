package dev.puffui.hud.element;

import dev.puffui.hud.Anchor;
import dev.puffui.hud.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.player.PlayerEntity;

public class HotbarElement extends HudElement {

    public HotbarElement() {
        super("hotbar");
        this.anchor = Anchor.BOTTOM_CENTER;
        this.offsetY = -22; // A reasonable default for a hotbar
    }

    @Override
    public void render(DrawContext context) {
        // In the future, we will render a custom hotbar here.
        // For now, let's render the vanilla one to prove the concept.
        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.player;
        if (player == null) return;

        // The matrix transformations are now handled by the HudManager.
        // We just need to render the element at the origin (0,0).
        context.drawTextWithShadow(client.textRenderer, "Hotbar Element", 0, 0, 0xFFFFFF);
    }

    @Override
    public int getWidth() {
        return 182; // Default hotbar width
    }

    @Override
    public int getHeight() {
        return 22; // Default hotbar height
    }
}
