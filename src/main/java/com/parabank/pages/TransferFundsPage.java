package com.parabank.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

/**
 * TransferFundsPage — handles the fund transfer workflow.
 * Demonstrates dropdown handling with Select class.
 */
public class TransferFundsPage extends BasePage {

    // Locators
    private final By amountField     = By.id("amount");
    private final By fromAccountDrop = By.id("fromAccountId");
    private final By toAccountDrop   = By.id("toAccountId");
    private final By transferButton  = By.cssSelector("input[value='Transfer']");
    private final By successMessage  = By.cssSelector("h1.title");
    private final By transferResult  = By.cssSelector("#showResult p");

    public TransferFundsPage(WebDriver driver) {
        super(driver);
    }

    // Enter the transfer amount
    public TransferFundsPage enterAmount(String amount) {
        type(amountField, amount);
        return this;
    }

    // Select the "from" account using dropdown index
    public TransferFundsPage selectFromAccount(int index) {
        wait.until(ExpectedConditions.presenceOfElementLocated(fromAccountDrop));
        Select dropdown = new Select(driver.findElement(fromAccountDrop));
        dropdown.selectByIndex(index);
        return this;
    }

    // Select the "to" account using dropdown index
    public TransferFundsPage selectToAccount(int index) {
        wait.until(ExpectedConditions.presenceOfElementLocated(toAccountDrop));
        Select dropdown = new Select(driver.findElement(toAccountDrop));
        dropdown.selectByIndex(index);
        return this;
    }

    // Click the Transfer button
    public TransferFundsPage clickTransfer() {
        click(transferButton);
        return this;
    }

    // Get the success message heading after transfer
    public String getSuccessMessage() {
        return getText(successMessage);
    }

    // Check if transfer result is displayed
    public boolean isTransferComplete() {
        return isDisplayed(transferResult);
    }
}
