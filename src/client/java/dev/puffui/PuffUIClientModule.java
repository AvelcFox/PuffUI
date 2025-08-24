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
    }
}
