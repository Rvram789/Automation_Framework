package com.ecommerce.pages;

import com.ecommerce.utils.WaitUtils;
import org.openqa.selenium.By;

public class CheckoutCompletePage {
    private final By completeHeader = By.cssSelector("[data-test='complete-header']");

    public String getConfirmationMessage() {
        return WaitUtils.text(completeHeader);
    }
}
