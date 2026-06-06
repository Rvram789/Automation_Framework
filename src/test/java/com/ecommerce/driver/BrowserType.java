package com.ecommerce.driver;

public enum BrowserType {
    CHROME,
    FIREFOX,
    EDGE;

    public static BrowserType from(String browser) {
        if (browser == null || browser.isBlank() || browser.startsWith("${")) {
            return CHROME;
        }
        return BrowserType.valueOf(browser.trim().toUpperCase());
    }
}
