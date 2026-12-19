package com.blocklegend001.expore.datagen;

import com.blocklegend001.expore.Constants;
import com.blocklegend001.expore.world.feature.ModConfiguredFeatures;
import com.blocklegend001.expore.world.feature.ModPlacedFeatures;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModWorldGenProvider {

    public static final RegistrySetBuilder BUILDER =
            new RegistrySetBuilder()
                    .add(Registries.FEATURE, ModConfiguredFeatures::bootstrap)
                    .add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap)
                    .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomesModifiers::bootstrap);

    public static DatapackBuiltinEntriesProvider create(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries
    ) {
        return DatapackBuiltinEntriesProvider.forWorldLayer(
                output,
                Constants.MOD_ID,
                registries,
                BUILDER,
                Set.of(Constants.MOD_ID)
        );
    }
}