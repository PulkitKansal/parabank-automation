package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * LoginPage — represents the ParaBank login page.
 * 
 * Locators are stored as private By objects (not exposed outside).
 * Public methods represent user actions: login, getErrorMessage, etc.
 * This is the Page Object Model pattern — separating page structure from test logic.
 */
public class LoginPage extends BasePage {

    // Locators — using name, CSS, and XPath strategies
    private final By usernameField = By.name("username");
    private final By passwordField = By.name("password");
    private final By loginButton   = By.cssSelector("input[value='Log In']");
    private final By errorMessage  = By.className("error");
    private final By registerLink  = By.linkText("Register");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Navigate to the ParaBank login page
    public LoginPage open() {
        driver.get("https://parabank.parasoft.com/parabank/index.htm");
        return this;
    }

    // Perform login with given credentials
    public AccountsOverviewPage login(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
        return new AccountsOverviewPage(driver);
    }

    // Attempt login expecting failure (returns same page)
    public LoginPage loginExpectingError(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
        return this;
    }

    // Get error message text after failed login
    public String getErrorMessage() {
        return getText(errorMessage);
    }

    // Check if error message is displayed
    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }

    // Click the Register link
    public RegisterPage clickRegister() {
        click(registerLink);
        return new RegisterPage(driver);
    }
}
