Feature: Authentication Management API Testing

  Scenario: Verify authentication API functionality

    Given TestCase 15: Generate authentication token using POST endpoint "/auth/login"
    And TestCase 16: Verify login failure for invalid username using POST endpoint "/auth/login"
    And TestCase 17: Verify login failure for invalid password using POST endpoint "/auth/login"
    And TestCase 18: Verify login failure for invalid credentials using POST endpoint "/auth/login"