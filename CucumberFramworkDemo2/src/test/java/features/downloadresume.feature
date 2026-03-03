Feature: Login logout functionality check
  @Smoke
  Scenario: User need to check login logout working correctly
    Given First user needs to reach login page correctly
    When User is at login page add login details correctly and click on submit button
    Then User logged in correctly capture evidence that user logged in correctly
    Then User should click on download option then user experiencing alert message