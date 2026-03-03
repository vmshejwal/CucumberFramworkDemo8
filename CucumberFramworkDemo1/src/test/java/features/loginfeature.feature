Feature: User can successfully reach to login page and can do login
  Scenario: Reach to login page and do login
    Given User is able to open url
    When User can reach login page and add login details and able to login
    Then User can capture page title successfully
    Then User perform logout operation