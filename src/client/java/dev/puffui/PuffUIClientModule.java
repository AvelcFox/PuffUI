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
        registry.register(healthBar); // Register the manager so its update() method is called
        for (dev.puffui.hud.element.HeartElement heart : healthBar.getHeartElements()) {
            registry.register(heart);
        }

        dev.puffui.hud.element.CoordinatesElement coords = new dev.puffui.hud.element.CoordinatesElement();
        coords.setAnimation(new dev.puffui.animation.SlideInAnimation(500, -100, 0, 0, 0));
        registry.register(coords);

        dev.puffui.hud.element.ArmorBarElement armorBar = new dev.puffui.hud.element.ArmorBarElement();
        registry.register(armorBar);
        for (dev.puffui.hud.element.ArmorIconElement icon : armorBar.getArmorIconElements()) {
            registry.register(icon);
        }
    }
}
