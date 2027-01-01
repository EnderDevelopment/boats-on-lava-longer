package com.enderdevelopment.lavaboats;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Main entrypoint. The mixin into AbstractBoat applies on both sides; the
 * tick-count protection logic works the same on the client and the server.
 */
public class LavaBoatsMod implements ModInitializer {
    public static final String MOD_ID = "lava_boats";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    /** Number of game ticks a boat is protected from lava damage after entering it. */
    public static final int LAVA_GRACE_TICKS = 5;

    @Override
    public void onInitialize() {
        LOGGER.info("Lava Boats loaded: boats now survive {} game ticks of lava.", LAVA_GRACE_TICKS);
    }
}
