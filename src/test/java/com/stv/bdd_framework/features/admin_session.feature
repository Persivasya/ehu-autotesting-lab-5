Feature: Admin session
  As the hotel administrator
  I want to log out of the admin panel
  So that nobody else can manage the hotel from my browser

  Scenario: Admin logs in and then logs out of the admin panel
    Given the user is on the home page
    And the user opens the admin login page
    When the user logs in as "admin" with password "password"
    Then the admin panel is opened
    And the logout button is available
    When the user logs out
    Then the admin panel is closed
    And the admin rooms page cannot be opened without logging in again
