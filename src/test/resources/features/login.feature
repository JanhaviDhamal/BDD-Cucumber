Feature: Login Functionality for AutomationExercise

  Background:
   Given User opens AutomationExercise home page

@Login
  Scenario: Valid Login with correct credentials
    When User navigates to login page
   And User enters login credentials from excel
    And User clicks login button
    Then User should be logged in successfully
    When User clicks on Women category
    And User selects Dress subcategory
    Then Dress products should be displayed
  When User adds first dress to cart
And User views the cart
And User navigates back
And User clicks continue shopping
And User opens first dress product
And User enters name "Janhavi"
And User enters review email "janhavi@test.com"
And User writes dress review "Nice dress"
And User submits the review
Then User navigates back after review
When User clicks on Products header
And User searches for "t shirts"
Then Search results should be displayed


