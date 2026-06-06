package com.ecommerce.utils;

import com.ecommerce.constants.FrameworkConstants;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public final class JsonUtils {
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private JsonUtils() {
    }

    public static List<Map<String, String>> readArray(String fileName) {
        Path filePath = FrameworkConstants.TEST_DATA_DIR.resolve(fileName);
        try {
            return OBJECT_MAPPER.readValue(filePath.toFile(), new TypeReference<>() {
            });
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read JSON test data: " + filePath, exception);
        }
    }
}
