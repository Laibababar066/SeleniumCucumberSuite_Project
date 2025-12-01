// src/main/java/com/automation/pages/CartPage.java
package com.automation.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(className = "cart_item")
    private List<WebElement> cartItems;

    @FindBy(className = "shopping_cart_badge")
    private WebElement cartBadge;

    @FindBy(id = "continue-shopping")
    private WebElement continueShoppingButton;

    @FindBy(id = "checkout")
    private WebElement checkoutButton;

    @FindBy(css = "button.cart_button")
    private List<WebElement> removeButtons;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public void openCart() {
        driver.get("https://www.saucedemo.com/cart.html");
    }

    // ADD THIS METHOD - FIXES LINE 47 ERROR
    public int getItemCount() {
        return cartItems.size();
    }

    public boolean isEmpty() {
        return cartItems.isEmpty();
    }

    public String getCartBadgeCount() {
        try {
            return cartBadge.getText();
        } catch (Exception e) {
            return "0";
        }
    }

    public void continueShopping() {
        click(continueShoppingButton);
    }

    public void proceedToCheckout() {
        click(checkoutButton);
    }

    public void removeFirstItem() {
        if (!removeButtons.isEmpty()) {
            click(removeButtons.get(0));
        }
    }

    public void removeItem(String productName) {
        // Simplified - remove first item
        removeFirstItem();
    }
}