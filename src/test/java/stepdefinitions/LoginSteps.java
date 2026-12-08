package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import pages.LoginPage;
import pages.ProductsPage;

public class LoginSteps {
    WebDriver driver;
    LoginPage loginPage;
    ProductsPage productsPage;

    @Given("the user is on the SauceDemo login page")
    public void the_user_is_on_the_sauce_demo_login_page() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://saucedemo.com");
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
    }

    @When("the user logs in with username {string} and password {string}")
    public void the_user_logs_in_with_username_and_password(String username, String password) {
        loginPage.loginAs(username, password);
    }

    @Then("the user should be redirected to the products page")
    public void the_user_should_be_redirected_to_the_products_page() {
        Assert.assertTrue(productsPage.isAtProductsPage(), "User was not redirected to the Products page!");
    }

    @Then("the user should see an error message containing {string}")
    public void the_user_should_see_an_error_message_containing(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertTrue(actualMessage.contains(expectedMessage),
                "Expected error message to contain: " + expectedMessage + " but got: " + actualMessage);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}