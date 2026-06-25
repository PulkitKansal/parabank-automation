package com.parabank.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/**
 * BaseTest — sets up and tears down the WebDriver for every test method.
 * 
 * @BeforeMethod runs BEFORE each test → opens a fresh browser
 * @AfterMethod runs AFTER each test → closes the browser
 * 
 * This ensures test isolation — each test starts with a clean browser state.
 */
public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // WebDriverManager auto-downloads the matching ChromeDriver
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        // Uncomment below line for headless execution (no browser UI)
        // options.addArguments("--headless");

        driver = new ChromeDriver(options);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
