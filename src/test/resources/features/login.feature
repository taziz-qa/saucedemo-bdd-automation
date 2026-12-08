Feature: SauceDemo Login

  Background:
    Given the user is on the SauceDemo login page

  Scenario: Successful login with valid credentials
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the user should be redirected to the products page

  Scenario: Error message shown for locked out user
    When the user logs in with username "locked_out_user" and password "secret_sauce"
    Then the user should see an error message containing "Sorry, this user has been locked out"