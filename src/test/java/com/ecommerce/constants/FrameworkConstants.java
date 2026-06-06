package com.ecommerce.constants;

import java.nio.file.Path;

public final class FrameworkConstants {
    public static final Path CONFIG_FILE = Path.of("src", "test", "resources", "config", "config.properties");
    public static final Path TEST_DATA_DIR = Path.of("src", "test", "resources", "testdata");
    public static final Path REPORT_DIR = Path.of("reports");
    public static final Path SCREENSHOT_DIR = Path.of("screenshots");

    private FrameworkConstants() {
    }
}
