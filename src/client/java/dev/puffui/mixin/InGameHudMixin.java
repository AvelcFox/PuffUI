package dev.puffui.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {

    // This mixin will cancel the rendering of the hotbar.
    @Inject(method = "renderHotbar", at = @At("HEAD"), cancellable = true)
    private void onRenderHotbar(float tickDelta, DrawContext context, CallbackInfo ci) {
        // Here we will later add our own hotbar rendering logic.
        // For now, we just cancel the original.
        ci.cancel();
    }

    // We can add more injections here to cancel other elements like health, hunger, armor, etc.
    // For example, to cancel the health bar:
    @Inject(method = "renderHealthBar", at = @At("HEAD"), cancellable = true)
    private void onRenderHealthBar(DrawContext context, CallbackInfo ci) {
        ci.cancel();
    }

    // To cancel the armor bar:
    @Inject(method = "renderArmor", at = @At("HEAD"), cancellable = true)
    private void onRenderArmor(DrawContext context, CallbackInfo ci) {
        ci.cancel();
    }

    // To cancel the food bar:
    @Inject(method = "renderFood", at = @At("HEAD"), cancellable = true)
    private void onRenderFood(DrawContext context, CallbackInfo ci) {
        ci.cancel();
    }

    // To cancel the air bar:
    @Inject(method = "renderAir", at = @At("HEAD"), cancellable = true)
    private void onRenderAir(DrawContext context, CallbackInfo ci) {
        ci.cancel();
    }

    // To cancel the experience bar:
    @Inject(method = "renderExperienceBar", at = @At("HEAD"), cancellable = true)
    private void onRenderExperienceBar(DrawContext context, int x, CallbackInfo ci) {
        ci.cancel();
    }
}
