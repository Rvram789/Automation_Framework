package com.ecommerce.pages;

import com.ecommerce.driver.DriverManager;
import com.ecommerce.utils.WaitUtils;
import org.openqa.selenium.By;

public class CheckoutOverviewPage {
    private final By finishButton = By.id("finish");
    private final By totalAmount = By.cssSelector("[data-test='total-label']");

    public boolean hasProduct(String productName) {
        return DriverManager.getDriver().findElements(productNameLocator(productName)).size() > 0;
    }

    public String getTotalAmount() {
        return WaitUtils.text(totalAmount);
    }

    public CheckoutCompletePage finishOrder() {
        WaitUtils.click(finishButton);
        return new CheckoutCompletePage();
    }

    private By productNameLocator(String productName) {
        return By.xpath("//div[@data-test='inventory-item-name' and normalize-space()='" + productName + "']");
    }
}
