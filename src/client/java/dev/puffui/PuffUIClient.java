package dev.puffui;

import dev.puffui.hud.HudManager;
import dev.puffui.hud.element.HotbarElement;
import dev.puffui.theme.ThemeManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;


public class PuffUIClient implements ClientModInitializer {
	public static final ThemeManager THEME_MANAGER = new ThemeManager();
	public static final HudManager HUD_MANAGER = new HudManager();

	@Override
	public void onInitializeClient() {
		THEME_MANAGER.discoverThemes();

		// Register default elements
		HUD_MANAGER.register(new HotbarElement());
		// We will register more elements (health, armor, etc.) here later.

		// Register our render callback
		HudRenderCallback.EVENT.register(this::onHudRender);

		// Register keybindings
		dev.puffui.binding.Keybindings.register();
	}

	private void onHudRender(DrawContext drawContext, float tickDelta) {
		if (THEME_MANAGER.getCurrentTheme() == null) {
			// User's requested feature: show a message if no theme is configured.
			MinecraftClient client = MinecraftClient.getInstance();
			drawContext.drawTextWithShadow(client.textRenderer, "PuffUI: Mod is active. No theme loaded.", 10, 10, 0xFFFFFF);
		} else {
			HUD_MANAGER.renderAll(drawContext);
		}
	}
}
