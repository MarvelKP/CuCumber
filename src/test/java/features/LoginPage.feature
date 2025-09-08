Feature: Login Functionality

  Scenario: Successful login with valid functionality
    Given I am on the login page
    When I enter valid username and password
    And I click oon the login button
    Then I should be logged in successfully