package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

/**
 * AccountsOverviewPage — the landing page after successful login.
 * Shows account list with balances.
 */
public class AccountsOverviewPage extends BasePage {

    // Locators
    private final By pageTitle       = By.cssSelector("h1.title");
    private final By accountsTable   = By.id("accountTable");
    private final By accountLinks    = By.cssSelector("#accountTable a");
    private final By totalBalance    = By.id("accountTable");
    private final By welcomeMessage  = By.cssSelector(".smallText");
    private final By logoutLink      = By.linkText("Log Out");
    private final By transferFundsLink = By.linkText("Transfer Funds");
    private final By billPayLink     = By.linkText("Bill Pay");
    private final By openAccountLink = By.linkText("Open New Account");

    public AccountsOverviewPage(WebDriver driver) {
        super(driver);
    }

    // Check if the accounts page loaded successfully
    public boolean isPageLoaded() {
        return isDisplayed(pageTitle);
    }

    // Get the page heading text
    public String getHeadingText() {
        return getText(pageTitle);
    }

    // Get count of accounts displayed
    public int getAccountCount() {
        List<WebElement> accounts = driver.findElements(accountLinks);
        return accounts.size();
    }

    // Click on the first account to view details
    public void clickFirstAccount() {
        List<WebElement> accounts = driver.findElements(accountLinks);
        if (!accounts.isEmpty()) {
            accounts.get(0).click();
        }
    }

    // Navigate to Transfer Funds page
    public TransferFundsPage goToTransferFunds() {
        click(transferFundsLink);
        return new TransferFundsPage(driver);
    }

    // Navigate to Open New Account page
    public void goToOpenNewAccount() {
        click(openAccountLink);
    }

    // Logout and return to login page
    public LoginPage logout() {
        click(logoutLink);
        return new LoginPage(driver);
    }
}
