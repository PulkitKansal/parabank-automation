package com.parabank.tests;

import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.LoginPage;
import com.parabank.pages.TransferFundsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * TransferFundsTest — validates the fund transfer workflow.
 * 
 * This is a critical banking scenario — transferring money between accounts.
 * Tests cover positive flow (valid transfer) and basic validation.
 * Demonstrates dropdown handling using Selenium's Select class.
 */
public class TransferFundsTest extends BaseTest {

    private AccountsOverviewPage loginAndNavigate() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        return loginPage.login("john", "demo");
    }

    @Test(priority = 1, description = "Verify successful fund transfer between accounts")
    public void testValidTransfer() {
        AccountsOverviewPage accountsPage = loginAndNavigate();

        // Navigate to Transfer Funds page
        TransferFundsPage transferPage = accountsPage.goToTransferFunds();

        // Enter amount and select accounts
        transferPage.enterAmount("100")
                    .selectFromAccount(0)
                    .selectToAccount(0)
                    .clickTransfer();

        // Verify transfer success
        String message = transferPage.getSuccessMessage();
        Assert.assertTrue(
                message.contains("Transfer") || message.contains("Complete"),
                "Success message should confirm the transfer");
    }

    @Test(priority = 2, description = "Verify navigation to transfer funds page")
    public void testTransferPageNavigation() {
        AccountsOverviewPage accountsPage = loginAndNavigate();

        accountsPage.goToTransferFunds();

        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("transfer"),
                "URL should contain 'transfer' after navigation");
    }
}
