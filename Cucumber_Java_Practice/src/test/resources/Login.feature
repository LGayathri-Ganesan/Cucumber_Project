Feature: Login module

  Scenario: Login using valid credentials
    Given user is in the login page
    When user enters valid username and valid password
    And user clicks submit button
    Then user should go to the secure area page

  Scenario: Login using invalid credentials
    Given user is in the login page
    When user enters invalid username and invalid password
    And user clicks submit button
    Then user should get error msg