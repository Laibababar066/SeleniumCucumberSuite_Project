# src/test/resources/features/cart.feature
Feature: Shopping Cart

  Background:
    Given User is logged in as "standard_user"

  Scenario: View empty cart
    When User opens the cart
    Then Cart should be empty

  Scenario: Add multiple products to cart
    When User adds 3 products to cart
    Then Cart badge should show "3"

  Scenario: Continue shopping from cart
    Given User has items in cart
    When User continues shopping
    Then User should return to products page

  Scenario: Checkout from cart
    Given User has items in cart
    When User proceeds to checkout
    Then User should see checkout information form