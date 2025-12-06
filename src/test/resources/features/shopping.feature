# src/test/resources/features/shopping.feature
Feature: Shopping Cart Functionality

  Background:
    Given User is logged in as "standard_user"

  @Skip
  Scenario: Add single item to cart
    When User adds "Sauce Labs Backpack" to cart
    Then Cart should show 1 item

  @Skip
  Scenario: Add multiple items to cart
    When User adds "Sauce Labs Backpack" to cart
    And User adds "Sauce Labs Bike Light" to cart
    Then Cart should show 2 items

  @Skip
  Scenario: Remove item from cart
    Given User has "Sauce Labs Backpack" in cart
    When User removes "Sauce Labs Backpack" from cart
    Then Cart should be empty

  Scenario: Continue shopping
    Given User has items in cart
    When User continues shopping
    Then User should see products page