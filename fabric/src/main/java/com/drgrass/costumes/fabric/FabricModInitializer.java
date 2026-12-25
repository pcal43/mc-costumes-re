package com.drgrass.costumes.fabric;

import com.drgrass.costumes.CostumeCatalogue;
import com.drgrass.costumes.Costumes;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;

public final class FabricModInitializer implements ModInitializer {
    @Override
    public void onInitialize() {
        Costumes.initialize();
        for (CostumeCatalogue.Piece piece : CostumeCatalogue.PIECES) {
            Registry.register(BuiltInRegistries.ITEM, piece.key(), piece.createItem());
        }
        for (CostumeCatalogue.Tab tab : CostumeCatalogue.Tab.values()) {
            Registry.register(
                BuiltInRegistries.CREATIVE_MODE_TAB,
                tab.key(),
                tab.configure(FabricCreativeModeTab.builder()).build()
            );
            CreativeModeTabEvents.modifyOutputEvent(tab.key()).register(output ->
                tab.items().forEach(item ->
                    output.accept(item.getDefaultInstance(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS)
                )
            );
        }
    }
}
