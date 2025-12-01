// src/test/java/com/automation/hooks/TestHooks.java
package com.automation.hooks;

import com.automation.driver.DriverManager;
import io.cucumber.java.*;
import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.ByteArrayInputStream;

public class TestHooks {

    @Before
    public void setUp(Scenario scenario) {
        System.out.println("Starting scenario: " + scenario.getName());
    }

    @AfterStep
    public void afterStep(Scenario scenario) {
        // Take screenshot on failure
        if (scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);

            // Attach to Cucumber report
            scenario.attach(screenshot, "image/png", "Failed Step Screenshot");

            // Attach to Allure report
            Allure.addAttachment("Failure Screenshot",
                    new ByteArrayInputStream(screenshot));
        }
    }

    @After
    public void tearDown(Scenario scenario) {
        System.out.println("Scenario " + scenario.getName() + " status: " + scenario.getStatus());

        // Take final screenshot for Allure
        if (!scenario.isFailed()) {
            byte[] screenshot = ((TakesScreenshot) DriverManager.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            Allure.addAttachment("Final Screenshot",
                    new ByteArrayInputStream(screenshot));
        }

        DriverManager.quitDriver();
    }
}