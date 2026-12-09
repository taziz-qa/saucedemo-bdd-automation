Feature: SauceDemo End-to-End Checkout

  Scenario: Complete purchase of Sauce Labs Backpack
    Given the user is on the SauceDemo login page
    When the user logs in with username "standard_user" and password "secret_sauce"
    And the user adds the Sauce Labs Backpack to the cart
    And the user proceeds to checkout from the cart
    And the user completes checkout with first name "John", last name "Doe", and zip "21111"
    Then the user should see the order confirmation message "Thank you for your order!"