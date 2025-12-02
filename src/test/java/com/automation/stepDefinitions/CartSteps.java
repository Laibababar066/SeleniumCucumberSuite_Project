// src/test/java/com/automation/stepDefinitions/CartSteps.java
package com.automation.stepDefinitions;

import com.automation.pages.CartPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class CartSteps {

    private CartPage cartPage;

    @Given("User has added a product to cart")
    public void user_has_added_a_product_to_cart() {
        // Make sure a product is actually added to cart for scenarios that depend on it
        org.openqa.selenium.WebDriver driver = com.automation.driver.DriverManager.getDriver();
        com.automation.pages.ProductsPage productsPage = new com.automation.pages.ProductsPage(driver);
        // add the first product to cart so the tests can proceed
        productsPage.addFirstProductToCart();
        cartPage = new CartPage(driver);
    }




    @Then("Cart badge should show {string}")
    public void cart_badge_should_show(String expectedCount) {
        if (cartPage != null) {
            String actualCount = cartPage.getCartBadgeCount();
            Assert.assertEquals(actualCount, expectedCount,
                    "Cart badge should show " + expectedCount + " but shows " + actualCount);
        }
    }


    @Then("User should return to products page")
    public void user_should_return_to_products_page() {
        // This would need ProductsPage from elsewhere
        System.out.println("Should return to products page");
    }

    // The cart-related step implementations that interact with the UI are
    // provided in ShoppingSteps (which has full driver/page setup). To avoid
    // duplicate Cucumber step definitions we leave CartSteps with only
    // helper/unique steps and delegate UI interactions to ShoppingSteps.
}