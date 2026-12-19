package com.blocklegend001.expore;

import com.blocklegend001.expore.blocks.ModBlockRegistry;
import com.blocklegend001.expore.config.ExpOreConfig;
import com.blocklegend001.expore.item.ModCreativeModTabs;
import com.blocklegend001.expore.item.ModItemRegistry;
import net.fabricmc.api.ModInitializer;

public class ExpOre implements ModInitializer {

    @Override
    public void onInitialize() {
        CommonClass.init();
        ExpOreConfig.loadConfig();
        ModItemRegistry.registerItems();
        ModBlockRegistry.registerBlocks();
        ModCreativeModTabs.registerTabs();
    }
}
