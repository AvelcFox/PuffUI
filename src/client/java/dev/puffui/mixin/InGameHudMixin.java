package dev.puffui.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(InGameHud.class)
public class InGameHudMixin {

    /**
     * @author Jules
     * @reason Completely replaces the vanilla hotbar rendering with nothing,
     * so we can render our own.
     */
    @Overwrite
    private void renderHotbar(float tickDelta, DrawContext context) {
        // Do nothing
    }

    /**
     * @author Jules
     * @reason Completely replaces the vanilla status bars rendering (health, armor, food, air)
     * with nothing, so we can render our own.
     */
    @Overwrite
    private void renderStatusBars(DrawContext context) {
        // Do nothing
    }

    /**
     * @author Jules
     * @reason Completely replaces the vanilla experience bar rendering with nothing,
     * so we can render our own.
     */
    @Overwrite
    public void renderExperienceBar(DrawContext context, int x) {
        // Do nothing
    }
}
