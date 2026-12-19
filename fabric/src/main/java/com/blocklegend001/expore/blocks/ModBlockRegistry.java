package com.blocklegend001.expore.blocks;

import com.blocklegend001.expore.Constants;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModBlockRegistry {

    public static void registerBlocks() {
        registerBlock("exp_ore", ModBlocks.EXP_ORE);
        registerBlock("deepslate_exp_ore", ModBlocks.DEEPSLATE_EXP_ORE);
        registerBlock("nether_exp_ore", ModBlocks.NETHER_EXP_ORE);
        registerBlock("end_exp_ore", ModBlocks.END_EXP_ORE);
    }

    private static void registerBlock(String name, Block block) {
        Identifier id = id(name);

        Registry.register(BuiltInRegistries.BLOCK, id, block);

        Registry.register(
                BuiltInRegistries.ITEM,
                id,
                new BlockItem(block, new Item.Properties()
                        .setId(ResourceKey.create(Registries.ITEM, id))
                        .useBlockDescriptionPrefix())
        );
    }

    private static Identifier id(String name) {
        return Identifier.fromNamespaceAndPath(Constants.MOD_ID, name);
    }
}