Feature: Login Functionality
  Scenario: To verify login functionality by sending valid credentials
    Given User has launched the browser and the application
    When user enters valid username
    And user enters valid password
    And user clicks login button
    Then User must be in homepage