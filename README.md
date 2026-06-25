# ParaBank Test Automation Framework

Selenium WebDriver automation framework for the [ParaBank](https://parabank.parasoft.com/parabank/) demo banking application — built using **Page Object Model (POM)**, **TestNG**, **Maven**, and **Java**.

## Tech Stack

| Component          | Technology                          |
|--------------------|-------------------------------------|
| Language           | Java 11                             |
| Automation Tool    | Selenium WebDriver 4.x              |
| Test Framework     | TestNG 7.x                          |
| Build Tool         | Maven                               |
| Design Pattern     | Page Object Model (POM)             |
| Driver Management  | WebDriverManager (auto-download)    |
| Browser            | Chrome (configurable)               |

## Project Structure

```
parabank-automation/
├── pom.xml                                    # Maven dependencies & plugins
├── src/
│   ├── main/java/com/parabank/pages/          # Page Object classes
│   │   ├── BasePage.java                      # Common methods (click, type, wait)
│   │   ├── LoginPage.java                     # Login page actions & locators
│   │   ├── AccountsOverviewPage.java          # Accounts page actions
│   │   ├── TransferFundsPage.java             # Fund transfer actions
│   │   └── RegisterPage.java                  # Registration form actions
│   └── test/
│       ├── java/com/parabank/tests/           # Test classes
│       │   ├── BaseTest.java                  # WebDriver setup & teardown
│       │   ├── LoginTest.java                 # Login test cases
│       │   ├── AccountsTest.java              # Account overview tests
│       │   └── TransferFundsTest.java         # Fund transfer tests
│       └── resources/
│           └── testng.xml                     # TestNG suite configuration
```

## Test Coverage

| Module          | Test Cases | Scenarios Covered                                      |
|-----------------|------------|--------------------------------------------------------|
| Login           | 4          | Valid login, invalid login, empty fields, logout       |
| Accounts        | 3          | Accounts displayed, page heading, account details      |
| Transfer Funds  | 2          | Valid transfer, page navigation                        |

## How to Run

### Prerequisites
- Java 11+ installed
- Maven installed
- Chrome browser installed

### Run all tests
```bash
mvn clean test
```

### Run a specific test class
```bash
mvn test -Dtest=LoginTest
```

### Run via TestNG XML
```bash
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

## Design Decisions

- **Page Object Model**: Each page has its own class with locators and action methods — keeps tests readable and maintenance low.
- **BasePage inheritance**: Common actions (click, type, wait) are in BasePage — all page objects extend it to avoid duplication.
- **Explicit waits**: Used `WebDriverWait` with `ExpectedConditions` instead of implicit waits for reliable element interaction.
- **WebDriverManager**: Auto-downloads the correct ChromeDriver version — no manual driver setup needed.
- **Test isolation**: `@BeforeMethod` / `@AfterMethod` create and destroy the browser per test — no state leaks between tests.

## Author

**Pulkit Kansal** — Quality Analyst | BFSI Domain  
[LinkedIn](https://linkedin.com/in/pulkitkansal) | [GitHub](https://github.com/PulkitKansal)
