package com.ecommerce.utils;

import com.ecommerce.config.ConfigManager;
import com.ecommerce.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class WaitUtils {
    private WaitUtils() {
    }

    public static WebElement visible(By locator) {
        return webDriverWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement clickable(By locator) {
        return webDriverWait().until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static void click(By locator) {
        clickable(locator).click();
    }

    public static void type(By locator, String value) {
        WebElement element = visible(locator);
        element.clear();
        element.sendKeys(value);
    }

    public static String text(By locator) {
        return visible(locator).getText();
    }

    public static void selectByVisibleText(By locator, String visibleText) {
        new Select(visible(locator)).selectByVisibleText(visibleText);
    }

    private static WebDriverWait webDriverWait() {
        return new WebDriverWait(
                DriverManager.getDriver(),
                Duration.ofSeconds(ConfigManager.getInt("explicitWaitSeconds", 15))
        );
    }
}
