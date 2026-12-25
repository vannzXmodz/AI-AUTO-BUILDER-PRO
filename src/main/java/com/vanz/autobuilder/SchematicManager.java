package com.vanz.autobuilder;

import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.;
import java.io.IOException;
import java.util.;

public final class SchematicManager {

private static final Path FOLDER =
    FabricLoader.getInstance()
        .getConfigDir()
        .resolve("ai-auto-builder")
        .resolve("schematics");
private static List<String> files = new ArrayList<>();
private SchematicManager() {}
public static void scan() {
    try {
        Files.createDirectories(FOLDER);
        try (var stream = Files.list(FOLDER)) {
            files = stream
                .filter(Files::isRegularFile)
                .filter(path -> {
                    String name = path.getFileName()
                        .toString().toLowerCase();
                    return name.endsWith(".schem")
                        || name.endsWith(".schematic")
                        || name.endsWith(".litematic");
                })
                .map(path -> path.getFileName().toString())
                .sorted()
                .toList();
        }
    } catch (IOException error) {
        files = new ArrayList<>();
    }
}
public static List<String> getFiles() {
    return files;
}
public static Path getFolder() {
    return FOLDER;
}

}
