# Your feature scenarios
@Smoke
Feature: About login

  Scenario: Valid login
    Given The User is on the login page
    When log in with "tomsmith" and "SuperSecretPassword!"
    Then the message "Welcome to the Secure Area. When you are done click logout below." is shown