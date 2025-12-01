// src/test/java/com/automation/stepDefinitions/ShoppingSteps.java
package com.automation.stepDefinitions;

import com.automation.driver.DriverManager;
import com.automation.pages.CartPage;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ShoppingSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;
    private CartPage cartPage;

    @Given("User is logged in as {string}")
    public void user_is_logged_in_as(String username) {
        driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage();
        loginPage.login(username, "secret_sauce");
        productsPage = new ProductsPage(driver);
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Login failed for user: " + username);
    }

    @When("User adds {string} to cart")
    public void user_adds_to_cart(String productName) {
        productsPage.addFirstProductToCart();
        System.out.println("Added product to cart: " + productName);
    }

    @Then("Cart should show {int} item\\(s\\)")
    public void cart_should_show_items(int expectedCount) {
        cartPage = new CartPage(driver);
        cartPage.openCart();
        int actualCount = cartPage.getItemCount();
        Assert.assertEquals(actualCount, expectedCount,
                "Expected " + expectedCount + " items in cart, but found " + actualCount);
    }

    @Given("User has {string} in cart")
    public void user_has_in_cart(String productName) {
        user_adds_to_cart(productName);
    }

    @When("User removes {string} from cart")
    public void user_removes_from_cart(String productName) {
        cartPage = new CartPage(driver);
        cartPage.openCart();
        cartPage.removeFirstItem();
    }

    @Then("Cart should be empty")
    public void cart_should_be_empty() {
        cartPage = new CartPage(driver);
        cartPage.openCart();
        Assert.assertTrue(cartPage.isEmpty(), "Cart should be empty");
    }

    @Given("User has items in cart")
    public void user_has_items_in_cart() {
        // Add multiple items
        productsPage.addFirstProductToCart();
        // Wait a moment
        try { Thread.sleep(500); } catch (InterruptedException e) {}
    }

    @When("User continues shopping")
    public void user_continues_shopping() {
        cartPage = new CartPage(driver);
        cartPage.continueShopping();
    }

    @Then("User should see products page")
    public void user_should_see_products_page() {
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "Should be on products page");
    }

    @When("User opens the cart")
    public void user_opens_the_cart() {
        cartPage = new CartPage(driver);
        cartPage.openCart();
    }

    @And("User proceeds to checkout")
    public void user_proceeds_to_checkout() {
        cartPage.proceedToCheckout();
    }

    @Then("User should see checkout information form")
    public void user_should_see_checkout_information_form() {
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("checkout"),
                "Should be on checkout page. Current URL: " + currentUrl);
    }
}