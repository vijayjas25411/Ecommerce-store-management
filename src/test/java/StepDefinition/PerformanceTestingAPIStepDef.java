package StepDefinition;

import PojoClasses.JSONPlaceHolderAPI.Response.PostsResponse;
import PojoClasses.JSONPlaceHolderAPI.Response.UsersResponse;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;

import utilities.RestUtils;
import utilities.TestResultTracker;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class PerformanceTestingAPIStepDef {

    private static final long MAX_RESPONSE_TIME_MS = 1000;

    @Given("TestCase {int}: Verify users API response time using endpoint {string}")
    public void test_case_verify_users_api_response_time_using_endpoint(
            Integer testCase,
            String endpoint) {n 

        try {

            Response response =
                    RestUtils.getJsonPlaceholder(
                            endpoint);

            long responseTime =
                    response.time();

            List<UsersResponse> users =
                    response.jsonPath().getList(
                            "",
                            UsersResponse.class);

            System.out.println(
                    "========== TC28 ==========");

            System.out.println(
                    "Users API Response Time : "
                            + responseTime
                            + " ms");

            System.out.println(
                    "Total Users : "
                            + users.size());

            assertEquals(
                    "Users API must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            assertTrue(
                    "Users API response time must be under "
                            + MAX_RESPONSE_TIME_MS
                            + " ms but was "
                            + responseTime
                            + " ms",
                    responseTime < MAX_RESPONSE_TIME_MS);

            assertTrue(
                    "Users API must return users but returned "
                            + users.size(),
                    !users.isEmpty());

            RestUtils.UsersResponseTimeTest.pass(
                    "Users API Performance Validation Successful");

            RestUtils.UsersResponseTimeTest.info(
                    "Endpoint : "
                            + endpoint);

            RestUtils.UsersResponseTimeTest.info(
                    "Expected Status Code : 200");

            RestUtils.UsersResponseTimeTest.info(
                    "Actual Status Code : "
                            + response.getStatusCode());

            RestUtils.UsersResponseTimeTest.info(
                    "Response Time : "
                            + responseTime
                            + " ms");

            RestUtils.UsersResponseTimeTest.info(
                    "Total Users : "
                            + users.size());

            RestUtils.UsersResponseTimeTest.info(
                    "Expected Response Time Limit : "
                            + MAX_RESPONSE_TIME_MS
                            + " ms");

            RestUtils.UsersResponseTimeTest.info(
                    "First User Name : "
                            + users.get(0).getName());

            RestUtils.UsersResponseTimeTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.UsersResponseTimeTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.UsersResponseTimeTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Verify posts API response time using endpoint {string}")
    public void test_case_verify_posts_api_response_time_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getJsonPlaceholder(
                            endpoint);

            long responseTime =
                    response.time();

            List<PostsResponse> posts =
                    response.jsonPath().getList(
                            "",
                            PostsResponse.class);

            System.out.println(
                    "========== TC29 ==========");

            System.out.println(
                    "Posts API Response Time : "
                            + responseTime
                            + " ms");

            System.out.println(
                    "Total Posts : "
                            + posts.size());

            assertEquals(
                    "Posts API must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            assertTrue(
                    "Posts API response time must be under "
                            + MAX_RESPONSE_TIME_MS
                            + " ms but was "
                            + responseTime
                            + " ms",
                    responseTime < MAX_RESPONSE_TIME_MS);

            assertTrue(
                    "Posts API must return posts but returned "
                            + posts.size(),
                    !posts.isEmpty());

            RestUtils.PostsResponseTimeTest.pass(
                    "Posts API Performance Validation Successful");

            RestUtils.PostsResponseTimeTest.info(
                    "Endpoint : "
                            + endpoint);

            RestUtils.PostsResponseTimeTest.info(
                    "Expected Status Code : 200");

            RestUtils.PostsResponseTimeTest.info(
                    "Actual Status Code : "
                            + response.getStatusCode());

            RestUtils.PostsResponseTimeTest.info(
                    "Response Time : "
                            + responseTime
                            + " ms");

            RestUtils.PostsResponseTimeTest.info(
                    "Total Posts : "
                            + posts.size());

            RestUtils.PostsResponseTimeTest.info(
                    "Expected Response Time Limit : "
                            + MAX_RESPONSE_TIME_MS
                            + " ms");

            RestUtils.PostsResponseTimeTest.info(
                    "First Post Id : "
                            + posts.get(0).getId());

            RestUtils.PostsResponseTimeTest.info(
                    "First Post Title : "
                            + posts.get(0).getTitle());

            RestUtils.PostsResponseTimeTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.PostsResponseTimeTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.PostsResponseTimeTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Verify posts API response size and response time using endpoint {string}")
    public void test_case_verify_posts_api_response_size_and_response_time_using_endpoint(
            Integer testCase,
            String endpoint) {

        long MIN_RESPONSE_SIZE_BYTES = 1000;

        try {

            Response response =
                    RestUtils.getJsonPlaceholder(
                            endpoint);

            long responseTime =
                    response.time();

            int responseSize =
                    response.asString()
                            .getBytes()
                            .length;

            List<PostsResponse> posts =
                    response.jsonPath().getList(
                            "",
                            PostsResponse.class);

            System.out.println(
                    "========== TC30 ==========");

            System.out.println(
                    "Response Time : "
                            + responseTime
                            + " ms");

            System.out.println(
                    "Response Size : "
                            + responseSize
                            + " bytes");

            assertEquals(
                    "Posts API must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            assertTrue(
                    "Posts API response time must be under "
                            + MAX_RESPONSE_TIME_MS
                            + " ms but was "
                            + responseTime
                            + " ms",
                    responseTime < MAX_RESPONSE_TIME_MS);

            assertTrue(
                    "Posts API response size must be greater than "
                            + MIN_RESPONSE_SIZE_BYTES
                            + " bytes but was "
                            + responseSize
                            + " bytes",
                    responseSize > MIN_RESPONSE_SIZE_BYTES);

            RestUtils.ResponseSizeValidationTest.pass(
                    "Response Size Validation Successful");

            RestUtils.ResponseSizeValidationTest.info(
                    "Endpoint : "
                            + endpoint);

            RestUtils.ResponseSizeValidationTest.info(
                    "Expected Status Code : 200");

            RestUtils.ResponseSizeValidationTest.info(
                    "Actual Status Code : "
                            + response.getStatusCode());

            RestUtils.ResponseSizeValidationTest.info(
                    "Response Time : "
                            + responseTime
                            + " ms");

            RestUtils.ResponseSizeValidationTest.info(
                    "Response Size : "
                            + responseSize
                            + " bytes");

            RestUtils.ResponseSizeValidationTest.info(
                    "Total Posts : "
                            + posts.size());

            RestUtils.ResponseSizeValidationTest.info(
                    "First Post Title : "
                            + posts.get(0).getTitle());

            RestUtils.ResponseSizeValidationTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.ResponseSizeValidationTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.ResponseSizeValidationTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
        }
    }
}
