package com.parabank.tests;

import com.parabank.pages.AccountsOverviewPage;
import com.parabank.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * LoginTest — validates login functionality on ParaBank.
 * 
 * Test cases cover:
 * - Successful login with valid credentials
 * - Failed login with invalid credentials
 * - Empty field validation
 * - Logout functionality
 * 
 * NOTE: ParaBank uses "john" / "demo" as default test credentials.
 * If these don't work, register a new user first via the Register page.
 */
public class LoginTest extends BaseTest {

    @Test(priority = 1, description = "Verify successful login with valid credentials")
    public void testValidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        AccountsOverviewPage accountsPage = loginPage.login("john", "demo");

        Assert.assertTrue(accountsPage.isPageLoaded(),
                "Accounts Overview page should load after valid login");
        Assert.assertEquals(accountsPage.getHeadingText(), "Accounts Overview",
                "Page heading should be 'Accounts Overview'");
    }

    @Test(priority = 2, description = "Verify error message on invalid login")
    public void testInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        loginPage.loginExpectingError("invalidUser", "wrongPassword");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should appear for invalid credentials");
    }

    @Test(priority = 3, description = "Verify error on empty username and password")
    public void testEmptyCredentials() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        loginPage.loginExpectingError("", "");

        Assert.assertTrue(loginPage.isErrorDisplayed(),
                "Error message should appear for empty credentials");
    }

    @Test(priority = 4, description = "Verify user can logout successfully")
    public void testLogout() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open();

        AccountsOverviewPage accountsPage = loginPage.login("john", "demo");
        Assert.assertTrue(accountsPage.isPageLoaded(), "Should be logged in");

        LoginPage returnedLoginPage = accountsPage.logout();
        String pageTitle = returnedLoginPage.getPageTitle();

        Assert.assertTrue(pageTitle.contains("ParaBank"),
                "Should return to ParaBank home page after logout");
    }
}
