package com.drgrass.costumes;

public final class Costumes {
    public static final String MOD_ID = "costumes";

    private static final System.Logger LOGGER = System.getLogger(MOD_ID);

    private Costumes() {
    }

    public static void initialize() {
        LOGGER.log(System.Logger.Level.INFO, "Initializing Costumes");
    }
}
