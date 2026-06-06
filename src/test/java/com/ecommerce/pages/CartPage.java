package com.ecommerce.pages;

import com.ecommerce.driver.DriverManager;
import com.ecommerce.utils.WaitUtils;
import org.openqa.selenium.By;

public class CartPage {
    private final By checkoutButton = By.id("checkout");
    private final By continueShoppingButton = By.id("continue-shopping");

    public boolean hasProduct(String productName) {
        return DriverManager.getDriver().findElements(productNameLocator(productName)).size() > 0;
    }

    public InventoryPage continueShopping() {
        WaitUtils.click(continueShoppingButton);
        return new InventoryPage();
    }

    public CheckoutInformationPage checkout() {
        WaitUtils.click(checkoutButton);
        return new CheckoutInformationPage();
    }

    private By productNameLocator(String productName) {
        return By.xpath("//div[@data-test='inventory-item-name' and normalize-space()='" + productName + "']");
    }
}
