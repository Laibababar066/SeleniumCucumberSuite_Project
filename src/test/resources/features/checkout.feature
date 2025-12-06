# src/test/resources/features/checkout.feature
Feature: Checkout Process

  Background:
    Given User is logged in as "standard_user"
    And User has added a product to cart

  Scenario: Complete checkout with valid information
    When User proceeds to checkout with:
      | First Name | John |
      | Last Name  | Doe  |
      | Zip Code   | 12345|
    And User completes purchase
    Then Order should be successful

  @Skip
  Scenario: Checkout with empty information
    When User proceeds to checkout with empty fields
    Then User should see error message "Error: First Name is required"

  Scenario: Cancel checkout
    When User cancels checkout
    Then User should return to cart page