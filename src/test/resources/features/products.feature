# src/test/resources/features/products.feature
Feature: Product Management

  Background:
    Given User is logged in as "standard_user"

  Scenario: View all products
    When User views the products page
    Then User should see at least 6 products

  Scenario: Add product to cart
    When User adds first product to cart
    Then Cart badge should show "1"

  Scenario: Remove product from cart
    Given User has added a product to cart
    When User removes the product from cart
    Then Cart should be empty

  Scenario: Sort products by price low to high
    When User sorts products by "Price (low to high)"
    Then Products should be sorted by price ascending