package com.ecommerce.pages;

import com.ecommerce.utils.WaitUtils;
import org.openqa.selenium.By;

public class CheckoutInformationPage {
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");

    public CheckoutOverviewPage enterCustomerInformation(String firstName, String lastName, String postalCode) {
        WaitUtils.type(firstNameInput, firstName);
        WaitUtils.type(lastNameInput, lastName);
        WaitUtils.type(postalCodeInput, postalCode);
        WaitUtils.click(continueButton);
        return new CheckoutOverviewPage();
    }
}
