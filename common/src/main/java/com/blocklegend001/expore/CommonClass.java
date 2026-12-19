package com.blocklegend001.expore;

import com.blocklegend001.expore.platform.Services;

public class CommonClass {
    public static void init() {
        if (Services.PLATFORM.isModLoaded("expore")) {
            Constants.LOG.info("ExpOre Loaded!");
        }
    }
}