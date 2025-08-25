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

    private static final net.minecraft.util.Identifier ICONS = new net.minecraft.util.Identifier("minecraft", "textures/gui/icons.png");

    @Override
    public void render(DrawContext context) {
        if (this.type == HeartType.EMPTY) {
            return; // Don't render empty hearts
        }

        int u = 52; // U-coordinate for full heart
        if (this.type == HeartType.HALF) {
            u = 61; // U-coordinate for half heart
        }

        int v = 0; // V-coordinate for normal hearts
        if (isHardcore) {
            v = 45;
        }

        context.drawTexture(ICONS, 0, 0, u, v, 9, 9);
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
