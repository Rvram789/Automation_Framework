package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.data.TestDataProvider;
import com.ecommerce.pages.InventoryPage;
import com.ecommerce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class ProductSearchTest extends BaseTest {
    @Test(groups = {"smoke", "regression"}, dataProvider = "products", dataProviderClass = TestDataProvider.class)
    public void validateProductDiscoveryAndPrice(Map<String, String> product) {
        InventoryPage inventoryPage = new LoginPage().login("standard_user", "secret_sauce");

        inventoryPage.sortBy(product.get("sortOption"));

        Assert.assertTrue(inventoryPage.isLoaded(), "Inventory page should load after login.");
        Assert.assertTrue(inventoryPage.hasProduct(product.get("name")), "Product should be visible in inventory.");
        Assert.assertEquals(inventoryPage.getProductPrice(product.get("name")), product.get("expectedPrice"));
    }

    @Test(groups = "regression")
    public void validateProductSortingByNameAndPrice() {
        InventoryPage inventoryPage = new LoginPage().login("standard_user", "secret_sauce");

        inventoryPage.sortBy("Name (A to Z)");
        Assert.assertTrue(inventoryPage.productNamesAreSortedAscending(), "Product names should be sorted ascending.");

        inventoryPage.sortBy("Price (low to high)");
        Assert.assertTrue(inventoryPage.pricesAreSortedLowToHigh(), "Prices should be sorted low to high.");
    }
}
