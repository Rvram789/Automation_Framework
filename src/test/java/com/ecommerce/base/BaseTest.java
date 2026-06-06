package com.ecommerce.base;

import com.ecommerce.config.ConfigManager;
import com.ecommerce.driver.DriverFactory;
import com.ecommerce.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public abstract class BaseTest {
    @Parameters("browser")
    @BeforeMethod(alwaysRun = true)
    public void setUp(@Optional String browser) {
        String selectedBrowser = browser == null || browser.startsWith("${")
                ? ConfigManager.get("browser", "chrome")
                : browser;
        WebDriver driver = DriverFactory.createDriver(selectedBrowser);
        DriverManager.setDriver(driver);
        driver.get(ConfigManager.get("baseUrl"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverManager.quitDriver();
    }
}
