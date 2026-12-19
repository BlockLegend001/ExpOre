package com.blocklegend001.expore.blocks;

import com.blocklegend001.expore.Constants;
import com.blocklegend001.expore.config.ExpOreConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class ModBlocks {

    public static final Block EXP_ORE = new DropExperienceBlock(UniformInt.of(ExpOreConfig.expOreMinExperience, ExpOreConfig.expOreMaxExperience),
            BlockBehaviour.Properties.ofFullCopy(Blocks.STONE)
                    .strength(4f).requiresCorrectToolForDrops()
                    .setId(key("exp_ore")));

    public static final Block DEEPSLATE_EXP_ORE = new DropExperienceBlock(UniformInt.of(ExpOreConfig.deepslateExpOreMinExperience, ExpOreConfig.deepslateExpOreMaxExperience),
            BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE)
                    .strength(4f).requiresCorrectToolForDrops()
                    .setId(key("deepslate_exp_ore")));

    public static final Block NETHER_EXP_ORE = new DropExperienceBlock(UniformInt.of(ExpOreConfig.netherExpOreMinExperience, ExpOreConfig.netherExpOreMaxExperience),
            BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERRACK)
                    .strength(4f).requiresCorrectToolForDrops()
                    .setId(key("nether_exp_ore")));

    public static final Block END_EXP_ORE = new DropExperienceBlock(UniformInt.of(ExpOreConfig.endExpOreMinExperience, ExpOreConfig.endExpOreMaxExperience),
            BlockBehaviour.Properties.ofFullCopy(Blocks.END_STONE)
                    .strength(4f).requiresCorrectToolForDrops()
                    .setId(key("end_exp_ore")));

    private static ResourceKey<Block> key(String name)
    {
        return ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
    }
}
