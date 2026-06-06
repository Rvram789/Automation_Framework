package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.CartPage;
import com.ecommerce.pages.InventoryPage;
import com.ecommerce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartManagementTest extends BaseTest {
    @Test(groups = {"smoke", "regression"})
    public void addProductToCartAndValidateCartBadge() {
        InventoryPage inventoryPage = new LoginPage().login("standard_user", "secret_sauce");

        inventoryPage.addProductToCart("Sauce Labs Backpack");

        Assert.assertEquals(inventoryPage.getCartCount(), 1, "Cart badge should show one item.");
        Assert.assertTrue(inventoryPage.openCart().hasProduct("Sauce Labs Backpack"), "Cart should contain selected product.");
    }

    @Test(groups = "regression")
    public void addMultipleProductsAndRemoveOneProduct() {
        InventoryPage inventoryPage = new LoginPage().login("standard_user", "secret_sauce");

        inventoryPage
                .addProductToCart("Sauce Labs Backpack")
                .addProductToCart("Sauce Labs Bike Light")
                .removeProductFromCart("Sauce Labs Backpack");

        Assert.assertEquals(inventoryPage.getCartCount(), 1, "Cart badge should reflect remaining product count.");

        CartPage cartPage = inventoryPage.openCart();
        Assert.assertFalse(cartPage.hasProduct("Sauce Labs Backpack"), "Removed product should not be in cart.");
        Assert.assertTrue(cartPage.hasProduct("Sauce Labs Bike Light"), "Remaining product should stay in cart.");
    }

    @Test(groups = "regression")
    public void continueShoppingReturnsUserToInventory() {
        InventoryPage inventoryPage = new LoginPage().login("standard_user", "secret_sauce")
                .addProductToCart("Sauce Labs Fleece Jacket")
                .openCart()
                .continueShopping();

        Assert.assertTrue(inventoryPage.isLoaded(), "Continue shopping should navigate back to inventory.");
    }
}
