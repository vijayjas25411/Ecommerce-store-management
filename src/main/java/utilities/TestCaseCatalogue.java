package utilities;

import java.util.ArrayList;
import java.util.List;

public class TestCaseCatalogue {

    public static final String STATUS_PASSED = "PASSED";
    public static final String STATUS_FAILED = "FAILED";
    public static final String STATUS_SKIPPED = "SKIPPED";

    private TestCaseCatalogue() {
    }

    public static List<ExecutionResult> buildCatalogue() {

        List<ExecutionResult> catalogue = new ArrayList<>();

        catalogue.add(swagger(
                "TC-001",
                "User Management",
                "Verify complete user lifecycle using API",
                "Retrieve All Users",
                "GET",
                "/users",
                "200"));

        catalogue.add(swagger(
                "TC-002",
                "User Management",
                "Verify complete user lifecycle using API",
                "Retrieve User By ID",
                "GET",
                "/users/1",
                "200"));

        catalogue.add(swagger(
                "TC-003",
                "User Management",
                "Verify complete user lifecycle using API",
                "Create New User",
                "POST",
                "/users",
                "200|201"));

        catalogue.add(swagger(
                "TC-004",
                "User Management",
                "Verify complete user lifecycle using API",
                "Update User",
                "PUT",
                "/users/1",
                "200"));

        catalogue.add(swagger(
                "TC-005",
                "User Management",
                "Verify complete user lifecycle using API",
                "Partial User Update",
                "PATCH",
                "/users/1",
                "200"));

        catalogue.add(swagger(
                "TC-006",
                "User Management",
                "Verify complete user lifecycle using API",
                "Delete User",
                "DELETE",
                "/users/1",
                "200|204"));

        catalogue.add(swagger(
                "TC-007",
                "Product Management",
                "Verify Product CRUD APIs",
                "Retrieve All Products",
                "GET",
                "/products",
                "200"));

        catalogue.add(swagger(
                "TC-008",
                "Product Management",
                "Verify Product CRUD APIs",
                "Retrieve Products By Category",
                "GET",
                "/products/category/jewelery",
                "200"));

        catalogue.add(swagger(
                "TC-009",
                "Product Management",
                "Verify Product CRUD APIs",
                "Create New Product",
                "POST",
                "/products",
                "200|201"));

        catalogue.add(swagger(
                "TC-010",
                "Product Management",
                "Verify Product CRUD APIs",
                "Update Existing Product",
                "PUT",
                "/products/1",
                "200"));

        catalogue.add(swagger(
                "TC-011",
                "Product Management",
                "Verify Product CRUD APIs",
                "Partial Product Update",
                "PATCH",
                "/products/1",
                "200"));

        catalogue.add(swagger(
                "TC-012",
                "Product Management",
                "Verify Product CRUD APIs",
                "Delete Product",
                "DELETE",
                "/products/1",
                "200"));

        catalogue.add(swagger(
                "TC-013",
                "Cart Management",
                "Verify cart management API operations",
                "Create New Cart",
                "POST",
                "/carts",
                "200|201"));

        catalogue.add(swagger(
                "TC-014",
                "Cart Management",
                "Verify cart management API operations",
                "Retrieve All Carts",
                "GET",
                "/carts",
                "200"));

        catalogue.add(swagger(
                "TC-015",
                "Authentication",
                "Verify authentication API functionality",
                "Generate Authentication Token",
                "POST",
                "/auth/login",
                "200|201"));

        catalogue.add(swagger(
                "TC-016",
                "Authentication",
                "Verify authentication API functionality",
                "Invalid Username Login",
                "POST",
                "/auth/login",
                "401"));

        catalogue.add(swagger(
                "TC-017",
                "Authentication",
                "Verify authentication API functionality",
                "Invalid Password Login",
                "POST",
                "/auth/login",
                "401"));

        catalogue.add(swagger(
                "TC-018",
                "Authentication",
                "Verify authentication API functionality",
                "Invalid Username And Password Login",
                "POST",
                "/auth/login",
                "401"));

        catalogue.add(swagger(
                "TC-019",
                "JSONPlaceholder",
                "Verify JSONPlaceholder API functionality",
                "GET All Users",
                "GET",
                "/users",
                "200"));

        catalogue.add(swagger(
                "TC-020",
                "JSONPlaceholder",
                "Verify JSONPlaceholder API functionality",
                "GET Single User",
                "GET",
                "/users/3",
                "200"));

        catalogue.add(swagger(
                "TC-021",
                "JSONPlaceholder",
                "Verify JSONPlaceholder API functionality",
                "GET Posts By User",
                "GET",
                "/posts?userId=3",
                "200"));

        catalogue.add(swagger(
                "TC-022",
                "JSONPlaceholder",
                "Verify JSONPlaceholder API functionality",
                "POST New Post",
                "POST",
                "/posts",
                "200|201"));

        catalogue.add(swagger(
                "TC-023",
                "JSONPlaceholder",
                "Verify JSONPlaceholder API functionality",
                "GET Comments By Post Id",
                "GET",
                "/comments?postId=3",
                "200"));

        catalogue.add(swagger(
                "TC-024",
                "JSONPlaceholder",
                "Verify JSONPlaceholder API functionality",
                "Pagination Test",
                "GET",
                "/posts?_page=1&_limit=10",
                "200"));

        catalogue.add(swagger(
                "TC-025",
                "Error Handling",
                "Verify API Error Handling",
                "Non Existent User",
                "GET",
                "/users/999",
                "404"));

        catalogue.add(swagger(
                "TC-026",
                "Error Handling",
                "Verify API Error Handling",
                "Invalid Endpoint",
                "GET",
                "/invalidEndpoint",
                "404"));

        catalogue.add(swagger(
                "TC-027",
                "Error Handling",
                "Verify API Error Handling",
                "Invalid Payload",
                "POST",
                "/users",
                "200|201"));

        catalogue.add(swagger(
                "TC-028",
                "Performance Testing",
                "Verify API Performance Testing",
                "Users Response Time Validation",
                "GET",
                "/users",
                "200"));

        catalogue.add(swagger(
                "TC-029",
                "Performance Testing",
                "Verify API Performance Testing",
                "Posts Response Time Validation",
                "GET",
                "/posts",
                "200"));

        catalogue.add(swagger(
                "TC-030",
                "Performance Testing",
                "Verify API Performance Testing",
                "Response Size And Performance Validation",
                "GET",
                "/posts",
                "200"));

        return catalogue;
    }

    private static ExecutionResult swagger(
            String testCaseId,
            String moduleName,
            String scenario,
            String description,
            String httpMethod,
            String endpoint,
            String expectedStatus) {

        return ExecutionResult.builder()
                .runId("")
                .testCaseId(testCaseId)
                .moduleName(moduleName)
                .scenario(scenario)
                .description(description)
                .httpMethod(httpMethod)
                .endpoint(endpoint)
                .expectedStatus(expectedStatus)
                .status(STATUS_SKIPPED)
                .errorMessage("")
                .executionTimestamp("")
                .build();
    }
}
