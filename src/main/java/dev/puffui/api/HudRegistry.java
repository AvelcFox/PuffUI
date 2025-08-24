package dev.puffui.api;

import dev.puffui.api.element.HudElement;

/**
 * A registry for HUD elements.
 */
@FunctionalInterface
public interface HudRegistry {
    /**
     * Registers a new HUD element.
     *
     * @param element The element to register.
     */
    void register(HudElement element);
}
