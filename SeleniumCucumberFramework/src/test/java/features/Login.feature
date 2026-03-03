Feature: Login functionality
  This feature will test the login functionality of the application

  Scenario Outline: Valid user login
    Given user is on login page
    When user enters username "<Testuser>"
    And user enters password "<Testpass>"
    And user clicks login button
    Then user should see homepage

    Examples:
    |Testuser|Testpass|
    |   User1     |  Pass1     |
    |       User2     |      Pass2      |

