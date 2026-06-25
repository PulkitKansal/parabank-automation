package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * RegisterPage — handles new customer registration on ParaBank.
 * Demonstrates handling forms with multiple input fields.
 */
public class RegisterPage extends BasePage {

    // Locators — form fields
    private final By firstNameField    = By.id("customer.firstName");
    private final By lastNameField     = By.id("customer.lastName");
    private final By addressField      = By.id("customer.address.street");
    private final By cityField         = By.id("customer.address.city");
    private final By stateField        = By.id("customer.address.state");
    private final By zipCodeField      = By.id("customer.address.zipCode");
    private final By phoneField        = By.id("customer.phoneNumber");
    private final By ssnField          = By.id("customer.ssn");
    private final By usernameField     = By.id("customer.username");
    private final By passwordField     = By.id("customer.password");
    private final By confirmPassField  = By.id("repeatedPassword");
    private final By registerButton    = By.cssSelector("input[value='Register']");
    private final By successMessage    = By.cssSelector("#rightPanel h1");
    private final By errorMessage      = By.className("error");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    // Fill the complete registration form
    public RegisterPage fillRegistrationForm(String firstName, String lastName,
            String address, String city, String state, String zipCode,
            String phone, String ssn, String username, String password) {

        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(addressField, address);
        type(cityField, city);
        type(stateField, state);
        type(zipCodeField, zipCode);
        type(phoneField, phone);
        type(ssnField, ssn);
        type(usernameField, username);
        type(passwordField, password);
        type(confirmPassField, password);
        return this;
    }

    // Click the Register button
    public RegisterPage clickRegister() {
        click(registerButton);
        return this;
    }

    // Get the success message after registration
    public String getSuccessMessage() {
        return getText(successMessage);
    }

    // Check if registration was successful
    public boolean isRegistrationSuccessful() {
        return isDisplayed(successMessage);
    }
}
