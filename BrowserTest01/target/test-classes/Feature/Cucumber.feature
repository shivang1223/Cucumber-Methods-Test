#Author: your.email@your.domain.com
#@tag
Feature: Browser Actions Testing
  As a tester
  I want to perform browser operations
  So that I can validate navigation and waits

  #@tag1
  Scenario: Perform browser operations
    Given I invoke the browser
    And I maximize the browser window
    When I scroll down the page
    And I navigate back
    And I navigate forward
    And I refresh the application
    And I delete cookies
    Then I validate the page title
    And I apply static wait
    And I apply implicit wait
    And I apply explicit wait
    And I close the browser
    And I quit the browser
      