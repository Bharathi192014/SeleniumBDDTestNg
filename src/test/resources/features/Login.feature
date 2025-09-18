Feature: Login with multiple users from Excel

  @Login
  Scenario: Login attempt for each user in excel
    Given I open the login page
    When I enter username and password from excel
    Then I should see whether login was successful