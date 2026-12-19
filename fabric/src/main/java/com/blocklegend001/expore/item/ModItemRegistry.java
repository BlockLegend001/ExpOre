package com.blocklegend001.expore.item;

import com.blocklegend001.expore.Constants;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class ModItemRegistry {
    private static Item registerItem(String name, Item item) {
        return Registry.register(
                BuiltInRegistries.ITEM,
                Identifier.fromNamespaceAndPath(Constants.MOD_ID, name),
                item
        );
    }

    public static void registerItems() {
        Constants.LOG.info("Registering Mod Items for " + Constants.MOD_ID);
    }
}
