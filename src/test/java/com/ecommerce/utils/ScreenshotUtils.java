package com.ecommerce.utils;

import com.ecommerce.constants.FrameworkConstants;
import com.ecommerce.driver.DriverManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public final class ScreenshotUtils {
    private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    private ScreenshotUtils() {
    }

    public static String capture(String testName) {
        try {
            Files.createDirectories(FrameworkConstants.SCREENSHOT_DIR);
            Path source = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE).toPath();
            Path destination = FrameworkConstants.SCREENSHOT_DIR.resolve(
                    safeName(testName) + "-" + TIMESTAMP.format(LocalDateTime.now()) + "-" + UUID.randomUUID() + ".png"
            );
            Files.copy(source, destination);
            return destination.toAbsolutePath().toString();
        } catch (IOException | RuntimeException exception) {
            throw new IllegalStateException("Unable to capture screenshot for " + testName, exception);
        }
    }

    private static String safeName(String value) {
        return value.replaceAll("[^a-zA-Z0-9._-]", "_");
    }
}
