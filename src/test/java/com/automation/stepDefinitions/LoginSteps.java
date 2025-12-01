// src/test/java/com/automation/stepDefinitions/LoginSteps.java
package com.automation.stepDefinitions;

import com.automation.driver.DriverManager;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;

    @Given("User is on the login page")
    public void user_is_on_login_page() {
        driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage();
    }

    @When("User enters username {string} and password {string}")
    public void user_enters_credentials(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("Clicks the login button")
    public void clicks_login_button() {
        loginPage.clickLogin();
        productsPage = new ProductsPage(driver);
    }

    @Then("User should be redirected to the homepage")
    public void user_redirected_to_homepage() {
        Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                "User was not redirected to homepage");
        DriverManager.quitDriver();
    }
}