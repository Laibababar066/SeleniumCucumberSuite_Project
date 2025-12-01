# src/test/resources/features/navigation.feature
Feature: Navigation and UI Validation

  Background:
    Given User is logged in as "standard_user"

  Scenario: Verify page titles
    Then Products page title should be "Products"

  Scenario: Verify navigation menu
    When User opens navigation menu
    Then All menu options should be visible

  Scenario: Sort products
    When User sorts products by "Price (low to high)"
    Then Products should be sorted by price ascending

    When User sorts products by "Price (high to low)"
    Then Products should be sorted by price descending

    When User sorts products by "Name (A to Z)"
    Then Products should be sorted by name ascending

  Scenario: Logout functionality
    When User logs out
    Then User should be redirected to login page