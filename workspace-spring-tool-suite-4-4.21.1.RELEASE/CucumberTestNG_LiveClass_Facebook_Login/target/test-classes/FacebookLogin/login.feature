
@tag
Feature: Test Login functionality of facebook

  @functional
  Scenario: Testing the login functionality of facebook
    Given user open the browser and enters url
    And textbox should be enabled
    When user enters text in emailId,Password
    And user clicks on Login button
    And close the browser 