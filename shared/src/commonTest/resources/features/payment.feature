Feature: Payment Processing
  As a user
  I want to be able to send money to other users
  So that I can complete transactions easily

  Scenario: Successful payment with valid details
    Given a user enters valid payment details
    And the recipient email is "user@example.com"
    And the amount is 100
    When they submit the payment
    Then the payment should be processed successfully
    And the transaction should be saved to Firestore

  Scenario: Payment failed due to insufficient funds or invalid details
    Given a user enters invalid payment details
    And the amount is -50
    When they submit the payment
    Then the payment should not be processed
    And an error message should be displayed
