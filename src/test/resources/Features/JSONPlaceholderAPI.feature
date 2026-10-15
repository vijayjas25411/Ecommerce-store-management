Feature: JSONPlaceholder API Testing

  Scenario: Verify JSONPlaceholder API functionality

    Given TestCase 19: Get all JSONPlaceholder users using endpoint "/users"

    And TestCase 20: Get single JSONPlaceholder user using endpoint "/users/3"

    And TestCase 21: Get posts by user using endpoint "/posts?userId=3"

    And TestCase 22: Create new post using POST endpoint "/posts"

    And TestCase 23: Get comments by post id using endpoint "/comments?postId=3"

    And TestCase 24: Verify pagination using endpoint "/posts?_page=1&_limit=10"