package com.ecommerce.pages;

import com.ecommerce.driver.DriverManager;
import com.ecommerce.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.Comparator;
import java.util.List;

public class InventoryPage {
    private final By title = By.cssSelector("[data-test='title']");
    private final By inventoryItems = By.cssSelector("[data-test='inventory-item']");
    private final By cartLink = By.cssSelector("[data-test='shopping-cart-link']");
    private final By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By sortDropdown = By.cssSelector("[data-test='product-sort-container']");

    public boolean isLoaded() {
        return "Products".equals(WaitUtils.text(title));
    }

    public void sortBy(String visibleText) {
        WaitUtils.selectByVisibleText(sortDropdown, visibleText);
    }

    public boolean hasProduct(String productName) {
        return DriverManager.getDriver().findElements(productNameLocator(productName)).size() > 0;
    }

    public String getProductPrice(String productName) {
        return productCard(productName).findElement(By.cssSelector("[data-test='inventory-item-price']")).getText();
    }

    public InventoryPage addProductToCart(String productName) {
        productCard(productName).findElement(By.tagName("button")).click();
        return this;
    }

    public InventoryPage removeProductFromCart(String productName) {
        productCard(productName).findElement(By.tagName("button")).click();
        return this;
    }

    public int getCartCount() {
        return DriverManager.getDriver().findElements(cartBadge).isEmpty()
                ? 0
                : Integer.parseInt(WaitUtils.text(cartBadge));
    }

    public CartPage openCart() {
        WaitUtils.click(cartLink);
        return new CartPage();
    }

    public boolean productNamesAreSortedAscending() {
        List<String> names = getProductCards().stream()
                .map(card -> card.findElement(By.cssSelector("[data-test='inventory-item-name']")).getText())
                .toList();
        return names.equals(names.stream().sorted().toList());
    }

    public boolean pricesAreSortedLowToHigh() {
        List<Double> prices = getProductCards().stream()
                .map(card -> card.findElement(By.cssSelector("[data-test='inventory-item-price']")).getText())
                .map(price -> Double.parseDouble(price.replace("$", "")))
                .toList();
        return prices.equals(prices.stream().sorted(Comparator.naturalOrder()).toList());
    }

    private List<WebElement> getProductCards() {
        return DriverManager.getDriver().findElements(inventoryItems);
    }

    private WebElement productCard(String productName) {
        return WaitUtils.visible(productNameLocator(productName))
                .findElement(By.xpath("./ancestor::div[@data-test='inventory-item']"));
    }

    private By productNameLocator(String productName) {
        return By.xpath("//div[@data-test='inventory-item-name' and normalize-space()='" + productName + "']");
    }
}
