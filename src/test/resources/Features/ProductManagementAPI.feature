Feature: Product Management API Testing

  Scenario: Verify Product CRUD APIs
    Given TestCase 7: Get all products using endpoint "/products"

    And TestCase 8: Get products by category using endpoint "/products/category/jewelery"


    And TestCase 9: Create product using endpoint "/products"

    And TestCase 10: Update product using endpoint "/products/1"


    And TestCase 11: Patch product using endpoint "/products/1"


    And TestCase 12: Delete product using endpoint "/products/1"