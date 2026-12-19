package com.blocklegend001.expore.world.feature;

import com.blocklegend001.expore.Constants;
import com.blocklegend001.expore.ExpOre;
import com.blocklegend001.expore.blocks.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.BlockReplacement;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

import java.util.List;

public class ModConfiguredFeatures {

    public static final ResourceKey<Feature> OVERWORLD_EXP_ORE_KEY = createKey("overworld_exp_ore");
    public static final ResourceKey<Feature> NETHER_EXP_ORE_KEY = createKey("nether_exp_ore");
    public static final ResourceKey<Feature> END_EXP_ORE_KEY = createKey("end_exp_ore");

    public static void bootstrap(BootstrapContext<Feature> context) {
        RuleTest stoneReplacable = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepSlateReplacable = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
        RuleTest netherRackReplacable = new BlockMatchTest(Blocks.NETHERRACK);
        RuleTest endStoneReplacable = new BlockMatchTest(Blocks.END_STONE);

        List<BlockReplacement> overworldExpOre =
                List.of(BlockReplacement.replace(stoneReplacable, ModBlocks.EXP_ORE.defaultBlockState()),
                        BlockReplacement.replace(deepSlateReplacable, ModBlocks.DEEPSLATE_EXP_ORE.defaultBlockState()));

        List<BlockReplacement> netherExpOre =
                List.of(BlockReplacement.replace(netherRackReplacable, ModBlocks.NETHER_EXP_ORE.defaultBlockState()));

        List<BlockReplacement> endExpOre =
                List.of(BlockReplacement.replace(endStoneReplacable, ModBlocks.END_EXP_ORE.defaultBlockState()));

        context.register(NETHER_EXP_ORE_KEY, new OreFeature(netherExpOre, 7));
        context.register(END_EXP_ORE_KEY, new OreFeature(endExpOre, 7));
        context.register(OVERWORLD_EXP_ORE_KEY, new OreFeature(overworldExpOre, 7));
    }

    private static ResourceKey<Feature> createKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
    }
}