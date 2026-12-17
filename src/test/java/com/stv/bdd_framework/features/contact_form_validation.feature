Feature: Contact form validation
  As a guest of the hotel
  I want to be told which contact form fields are filled in wrong
  So that I can fix them before my message is sent

  Background:
    Given the user is on the home page
    When the user scrolls down to the "Send Us a Message" form
    Then all contact form fields are empty

  Scenario: Submitting an empty contact form shows all validation errors
    When the user submits the contact form
    Then 8 contact form errors are shown

