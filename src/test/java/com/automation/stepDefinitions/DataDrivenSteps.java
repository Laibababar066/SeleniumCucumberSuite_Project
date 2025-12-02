// src/test/java/com/automation/stepDefinitions/DataDrivenSteps.java
package com.automation.stepDefinitions;

import com.automation.driver.DriverManager;
import com.automation.pages.LoginPage;
import com.automation.pages.ProductsPage;
import com.automation.utils.DBConnection;
import com.automation.utils.ExcelReader;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import java.util.List;
import java.util.Map;

public class DataDrivenSteps {

    private WebDriver driver;
    private LoginPage loginPage;
    private ProductsPage productsPage;

    @Then("Login result should be {string}")
    public void login_result_should_be(String expectedResult) {
        // Use the thread-local driver — previous steps may have used a different step class instance
        if (expectedResult.equals("success")) {
            if (driver == null) {
                driver = DriverManager.getDriver();
            }
            productsPage = new ProductsPage(driver);
            Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                    "Login should have succeeded");
        } else {
            if (driver == null) {
                driver = DriverManager.getDriver();
            }
            if (loginPage == null) {
                loginPage = new LoginPage(driver);
            }
            String error = loginPage.getErrorMessage();
            Assert.assertFalse(error.isEmpty(), "Error message should be displayed");
        }
    }

    @When("User logs in with database credentials for {string}")
    public void user_logs_in_with_database_credentials_for(String username) {
        driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage();

        // CORRECTED: Changed from getUserPassword() to getPasswordByUsername()
        String password = DBConnection.getPasswordByUsername(username);

        if (password == null) {
            Assert.fail("User '" + username + "' not found in database");
        }

        System.out.println("Testing database user: " + username + "/" + password);
        loginPage.login(username, password);
    }

    @When("User logs in with all excel test data")
    public void user_logs_in_with_all_excel_test_data() {
        driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.navigateToLoginPage();

        String filePath = "src/main/resources/testdata/testdata.xlsx";
        String sheetName = "LoginData";

        List<Map<String, String>> testData = ExcelReader.readTestData(filePath, sheetName);

        System.out.println("Found " + testData.size() + " test cases in Excel");

        for (Map<String, String> data : testData) {
            String username = data.get("username");
            String password = data.get("password");
            String expectedResult = data.getOrDefault("expected_result", "success");

            System.out.println("Testing Excel data: " + username + "/" + password);

            // Refresh page for each test
            driver.get("https://www.saucedemo.com");
            loginPage.enterUsername(username);
            loginPage.enterPassword(password);
            loginPage.clickLogin();

            // Wait a moment
            try { Thread.sleep(1000); } catch (InterruptedException e) {}

            // Validate based on expected result
            if ("locked_out".equals(expectedResult)) {
                String error = loginPage.getErrorMessage();
                Assert.assertFalse(error.isEmpty(),
                        "Locked user should see error message: " + username);
                System.out.println("✓ Locked user test passed: " + username);
            } else if ("success".equals(expectedResult)) {
                productsPage = new ProductsPage(driver);
                Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                        "Login should succeed for: " + username);
                System.out.println("✓ Success test passed: " + username);
            }
        }
    }

    @When("User tests login with database users")
    public void user_tests_login_with_database_users() {
        driver = DriverManager.getDriver();
        loginPage = new LoginPage(driver);

        // Test with database users
        String[] users = {"standard_user", "locked_out_user", "problem_user"};

        for (String username : users) {
            System.out.println("Testing database user: " + username);

            driver.get("https://www.saucedemo.com");

            // CORRECTED: Changed from getUserPassword() to getPasswordByUsername()
            String password = DBConnection.getPasswordByUsername(username);

            if (password != null) {
                loginPage.login(username, password);

                // Wait for page to load
                try { Thread.sleep(1500); } catch (InterruptedException e) {}

                if (DBConnection.isUserLocked(username)) {
                    String error = loginPage.getErrorMessage();
                    Assert.assertFalse(error.isEmpty(),
                            "Locked user should see error: " + username);
                    System.out.println("✓ Locked user handled correctly: " + username);
                } else {
                    productsPage = new ProductsPage(driver);
                    Assert.assertTrue(productsPage.isProductsPageDisplayed(),
                            "Active user should login: " + username);
                    System.out.println("✓ Active user logged in: " + username);
                }
            } else {
                System.out.println("✗ User not found in database: " + username);
            }
        }
    }

    @When("User tests data from multiple sources")
    public void user_tests_data_from_multiple_sources() {
        System.out.println("=== Testing from Multiple Data Sources ===");

        // 1. Test Excel data
        user_logs_in_with_all_excel_test_data();

        // 2. Test Database data
        user_tests_login_with_database_users();

        System.out.println("=== All data source tests completed ===");
    }
}