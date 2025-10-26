package shroopy.tricksterclockring;

import io.wispforest.accessories.api.client.AccessoriesRendererRegistry;
import net.fabricmc.api.ClientModInitializer;

public class TricksterClockRingClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		AccessoriesRendererRegistry.registerNoRenderer(TricksterClockRing.CLOCK_RING);
	}
}