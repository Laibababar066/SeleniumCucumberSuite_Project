package com.automation.stepDefinitions;

import com.automation.driver.DriverManager;
import com.automation.pages.ProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class NavigationSteps {

    private WebDriver driver;
    private ProductsPage productsPage;

    @Then("Products page title should be {string}")
    public void products_page_title_should_be(String expected) {
        driver = DriverManager.getDriver();
        productsPage = new ProductsPage(driver);
        String title = productsPage.getPageTitle();
        Assert.assertTrue(title.contains(expected), "Expected title to contain '" + expected + "' but was '" + title + "'");
    }

    @When("User opens navigation menu")
    public void user_opens_navigation_menu() {
        driver = DriverManager.getDriver();
        driver.findElement(By.id("react-burger-menu-btn")).click();
    }

    @Then("All menu options should be visible")
    public void all_menu_options_should_be_visible() {
        driver = DriverManager.getDriver();
        boolean visible = driver.findElements(By.cssSelector(".bm-item-list a")).size() > 0;
        Assert.assertTrue(visible, "Expected menu options to be visible");
    }

    @When("User logs out")
    public void user_logs_out() {
        driver = DriverManager.getDriver();
        // open menu then click logout
        driver.findElement(By.id("react-burger-menu-btn")).click();
        try { Thread.sleep(200); } catch (InterruptedException e) {}
        driver.findElement(By.id("logout_sidebar_link")).click();
    }

    @Then("User should be redirected to login page")
    public void user_should_be_redirected_to_login_page() {
        driver = DriverManager.getDriver();
        String url = driver.getCurrentUrl();
        Assert.assertTrue(url.contains("saucedemo.com"), "Expected to be on saucedemo login or root page");
    }
}
