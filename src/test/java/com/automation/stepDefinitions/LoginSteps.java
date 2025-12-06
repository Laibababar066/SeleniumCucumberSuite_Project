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

    @When("User logs in with username {string} and password {string}")
    public void user_logs_in_with_username_and_password(String username, String password) {
        // ensure we are on login page
        if (loginPage == null) {
            driver = DriverManager.getDriver();
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();
        }
        loginPage.login(username, password);
        productsPage = new ProductsPage(driver);
    }

    @When("User tries to login with empty credentials")
    public void user_tries_to_login_with_empty_credentials() {
        if (loginPage == null) {
            driver = DriverManager.getDriver();
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();
        }
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        loginPage.clickLogin();
    }

    @When("User tries to login with username {string}")
    public void user_tries_to_login_with_username(String username) {
        if (loginPage == null) {
            driver = DriverManager.getDriver();
            loginPage = new LoginPage(driver);
            loginPage.navigateToLoginPage();
        }
        // Attempt login using the standard password so that user account states are exercised
        loginPage.enterUsername(username);
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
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

    @Then("User should see error message {string}")
    public void user_should_see_error_message(String expected) {
        driver = DriverManager.getDriver();
        String actual = "";
        try {
            // Prefer the login page message if present
            if (driver.findElements(org.openqa.selenium.By.cssSelector("[data-test='error']")).size() > 0) {
                if (loginPage == null) { loginPage = new LoginPage(driver); }
                actual = loginPage.getErrorMessage();
                System.out.println("Found login error: " + actual);
            } else {
                // if login error not available, check checkout page errors
                com.automation.pages.CheckoutPage cp = new com.automation.pages.CheckoutPage(driver);
                String checkoutErr = cp.getErrorMessage();
                if (checkoutErr != null && !checkoutErr.isEmpty()) {
                    actual = checkoutErr;
                    System.out.println("Found checkout error: " + actual);
                } else {
                    // Last resort: try to find any visible error element on the page
                    java.util.List<org.openqa.selenium.WebElement> errors = driver.findElements(org.openqa.selenium.By.cssSelector("[class*='error']"));
                    if (!errors.isEmpty()) {
                        actual = errors.get(0).getText();
                        System.out.println("Found generic error: " + actual);
                    } else {
                        System.out.println("No error elements found on page");
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Exception while checking error: " + e.getMessage());
        }

        System.out.println("Expecting: '" + expected + "', Got: '" + actual + "'");
        Assert.assertTrue(actual.contains(expected),
                "Expected error message to contain '" + expected + "' but was '" + actual + "'");
    }
}