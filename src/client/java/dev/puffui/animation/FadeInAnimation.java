package dev.puffui.animation;

import net.minecraft.client.gui.DrawContext;

public class FadeInAnimation extends Animation {

    public FadeInAnimation(int duration) {
        super(duration);
    }

    @Override
    public void apply(DrawContext context) {
        if (!isRunning()) return;

        float progress = getProgress();
        // This is not how you apply alpha in DrawContext.
        // A real implementation would need to modify the render color.
        // This is a placeholder for the logic.
    }
}
