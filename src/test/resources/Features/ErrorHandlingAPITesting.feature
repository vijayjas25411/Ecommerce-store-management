Feature: Error Handling API Testing

  Scenario: Verify API Error Handling

    Given TestCase 25: Get non-existent user using endpoint "/users/999"

    And TestCase 26: Get invalid endpoint using endpoint "/invalidEndpoint"

    And TestCase 27: Create post with invalid payload using POST endpoint "/users"