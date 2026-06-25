package com.parabank.tests;

import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * AccountsTest — validates account overview page after login.
 * 
 * Tests verify:
 * - Accounts table is displayed with at least one account
 * - Account details are accessible
 * - Navigation to other sections works
 */
public class AccountsTest extends BaseTest {

    private AccountsOverviewPage loginAndNavigate() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();
        return loginPage.login("john", "demo");
    }

    @Test(priority = 1, description = "Verify accounts overview page displays accounts")
    public void testAccountsDisplayed() {
        AccountsOverviewPage accountsPage = loginAndNavigate();

        Assert.assertTrue(accountsPage.isPageLoaded(),
                "Accounts page should load successfully");
        Assert.assertTrue(accountsPage.getAccountCount() > 0,
                "At least one account should be displayed");
    }

    @Test(priority = 2, description = "Verify page heading is correct")
    public void testPageHeading() {
        AccountsOverviewPage accountsPage = loginAndNavigate();

        Assert.assertEquals(accountsPage.getHeadingText(), "Accounts Overview",
                "Heading should say 'Accounts Overview'");
    }

    @Test(priority = 3, description = "Verify clicking an account opens account details")
    public void testClickAccount() {
        AccountsOverviewPage accountsPage = loginAndNavigate();

        accountsPage.clickFirstAccount();

        // After clicking, the URL should change to account details
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("activity"),
                "Clicking account should navigate to account activity page");
    }
}
