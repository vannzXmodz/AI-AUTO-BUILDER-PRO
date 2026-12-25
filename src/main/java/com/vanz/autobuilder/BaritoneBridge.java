package com.vanz.autobuilder;

import net.fabricmc.loader.api.FabricLoader;

public final class BaritoneBridge {

private BaritoneBridge() {}
public static boolean isInstalled() {
    return FabricLoader.getInstance()
        .getAllMods()
        .stream()
        .anyMatch(mod ->
            mod.getMetadata()
                .getId()
                .toLowerCase()
                .contains("baritone")
        );
}

}
