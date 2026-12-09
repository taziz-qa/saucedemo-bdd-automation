package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.CartPage;
import pages.CheckoutPage;
import pages.ProductsPage;
import utils.DriverManager;

public class CheckoutSteps {
    WebDriver driver = DriverManager.getDriver();
    ProductsPage productsPage = new ProductsPage(driver);
    CartPage cartPage = new CartPage(driver);
    CheckoutPage checkoutPage = new CheckoutPage(driver);

    @When("the user adds the Sauce Labs Backpack to the cart")
    public void the_user_adds_the_sauce_labs_backpack_to_the_cart() {
        productsPage.addBackpackToCart();
        Assert.assertEquals(productsPage.getCartCount(), "1", "Cart badge count should be 1!");
    }

    @And("the user proceeds to checkout from the cart")
    public void the_user_proceeds_to_checkout_from_the_cart() {
        productsPage.goToCart();
        Assert.assertEquals(cartPage.getCartItemName(), "Sauce Labs Backpack", "Backpack not found in cart!");
        cartPage.clickCheckout();
    }

    @And("the user completes checkout with first name {string}, last name {string}, and zip {string}")
    public void the_user_completes_checkout(String firstName, String lastName, String zipCode) {
        checkoutPage.enterShippingDetails(firstName, lastName, zipCode);
        checkoutPage.clickFinish();
    }

    @Then("the user should see the order confirmation message {string}")
    public void the_user_should_see_the_order_confirmation_message(String expectedConfirmation) {
        Assert.assertEquals(checkoutPage.getConfirmationMessage(), expectedConfirmation,
                "Order confirmation message did not match!");
    }
}