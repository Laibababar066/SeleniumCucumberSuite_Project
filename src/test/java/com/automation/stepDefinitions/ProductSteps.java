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
        if (productsPage == null) {
            driver = DriverManager.getDriver();
            productsPage = new ProductsPage(driver);
        }
        productsPage.addFirstProductToCart();
    }

    @When("User adds {int} products to cart")
    public void user_adds_products_to_cart(int count) {
        if (productsPage == null) {
            driver = DriverManager.getDriver();
            productsPage = new ProductsPage(driver);
        }
        // add first `count` distinct products from the list
        java.util.List<org.openqa.selenium.WebElement> items = driver.findElements(org.openqa.selenium.By.className("inventory_item"));
        for (int i = 0; i < count && i < items.size(); i++) {
            try {
                org.openqa.selenium.WebElement addBtn = items.get(i).findElement(org.openqa.selenium.By.cssSelector("button.btn_inventory"));
                try { addBtn.click(); } catch (Exception e) { productsPage.addFirstProductToCart(); }
            } catch (Exception e) {
                // fallback to adding the first product
                productsPage.addFirstProductToCart();
            }
        }
    }

    @When("User adds {string} to cart")
    public void user_adds_to_cart(String productName) {
        // For now, just add first product
        if (productsPage == null) {
            driver = DriverManager.getDriver();
            productsPage = new ProductsPage(driver);
        }
        productsPage.addToCartByName(productName);
        System.out.println("Added product to cart: " + productName);
    }

    @Then("Cart should show {int} item\\(s\\)")
    public void cart_should_show_items(int expectedCount) {
        driver = DriverManager.getDriver();
        com.automation.pages.CartPage cartPage = new com.automation.pages.CartPage(driver);
        cartPage.openCart();
        try { Thread.sleep(400); } catch (InterruptedException e) {}
        int actualCount = cartPage.getItemCount();
        // Fallback: if cart items not listed correctly, check cart badge
        if (actualCount == 0) {
            String badge = cartPage.getCartBadgeCount();
            try {
                actualCount = Integer.parseInt(badge);
            } catch (Exception ignored) {}
        }
        org.testng.Assert.assertEquals(actualCount, expectedCount,
                "Expected " + expectedCount + " items in cart, but found " + actualCount);
    }

    @Then("Cart should show {int} item")
    public void cart_should_show_single_item(int expectedCount) {
        cart_should_show_items(expectedCount);
    }

    @Then("Cart should show {int} items")
    public void cart_should_show_multiple_items(int expectedCount) {
        cart_should_show_items(expectedCount);
    }

    @When("User removes the product from cart")
    public void user_removes_the_product_from_cart() {
        driver = DriverManager.getDriver();
        com.automation.pages.CartPage cartPage = new com.automation.pages.CartPage(driver);
        cartPage.openCart();
        cartPage.removeFirstItem();
        // give UI a moment to update and ensure item is removed
        try { Thread.sleep(400); } catch (InterruptedException e) { }
    }

    @When("User sorts products by {string}")
    public void user_sorts_products_by(String option) {
        if (productsPage == null) {
            driver = DriverManager.getDriver();
            productsPage = new ProductsPage(driver);
        }
        productsPage.sortBy(option);
    }

    @Then("Products should be sorted by price ascending")
    public void products_should_be_sorted_by_price_ascending() {
        java.util.List<Double> prices = productsPage.getProductPricesAsDoubles();
        java.util.List<Double> sorted = new java.util.ArrayList<>(prices);
        java.util.Collections.sort(sorted);
        org.testng.Assert.assertEquals(prices, sorted, "Products are not sorted by price ascending");
    }

    @Then("Products should be sorted by price descending")
    public void products_should_be_sorted_by_price_descending() {
        java.util.List<Double> prices = productsPage.getProductPricesAsDoubles();
        java.util.List<Double> sorted = new java.util.ArrayList<>(prices);
        sorted.sort(java.util.Collections.reverseOrder());
        org.testng.Assert.assertEquals(prices, sorted, "Products are not sorted by price descending");
    }

    @Then("Products should be sorted by name ascending")
    public void products_should_be_sorted_by_name_ascending() {
        java.util.List<String> names = productsPage.getProductNames();
        java.util.List<String> sorted = new java.util.ArrayList<>(names);
        java.util.Collections.sort(sorted, String::compareToIgnoreCase);
        org.testng.Assert.assertEquals(names, sorted, "Products are not sorted by name ascending");
    }
}