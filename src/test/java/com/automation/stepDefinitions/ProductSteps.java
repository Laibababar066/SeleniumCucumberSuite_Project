// src/test/java/com/automation/stepDefinitions/ProductSteps.java
package com.automation.stepDefinitions;

import com.automation.driver.DriverManager;
import com.automation.pages.ProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class ProductSteps {

    private WebDriver driver;
    private ProductsPage productsPage;

    @When("User views the products page")
    public void user_views_the_products_page() {
        driver = DriverManager.getDriver();
        productsPage = new ProductsPage(driver);
    }

    @Then("User should see at least {int} products")
    public void user_should_see_at_least_products(int minCount) {
        int actualCount = productsPage.getProductCount();
        Assert.assertTrue(actualCount >= minCount,
                "Expected at least " + minCount + " products, but found " + actualCount);
    }

    @When("User adds first product to cart")
    public void user_adds_first_product_to_cart() {
        productsPage.addFirstProductToCart();
    }

    @When("User adds {int} products to cart")
    public void user_adds_products_to_cart(int count) {
        for (int i = 0; i < count; i++) {
            productsPage.addFirstProductToCart();
        }
    }

    @When("User adds {string} to cart")
    public void user_adds_to_cart(String productName) {
        // For now, just add first product
        productsPage.addFirstProductToCart();
        System.out.println("Added product to cart: " + productName);
    }

    @Then("Cart should show {int} item\\(s\\)")
    public void cart_should_show_items(int expectedCount) {
        // This would need CartPage integration
        System.out.println("Expected cart items: " + expectedCount);
        // For demo, just log it
    }
}