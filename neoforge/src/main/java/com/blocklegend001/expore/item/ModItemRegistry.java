package com.blocklegend001.expore.item;

import com.blocklegend001.expore.Constants;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItemRegistry {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Constants.MOD_ID);

    public static void registerItems() {
        Constants.LOG.info("Registering Mod Items for " + Constants.MOD_ID);
    }
}