package com.blocklegend001.expore;

import com.blocklegend001.expore.blocks.ModBlockRegistry;
import com.blocklegend001.expore.config.ExpOreConfig;
import com.blocklegend001.expore.item.ModCreativeModTabs;
import com.blocklegend001.expore.item.ModItemRegistry;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class ExpOre {

    public ExpOre(IEventBus eventBus) {
        CommonClass.init();
        ExpOreConfig.loadConfig();
        ModItemRegistry.ITEMS.register(eventBus);
        ModBlockRegistry.BLOCKS.register(eventBus);
        ModCreativeModTabs.TABS.register(eventBus);
    }
}