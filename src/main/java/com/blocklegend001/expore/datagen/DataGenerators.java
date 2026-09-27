package com.blocklegend001.expore.datagen;

import com.blocklegend001.expore.ExpOre;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = ExpOre.MODID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherDara(final GatherDataEvent.Client event) {
        var builder = new RegistrySetBuilder()
                .add(Registries.LOOT_TABLE, new ModLootTables());
        event.createReloadableRegistryObjects(builder);
        event.createProvider(ModBlockTagGenerator::new);

        event.createProvider(ModModelProvider::new);
        event.createWorldRegistryObjects(ModWorldGenProvider.BUILDER);
    }
}