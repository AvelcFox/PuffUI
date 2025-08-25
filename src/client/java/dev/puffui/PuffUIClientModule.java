package dev.puffui;

import dev.puffui.api.HudRegistry;
import dev.puffui.api.PuffUIModule;
import dev.puffui.hud.element.HotbarSlotElement;

public class PuffUIClientModule implements PuffUIModule {
    @Override
    public void registerElements(HudRegistry registry) {
        // Register client-side elements here
        for (int i = 0; i < 9; i++) {
            registry.register(new HotbarSlotElement(i));
        }

        dev.puffui.hud.element.HealthBarElement healthBar = new dev.puffui.hud.element.HealthBarElement();
        // We don't register the healthBar itself, as it doesn't render.
        // Instead, we register its children.
        for (dev.puffui.hud.element.HeartElement heart : healthBar.getHeartElements()) {
            registry.register(heart);
        }

        dev.puffui.hud.element.CoordinatesElement coords = new dev.puffui.hud.element.CoordinatesElement();
        coords.setAnimation(new dev.puffui.animation.SlideInAnimation(500, -100, 0, 0, 0));
        registry.register(coords);
    }
}
