Feature: E-Commerce Order Placement

  Scenario: Successful order placement after cart update
    Given User launches the Sauce Demo website
    When User logs in with valid credentials
    And User adds two products to the cart
    And User navigates to cart page
    And User removes one product from cart
    Then Cart should be updated dynamically
    When User proceeds to checkout
    And User enters shipping details
    And User places the order
    Then Order confirmation message should be displayed