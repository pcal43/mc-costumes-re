package com.drgrass.costumes.neoforge;

import com.drgrass.costumes.Costumes;
import net.neoforged.fml.common.Mod;

@Mod(Costumes.MOD_ID)
public final class NeoForgeCostumesMod {
    public NeoForgeCostumesMod() {
        Costumes.initialize();
    }
}
