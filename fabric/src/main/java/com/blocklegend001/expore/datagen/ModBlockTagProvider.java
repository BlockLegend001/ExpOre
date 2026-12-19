package com.blocklegend001.expore.datagen;

import com.blocklegend001.expore.blocks.ModBlocks;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagsProvider;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalBlockTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagsProvider.BlockTagsProvider {
    public ModBlockTagProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
        super(output, registryLookupFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        builder(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.DEEPSLATE_EXP_ORE.properties().blockId())
                .add(ModBlocks.EXP_ORE.properties().blockId())
                .add(ModBlocks.NETHER_EXP_ORE.properties().blockId())
                .add(ModBlocks.END_EXP_ORE.properties().blockId());

        builder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.DEEPSLATE_EXP_ORE.properties().blockId())
                .add(ModBlocks.EXP_ORE.properties().blockId())
                .add(ModBlocks.NETHER_EXP_ORE.properties().blockId())
                .add(ModBlocks.END_EXP_ORE.properties().blockId());

        builder(ConventionalBlockTags.ORES)
                .add(ModBlocks.DEEPSLATE_EXP_ORE.properties().blockId())
                .add(ModBlocks.EXP_ORE.properties().blockId())
                .add(ModBlocks.NETHER_EXP_ORE.properties().blockId())
                .add(ModBlocks.END_EXP_ORE.properties().blockId());
    }
}