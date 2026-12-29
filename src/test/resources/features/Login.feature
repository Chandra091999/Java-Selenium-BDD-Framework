@login
Feature: Swag Labs login

  Background:
    Given the user is on the login page

  @smoke
  Scenario: Successful login
    When the user logs in with valid credentials
    Then the products page should be displayed

  @regression
  Scenario Outline: Unsuccessful login
    When the user logs in with username "<username>" and password "<password>"
    Then an error message containing "<error>" should be displayed

    Examples:
      | username     | password       | error                              |
      | invalid_user | wrong_password | Username and password do not match |
      |              |                | Username is required               |
