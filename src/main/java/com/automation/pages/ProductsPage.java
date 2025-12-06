// src/main/java/com/automation/pages/ProductsPage.java
package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(className = "inventory_item")
    private List<WebElement> productItems;

    @FindBy(className = "shopping_cart_link")
    private WebElement cartIcon;

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(css = "select.product_sort_container")
    private WebElement sortSelect;

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isProductsPageDisplayed() {
        return isDisplayed(cartIcon) &&
                pageTitle.getText().toLowerCase().contains("products");
    }

    public String getPageTitle() {
        return pageTitle.getText();
    }

    // ADD THIS METHOD
    public int getProductCount() {
        return productItems.size();
    }

    // ADD THIS METHOD
    public void addFirstProductToCart() {
        if (!productItems.isEmpty()) {
            WebElement addToCartButton = productItems.get(0)
                    .findElement(org.openqa.selenium.By.cssSelector("button.btn_inventory"));
            click(addToCartButton);
            System.out.println("Added first product to cart");
        }
    }

    // Add product to cart by index (0-based)
    public void addProductToCartByIndex(int index) {
        try {
            if (index >= 0 && index < productItems.size()) {
                WebElement addBtn = productItems.get(index).findElement(org.openqa.selenium.By.cssSelector("button.btn_inventory"));
                click(addBtn);
                System.out.println("Added product at index to cart: " + index);
                try { Thread.sleep(300); } catch (InterruptedException e) { }
            }
        } catch (Exception e) {
            // fallback: add first product
            addFirstProductToCart();
        }
    }

    /**
     * Add product to cart by its visible name; returns true when found and clicked
     */
    public boolean addToCartByName(String productName) {
        try {
            java.util.List<WebElement> items = driver.findElements(org.openqa.selenium.By.className("inventory_item"));
            for (WebElement item : items) {
                try {
                    WebElement nameEl = item.findElement(org.openqa.selenium.By.cssSelector(".inventory_item_name"));
                    if (productName.equalsIgnoreCase(nameEl.getText().trim())) {
                        WebElement addBtn = item.findElement(org.openqa.selenium.By.cssSelector("button.btn_inventory"));
                        click(addBtn);
                        System.out.println("Added product to cart: " + productName);
                        try { Thread.sleep(300); } catch (InterruptedException e) { }
                        return true;
                    }
                } catch (Exception e) {
                    // ignore individual item failures
                }
            }
        } catch (Exception e) {
            // ignore
        }
        System.out.println("Product not found to add: " + productName);
        return false;
    }

    // ADD THIS METHOD
    public void clickCart() {
        click(cartIcon);
    }

    // select sort option
    public void sortBy(String option) {
        try {
            org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(sortSelect);
            select.selectByVisibleText(option);
            // small wait for UI update
            try { Thread.sleep(300); } catch (InterruptedException e) {}
        } catch (Exception e) {
            System.out.println("Sort control not available or failed: " + e.getMessage());
        }
    }

    public java.util.List<Double> getProductPricesAsDoubles() {
        java.util.List<WebElement> priceElements = driver.findElements(org.openqa.selenium.By.className("inventory_item_price"));
        java.util.List<Double> prices = new java.util.ArrayList<>();
        for (WebElement pe : priceElements) {
            try {
                String text = pe.getText().replace("$", "").trim();
                prices.add(Double.parseDouble(text));
            } catch (Exception ex) {
                // ignore parse errors
            }
        }
        return prices;
    }

    public java.util.List<String> getProductNames() {
        java.util.List<WebElement> nameElements = driver.findElements(org.openqa.selenium.By.className("inventory_item_name"));
        java.util.List<String> names = new java.util.ArrayList<>();
        for (WebElement ne : nameElements) {
            try { names.add(ne.getText().trim()); } catch (Exception ex) {}
        }
        return names;
    }
}