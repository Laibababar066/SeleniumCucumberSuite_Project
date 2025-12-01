# src/test/resources/features/form_validation.feature
Feature: Form Validation

  Scenario: Login form validation
    Given User is on the login page
    When User tries to login with empty credentials
    Then User should see error message "Epic sadface: Username is required"

  Scenario: Login with locked out user
    Given User is on the login page
    When User tries to login with username "locked_out_user"
    Then User should see error message "Epic sadface: Sorry, this user has been locked out."