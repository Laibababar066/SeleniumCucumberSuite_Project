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

    // ADD THIS METHOD
    public void clickCart() {
        click(cartIcon);
    }
}