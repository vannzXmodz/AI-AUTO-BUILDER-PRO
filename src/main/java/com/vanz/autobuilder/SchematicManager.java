
package com.vanz.autobuilder;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

public final class SchematicManager {

    private static final Path FOLDER =
            FabricLoader.getInstance()
                    .getConfigDir()
                    .resolve("ai-auto-builder")
                    .resolve("schematics");

    private static List<String> files = new ArrayList<>();

    private static String lastError = "";

    private SchematicManager() {
        // Prevent object creation
    }

    /**
     * Scan the schematics folder.
     * Supported formats:
     * .schem
     * .schematic
     * .litematic
     */
    public static synchronized void scan() {

        List<String> scannedFiles = new ArrayList<>();

        lastError = "";

        try {
            Files.createDirectories(FOLDER);

            try (Stream<Path> stream = Files.list(FOLDER)) {

                stream
                        .filter(Files::isRegularFile)
                        .filter(SchematicManager::isSupportedFile)
                        .map(path -> path.getFileName().toString())
                        .sorted(String.CASE_INSENSITIVE_ORDER)
                        .forEach(scannedFiles::add);
            }

            files = scannedFiles;

        } catch (IOException error) {

            files = new ArrayList<>();

            lastError = error.getMessage() != null
                    ? error.getMessage()
                    : "Unable to scan schematic folder.";

        }
    }

    /**
     * Check supported schematic extensions.
     */
    private static boolean isSupportedFile(Path path) {

        String name = path.getFileName()
                .toString()
                .toLowerCase(Locale.ROOT);

        return name.endsWith(".schem")
                || name.endsWith(".schematic")
                || name.endsWith(".litematic");
    }

    /**
     * Get all scanned schematic filenames.
     */
    public static synchronized List<String> getFiles() {

        return new ArrayList<>(files);
    }

    /**
     * Get the schematic folder path.
     */
    public static Path getFolder() {

        return FOLDER;
    }

    /**
     * Get the number of scanned files.
     */
    public static synchronized int getFileCount() {

        return files.size();
    }

    /**
     * Check if any schematic files were found.
     */
    public static synchronized boolean hasFiles() {

        return !files.isEmpty();
    }

    /**
     * Get the last scanning error.
     */
    public static String getLastError() {

        return lastError;
    }

    /**
     * Check whether the schematic folder exists.
     */
    public static boolean folderExists() {

        return Files.isDirectory(FOLDER);
    }

    /**
     * Open the schematic folder path.
     */
    public static Path getSchematicFolder() {

        try {
            Files.createDirectories(FOLDER);
        } catch (IOException error) {
            lastError = error.getMessage();
        }

        return FOLDER;
    }
}
