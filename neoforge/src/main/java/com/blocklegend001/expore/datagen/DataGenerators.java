
package com.blocklegend001.expore.datagen;

import com.blocklegend001.expore.Constants;
import com.blocklegend001.expore.world.feature.ModConfiguredFeatures;
import com.blocklegend001.expore.world.feature.ModPlacedFeatures;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

@EventBusSubscriber(modid = Constants.MOD_ID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherData(final GatherDataEvent.Client event) {
        event.addProvider((output, lookupProvider) ->
                new ModBlockTagGenerator(output, lookupProvider, Constants.MOD_ID));

        event.addProvider(output ->
                new ModModelProvider(output, Constants.MOD_ID));
    }

    @SubscribeEvent
    public static void onGatherDataRegistryEntries(
            final GatherDataRegistryEntriesEvent event) {
                event.gatherFor(Constants.MOD_ID)
                        .add(Registries.FEATURE, ModConfiguredFeatures::bootstrap)
                        .add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap)
                        .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModBiomesModifiers::bootstrap)
                        .lootTable(
                        new LootTableProvider.SubProviderEntry(
                                ModLootTables.BlockSubProvider::new,
                                LootContextParamSets.BLOCK
                        )
                );
    }
}
