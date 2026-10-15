Feature: User Management API Testing

  Scenario: Verify complete user lifecycle using API

    Given TestCase 1: Get all users using endpoint "/users"
    And TestCase 2: Get single user using endpoint "/users/1"
    And TestCase 3: Create new user using POST endpoint "/users"
    And TestCase 4: Update user using PUT endpoint "/users/1"
    And TestCase 5: Patch user email using endpoint "/users/1"
    And TestCase 6: Delete the user using endpoint "/users/1"