Feature: SauceDemo Login

  Scenario: Successful login with valid credentials
    Given the user is on the SauceDemo login page
    When the user enters valid username and password
    Then the user should be redirected to the products page
