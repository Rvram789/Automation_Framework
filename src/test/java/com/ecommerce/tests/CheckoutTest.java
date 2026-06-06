package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.data.TestDataProvider;
import com.ecommerce.pages.CheckoutCompletePage;
import com.ecommerce.pages.CheckoutOverviewPage;
import com.ecommerce.pages.InventoryPage;
import com.ecommerce.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;

public class CheckoutTest extends BaseTest {
    @Test(groups = {"smoke", "regression"}, dataProvider = "checkoutScenarios", dataProviderClass = TestDataProvider.class)
    public void completeCheckoutForMultipleProductConfigurations(Map<String, String> checkoutData) {
        InventoryPage inventoryPage = new LoginPage().login(checkoutData.get("username"), checkoutData.get("password"));

        CheckoutOverviewPage overviewPage = inventoryPage
                .addProductToCart(checkoutData.get("productName"))
                .openCart()
                .checkout()
                .enterCustomerInformation(
                        checkoutData.get("firstName"),
                        checkoutData.get("lastName"),
                        checkoutData.get("postalCode")
                );

        Assert.assertTrue(overviewPage.hasProduct(checkoutData.get("productName")), "Checkout overview should show selected product.");
        Assert.assertTrue(overviewPage.getTotalAmount().startsWith("Total: $"), "Checkout should calculate a total.");

        CheckoutCompletePage completePage = overviewPage.finishOrder();
        Assert.assertEquals(completePage.getConfirmationMessage(), "Thank you for your order!");
    }
}
