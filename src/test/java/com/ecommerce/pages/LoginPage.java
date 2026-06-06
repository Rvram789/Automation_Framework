package com.ecommerce.pages;

import com.ecommerce.utils.WaitUtils;
import org.openqa.selenium.By;

public class LoginPage {
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public InventoryPage login(String username, String password) {
        WaitUtils.type(usernameInput, username);
        WaitUtils.type(passwordInput, password);
        WaitUtils.click(loginButton);
        return new InventoryPage();
    }

    public String getErrorMessage() {
        return WaitUtils.text(errorMessage);
    }
}
