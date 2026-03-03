Feature: Place the order for the Products

   @PlaceOrder
   Scenario Outline: Search Experience for product search in both home and offer page

    Given User is on Greencartlanding page
    When User searched with Shortname <Name> and extracted actual name of the product
    And Added "6" items of the selected product to cart
    Then User proceed to checkout and validate the <Name> items in checkout page
    Then verify user has ability to enter promo code and place the order

    Examples:
    |Name|
    | Tom |
