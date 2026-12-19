
package com.blocklegend001.expore.blocks;

import com.blocklegend001.expore.Constants;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.blocklegend001.expore.item.ModItemRegistry.ITEMS;

public class ModBlockRegistry {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(Constants.MOD_ID);

    public static final DeferredBlock<Block> EXP_ORE =
            BLOCKS.register("exp_ore", () -> ModBlocks.EXP_ORE);

    public static final DeferredBlock<Block> DEEPSLATE_EXP_ORE =
            BLOCKS.register("deepslate_exp_ore", () -> ModBlocks.DEEPSLATE_EXP_ORE);

    public static final DeferredBlock<Block> NETHER_EXP_ORE =
            BLOCKS.register("nether_exp_ore", () -> ModBlocks.NETHER_EXP_ORE);

    public static final DeferredBlock<Block> END_EXP_ORE =
            BLOCKS.register("end_exp_ore", () -> ModBlocks.END_EXP_ORE);


    public static final DeferredItem<BlockItem> EXP_ORE_ITEM =
            ITEMS.registerSimpleBlockItem("exp_ore", EXP_ORE);

    public static final DeferredItem<BlockItem> DEEPSLATE_EXP_ORE_ITEM =
            ITEMS.registerSimpleBlockItem("deepslate_exp_ore", DEEPSLATE_EXP_ORE);

    public static final DeferredItem<BlockItem> NETHER_EXP_ORE_ITEM =
            ITEMS.registerSimpleBlockItem("nether_exp_ore", NETHER_EXP_ORE);

    public static final DeferredItem<BlockItem> END_EXP_ORE_ITEM =
            ITEMS.registerSimpleBlockItem("end_exp_ore", END_EXP_ORE);
}
