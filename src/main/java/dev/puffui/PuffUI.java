package dev.puffui;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PuffUI implements ModInitializer {
	public static final String MOD_ID = "puffui";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("PuffUI is initializing!");
	}
}
