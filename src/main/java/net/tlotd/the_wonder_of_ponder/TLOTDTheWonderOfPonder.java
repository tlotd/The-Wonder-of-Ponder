package net.tlotd.the_wonder_of_ponder;

import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TLOTDTheWonderOfPonder implements ModInitializer {
	public static final String MOD_ID = "the-wonder-of-ponder";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		LOGGER.info("Initializieng: TLOTD: The Wonder of Ponder");
	}
}