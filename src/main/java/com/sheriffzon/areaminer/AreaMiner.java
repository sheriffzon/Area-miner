package com.sheriffzon.areaminer;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AreaMiner implements ModInitializer {
    public static final String MOD_ID = "area_miner";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModItems.initialize();
        ServerPlayConnectionEvents.DISCONNECT.register((handler, server) ->
                AreaSelectorItem.clearState(handler.player.getUUID()));
        LOGGER.info("Area Miner initialised for Minecraft 26.2.");
    }
}
