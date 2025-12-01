# src/test/resources/features/smoke_test.feature
Feature: Smoke Test

  Scenario: Basic login test
    Given User is on the login page
    When User logs in with username "standard_user" and password "secret_sauce"
    Then User should be redirected to the homepage