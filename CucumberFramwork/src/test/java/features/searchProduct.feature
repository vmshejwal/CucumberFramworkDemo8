Feature: Search and Place the order for the Products

@SearchProduct
  Scenario Outline: Search Experience for product search in both home and offer page

    Given User is on Greencartlanding page
    When User searched with Shortname <Name> and extracted actual name of the product
    Then User searched for <Name> shortname in offers page
    And validate product name in offers page matches with Landing page

    Examples:
    |Name|
    | Tom |
    | Beet |
