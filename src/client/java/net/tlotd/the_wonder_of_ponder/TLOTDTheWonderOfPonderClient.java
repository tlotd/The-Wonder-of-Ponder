package net.tlotd.the_wonder_of_ponder;

import net.createmod.ponder.foundation.PonderIndex;
import net.fabricmc.api.ClientModInitializer;
import net.tlotd.the_wonder_of_ponder.ponder.TLOTDPonderPlugin;

public class TLOTDTheWonderOfPonderClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		PonderIndex.addPlugin(new TLOTDPonderPlugin());
	}
}