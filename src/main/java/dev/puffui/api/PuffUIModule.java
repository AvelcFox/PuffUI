package dev.puffui.api;

/**
 * The main entrypoint for mods who want to integrate with PuffUI.
 */
public interface PuffUIModule {
    /**
     * Called when PuffUI is ready for other mods to register their elements.
     *
     * @param registry The registry to register HUD elements with.
     */
    void registerElements(HudRegistry registry);
}
