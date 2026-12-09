# SauceDemo BDD Test Automation Framework

![Selenium BDD CI](https://github.com)

An end-to-end UI test automation framework built from scratch using **Java**, **Selenium WebDriver 4**, **Cucumber (BDD)**, and **TestNG**, structured with the **Page Object Model (POM)** design pattern.

## Tech Stack
* **Language:** Java 17+
* **Browser Automation:** Selenium WebDriver (`4.27.0`)
* **BDD Framework:** Cucumber (`7.20.1`)
* **Test Runner & Assertions:** TestNG (`7.10.2`)
* **Build & Dependency Management:** Apache Maven (`maven-surefire-plugin`)
* **CI/CD:** GitHub Actions (Headless Chrome on Ubuntu)

## Framework Architecture
```text
saucedemo-bdd-automation
├── .github/workflows
│   └── maven.yml           # GitHub Actions CI workflow for automated test execution
├── src/test/java
│   ├── pages               # Page Object classes (LoginPage, ProductsPage, CartPage, CheckoutPage)
│   ├── runners             # TestNG Cucumber runner (TestRunner.java)
│   ├── stepdefinitions     # Gherkin step implementations & lifecycle hooks (Hooks.java)
│   └── utils               # Centralized WebDriver lifecycle manager (DriverManager.java)
├── src/test/resources
│   └── features            # Plain-English Gherkin scenarios (login.feature, checkout.feature)
├── pom.xml                 # Maven dependencies and Surefire configuration
└── testng.xml              # TestNG suite execution configuration
```

## Key Features
* **Page Object Model (POM):** Encapsulates `By` locators and page actions inside dedicated classes for clean maintenance.
* **Dynamic Synchronization:** Uses explicit `WebDriverWait` (`ExpectedConditions`) instead of static sleeps to prevent flaky failures.
* **Shared WebDriver Management:** Centralized `DriverManager` manages browser setup and teardown cleanly across multiple step definition classes, automatically switching to `--headless=new` in CI environments.
* **Automatic Failure Screenshots:** Cucumber `@After` hook automatically captures and embeds PNG screenshots into the HTML report whenever a scenario fails.
* **Automated HTML Reporting & CI Artifacts:** Generates a standalone execution report at `target/cucumber-report.html` and uploads it as a downloadable artifact on every GitHub Actions run.

## Covered Test Scenarios
1. **Valid Login (`login.feature`):** Verifies `standard_user` authentication and redirection to the Products inventory page.
2. **Locked-Out User Validation (`login.feature`):** Verifies proper error banner feedback for `locked_out_user`.
3. **End-to-End Purchase Flow (`checkout.feature`):** Logs in, adds *Sauce Labs Backpack* to the cart, verifies cart contents, completes shipping details, and validates order confirmation.

## How to Run Locally
1. **Clone the repository:**
   ```bash
   git clone https://github.com/taziz-qa/saucedemo-bdd-automation.git
   cd saucedemo-bdd-automation
   ```
2. **Execute the test suite via Maven:**
   ```bash
   mvn test
   ```
3. **View the HTML Execution Report:**
   Open `target/cucumber-report.html` in any web browser after execution.