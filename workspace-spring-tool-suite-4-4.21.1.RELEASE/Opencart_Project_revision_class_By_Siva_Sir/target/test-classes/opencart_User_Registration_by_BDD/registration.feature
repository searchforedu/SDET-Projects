
@tag
Feature: user registration feature for opencart
 

  @functional
  Scenario: succesfull registration
    Given user open the browser and enters url
    And the user is navigate to the registration page
    When the user enters a valid first name,last name,email address,telephone number,valid passwords
    And the user conforms news letter subscription conformation
    And the user agrees to the privacy policy
    And the user clicks on the continue button
    Then the user should see continue btn

