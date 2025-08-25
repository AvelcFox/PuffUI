package dev.puffui.hud.element;

import dev.puffui.api.element.HudElement;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class HeartElement extends HudElement {

    public enum HeartType {
        FULL,
        HALF,
        EMPTY
    }

    private HeartType type = HeartType.EMPTY;
    private boolean isHardcore = false;
    private boolean isPoisoned = false;
    private boolean isWithered = false;

    public HeartElement(int index) {
        super("heart_" + index);
    }

    public void update(HeartType type, boolean isHardcore, boolean isPoisoned, boolean isWithered) {
        this.type = type;
        this.isHardcore = isHardcore;
        this.isPoisoned = isPoisoned;
        this.isWithered = isWithered;
    }

    @Override
    public void render(DrawContext context) {
        // Placeholder rendering
        String text = "Heart: " + type.name();
        context.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, text, 0, 0, 0xFFFFFF);
    }

    @Override
    public int getWidth() {
        return 9; // Heart icon width
    }

    @Override
    public int getHeight() {
        return 9; // Heart icon height
    }
}
