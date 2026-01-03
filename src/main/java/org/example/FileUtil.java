package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileUtil {

    private static final String OUTPUT_DIR = "output";

    static {
        try {
            Files.createDirectories(Path.of(OUTPUT_DIR));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void writeLines(String fileName, List<String> lines) {
        try {
            Files.write(Path.of(OUTPUT_DIR, fileName), lines);
        } catch (IOException e) {
            throw new RuntimeException("Error writing file: " + fileName, e);
        }
    }

    public static List<String> readLines(String fileName) {
        try {
            return Files.readAllLines(Path.of(OUTPUT_DIR, fileName));
        } catch (IOException e) {
            throw new RuntimeException("Error reading file: " + fileName, e);
        }
    }
}
