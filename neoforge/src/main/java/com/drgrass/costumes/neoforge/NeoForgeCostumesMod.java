package com.drgrass.costumes.neoforge;

import com.drgrass.costumes.CostumeCatalogue;
import com.drgrass.costumes.Costumes;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(Costumes.MOD_ID)
public final class NeoForgeCostumesMod {
    public NeoForgeCostumesMod(IEventBus modBus) {
        Costumes.initialize();
        DeferredRegister<Item> items = DeferredRegister.create(Registries.ITEM, Costumes.MOD_ID);
        DeferredRegister<CreativeModeTab> tabs = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Costumes.MOD_ID);

        for (CostumeCatalogue.Piece piece : CostumeCatalogue.PIECES) {
            items.register(piece.path(), piece::createItem);
        }
        for (CostumeCatalogue.Tab tab : CostumeCatalogue.Tab.values()) {
            tabs.register(tab.key().identifier().getPath(), () ->
                tab.configure(CreativeModeTab.builder().withSearchBar())
                    .displayItems((parameters, output) -> tab.items().forEach(output::accept))
                    .build()
            );
        }
        items.register(modBus);
        tabs.register(modBus);
    }
}
