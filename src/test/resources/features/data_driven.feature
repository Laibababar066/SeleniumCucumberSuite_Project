# src/test/resources/features/data_driven.feature
Feature: Data Driven Tests

  Scenario Outline: Login with multiple data sources
    Given User is on the login page
    When User logs in with username "<username>" and password "<password>"
    Then Login result should be "<expected_result>"

    Examples: Excel Data
      | username                  | password      | expected_result |
      | standard_user             | secret_sauce  | success         |
      | locked_out_user           | secret_sauce  | error           |

    Examples: Database Data
      | username                  | password      | expected_result |
      | standard_user             | secret_sauce  | success         |
      | problem_user              | secret_sauce  | success         |

    Examples: Invalid Data
      | username                  | password      | expected_result |
      | invalid_user              | wrong_pass    | error           |
      |                           | secret_sauce  | error           |
      | standard_user             |               | error           |