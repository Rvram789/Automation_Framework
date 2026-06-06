package com.ecommerce.utils;

import com.ecommerce.constants.FrameworkConstants;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class CsvUtils {
    private CsvUtils() {
    }

    public static List<Map<String, String>> read(String fileName) {
        Path filePath = FrameworkConstants.TEST_DATA_DIR.resolve(fileName);
        try {
            List<String> lines = Files.readAllLines(filePath);
            if (lines.size() < 2) {
                return List.of();
            }

            String[] headers = split(lines.get(0));
            List<Map<String, String>> rows = new ArrayList<>();
            for (int i = 1; i < lines.size(); i++) {
                String[] values = split(lines.get(i));
                Map<String, String> row = new LinkedHashMap<>();
                for (int column = 0; column < headers.length; column++) {
                    row.put(headers[column], column < values.length ? values[column] : "");
                }
                rows.add(row);
            }
            return rows;
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read CSV test data: " + filePath, exception);
        }
    }

    private static String[] split(String line) {
        return line.split("\\s*,\\s*");
    }
}
