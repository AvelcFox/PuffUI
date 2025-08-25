package dev.puffui.animation;

import net.minecraft.client.gui.DrawContext;

public class SlideInAnimation extends Animation {

    private final float startX, startY;
    private final float endX, endY;

    public SlideInAnimation(int duration, float startX, float startY, float endX, float endY) {
        super(duration);
        this.startX = startX;
        this.startY = startY;
        this.endX = endX;
        this.endY = endY;
    }

    public float getXOffset() {
        if (!isRunning()) return endX;
        return startX + (endX - startX) * getProgress();
    }

    public float getYOffset() {
        if (!isRunning()) return endY;
        return startY + (endY - startY) * getProgress();
    }

    @Override
    public void apply(DrawContext context) {
        // The logic is handled by getXOffset and getYOffset,
        // which will be applied to the matrix stack in HudManager.
    }
}
