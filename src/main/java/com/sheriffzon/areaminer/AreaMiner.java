package com.sheriffzon.areaminer;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AreaMiner implements ModInitializer {
    public static final String MOD_ID = "area_miner";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Area Miner initialising for Minecraft 26.2.");
    }
}
