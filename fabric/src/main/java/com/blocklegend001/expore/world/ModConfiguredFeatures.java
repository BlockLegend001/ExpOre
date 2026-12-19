package com.blocklegend001.expore.world;

import com.blocklegend001.expore.Constants;
import com.blocklegend001.expore.ExpOre;
import com.blocklegend001.expore.blocks.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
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

    public static final ResourceKey<Feature> EXP_ORE_KEY = registerKey("exp_ore");
    public static final ResourceKey<Feature> NETHER_EXP_ORE_KEY = registerKey("nether_exp_ore");
    public static final ResourceKey<Feature> END_EXP_ORE_KEY = registerKey("end_exp_ore");

    public static void bootstrap(BootstrapContext<Feature> context) {
        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);
        RuleTest netherrackReplaceables = new TagMatchTest(BlockTags.BASE_STONE_NETHER);
        RuleTest endstoneReplaceables = new BlockMatchTest(Blocks.END_STONE);

        List<BlockReplacement> overworldExpOres =
                List.of(BlockReplacement.replace(stoneReplaceables, ModBlocks.EXP_ORE.defaultBlockState()),
                        BlockReplacement.replace(deepslateReplaceables, ModBlocks.DEEPSLATE_EXP_ORE.defaultBlockState()));

        List<BlockReplacement> netherExpOres =
                List.of(BlockReplacement.replace(netherrackReplaceables, ModBlocks.NETHER_EXP_ORE.defaultBlockState()));

        List<BlockReplacement> endExpOres =
                List.of(BlockReplacement.replace(endstoneReplaceables, ModBlocks.END_EXP_ORE.defaultBlockState()));

        context.register(EXP_ORE_KEY, new OreFeature(overworldExpOres, 7));
        context.register(NETHER_EXP_ORE_KEY, new OreFeature(netherExpOres, 7));
        context.register(END_EXP_ORE_KEY, new OreFeature(endExpOres, 7));
    }

    public static ResourceKey<Feature> registerKey(String name) {
        return ResourceKey.create(Registries.FEATURE, Identifier.fromNamespaceAndPath(Constants.MOD_ID, name));
    }
}