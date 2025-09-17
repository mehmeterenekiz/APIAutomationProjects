Feature: i can create a hotel reservations as a user

  Scenario: user is be able to create hotel reservations and cancel
    Given user creates a new reservation
    And user provides the information required  for hotel reservation
    When user is creating a hotel reservation
    Then reservation created successfully
    And the user cancels the reservation

