package dev.puffui;

import dev.puffui.api.HudRegistry;
import dev.puffui.api.PuffUIModule;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PuffUI implements ModInitializer, PuffUIModule {
	public static final String MOD_ID = "puffui";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("PuffUI is initializing!");
	}

	@Override
	public void registerElements(HudRegistry registry) {
		// In the future, we might register common (client+server) elements here.
		// For now, our elements are client-side only.
	}
}
