@smoke
Feature: Login Functionality

  Scenario: Verify login functionality with valid credentials
    Given I am on the login page
    When I enter valid <username> and <password>
      | username | password    |
      | student  | Password123 |
    Then I verify homepage is appearing after successful login
