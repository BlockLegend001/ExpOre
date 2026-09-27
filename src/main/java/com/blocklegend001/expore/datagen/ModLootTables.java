package com.blocklegend001.expore.datagen;

import com.blocklegend001.expore.blocks.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.WritableRegistry;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.data.loot.packs.VanillaLootTableProvider;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.ValidationContextSource;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

public class ModLootTables extends LootTableProvider {

    public ModLootTables() {
        super(Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(ModBlockLootSubProvider::new, LootContextParamSets.BLOCK)
        ));
    }

    private record ModLootables(LootTableSubProvider.Context output) implements LootTableSubProvider {
        @Override
        public void run() {

        }
    }

        private static class ModBlockLootSubProvider extends BlockLootSubProvider {
            protected ModBlockLootSubProvider(LootTableSubProvider.Context context) {
                super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
            }

            @Override
            protected void generate() {
                dropWhenSilkTouch(ModBlocks.EXP_ORE.get());
                dropWhenSilkTouch(ModBlocks.DEEPSLATE_EXP_ORE.get());
                dropWhenSilkTouch(ModBlocks.NETHER_EXP_ORE.get());
                dropWhenSilkTouch(ModBlocks.END_EXP_ORE.get());
            }

            @Override
            protected Iterable<Block> getKnownBlocks() {
                return ModBlocks.BLOCKS.getEntries().stream().map(DeferredHolder::get).collect(Collectors.toList());
            }
        }
    }