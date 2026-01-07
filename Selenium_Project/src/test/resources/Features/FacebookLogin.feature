Feature: Facebook Login Functionality Testing

  Background:
    Given browser is opened
    And user navigates to Facebook login page

  Scenario: Login with valid credentials
    When user enters valid email and valid password
    And user clicks on login button
    Then Facebook home page should be displayed

  Scenario: Login with invalid credentials
    When user enters invalid email and invalid password
    And user clicks on login button
    Then error message should be displayed

  Scenario: Login with empty credentials
    When user does not enter email and password
    And user clicks on login button
    Then validation message should be displayed
