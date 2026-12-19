package com.blocklegend001.expore.item;

import com.blocklegend001.expore.Constants;
import com.blocklegend001.expore.blocks.ModBlocks;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ModCreativeModTabs {

    public static void registerTabs() {
        ResourceKey<CreativeModeTab> tab = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.fromNamespaceAndPath(Constants.MOD_ID, "tab"));
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, tab, FabricCreativeModeTab.builder()
                .icon(() -> new ItemStack(ModBlocks.EXP_ORE))
                .title(Component.translatable("itemGroup.expore"))
                .displayItems((context, entries) -> {
                    entries.accept(ModBlocks.EXP_ORE);
                    entries.accept(ModBlocks.DEEPSLATE_EXP_ORE);
                    entries.accept(ModBlocks.NETHER_EXP_ORE);
                    entries.accept(ModBlocks.END_EXP_ORE);
                })
                .build());
    }
}
