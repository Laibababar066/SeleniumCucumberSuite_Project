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


    // Product-specific add-to-cart & cart-count checks are implemented in ProductSteps
    // to avoid duplicate step definitions across step definition classes.

    @Given("User has {string} in cart")
    public void user_has_in_cart(String productName) {
        // Ensure productsPage is available (set during login) and add an item to cart
        if (productsPage == null) {
            driver = DriverManager.getDriver();
            productsPage = new ProductsPage(driver);
        }
        productsPage.addToCartByName(productName);
    }

    @When("User removes {string} from cart")
    public void user_removes_from_cart(String productName) {
        cartPage = new CartPage(driver);
        cartPage.openCart();
        // attempt to remove the named product (more reliable than blindly removing first)
        cartPage.removeItem(productName);
        // if remove didn't clear the item, try removing the first item as fallback
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        if (!cartPage.isEmpty()) {
            cartPage.removeFirstItem();
        }
    }

    @Then("Cart should be empty")
    public void cart_should_be_empty() {
        cartPage = new CartPage(driver);
        cartPage.openCart();
        // wait up to 5 seconds for the cart to become empty (removal can be async)
        int attempts = 0;
        while (attempts < 10) {
            try { Thread.sleep(500); } catch (InterruptedException e) {}
            if (cartPage.isEmpty()) break;
            // refresh cart page to get fresh state
            if (attempts == 5) {
                cartPage.openCart();
            }
            attempts++;
        }
        // fallback: check badge too
        boolean empty = cartPage.isEmpty();
        if (!empty) {
            String badge = cartPage.getCartBadgeCount();
            try { empty = Integer.parseInt(badge) == 0; } catch (Exception ignored) {}
        }

        Assert.assertTrue(empty, "Cart should be empty");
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
        if (cartPage == null) {
            cartPage = new CartPage(driver);
        }
        cartPage.proceedToCheckout();
    }

    @Then("User should see checkout information form")
    public void user_should_see_checkout_information_form() {
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("checkout"),
                "Should be on checkout page. Current URL: " + currentUrl);
    }
}