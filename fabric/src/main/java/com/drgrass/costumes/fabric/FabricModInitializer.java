package com.drgrass.costumes.fabric;

import com.drgrass.costumes.Costumes;
import net.fabricmc.api.ModInitializer;

public final class FabricModInitializer implements ModInitializer {
    @Override
    public void onInitialize() {
        Costumes.initialize();
    }
}
