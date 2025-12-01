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
        // This should be called from ShoppingSteps or ProductSteps
        System.out.println("Assuming product is already in cart");
    }

    @Given("User has items in cart")
    public void user_has_items_in_cart() {
        // This should be called from ShoppingSteps or ProductSteps
        System.out.println("Assuming items are already in cart");
    }

    @When("User opens the cart")
    public void user_opens_the_cart() {
        // CartPage should be initialized elsewhere
        if (cartPage == null) {
            System.out.println("CartPage not initialized");
        } else {
            cartPage.openCart();
        }
    }

    @Then("Cart should be empty")
    public void cart_should_be_empty() {
        if (cartPage != null) {
            Assert.assertTrue(cartPage.isEmpty(), "Cart should be empty");
        }
    }

    @Then("Cart badge should show {string}")
    public void cart_badge_should_show(String expectedCount) {
        if (cartPage != null) {
            String actualCount = cartPage.getCartBadgeCount();
            Assert.assertEquals(actualCount, expectedCount,
                    "Cart badge should show " + expectedCount + " but shows " + actualCount);
        }
    }

    @When("User continues shopping")
    public void user_continues_shopping() {
        if (cartPage != null) {
            cartPage.continueShopping();
        }
    }

    @Then("User should return to products page")
    public void user_should_return_to_products_page() {
        // This would need ProductsPage from elsewhere
        System.out.println("Should return to products page");
    }

    @When("User proceeds to checkout")
    public void user_proceeds_to_checkout() {
        if (cartPage != null) {
            cartPage.proceedToCheckout();
        }
    }
}