package StepDefinition;

import PojoClasses.JSONPlaceHolderAPI.Response.PostsResponse;
import PojoClasses.JSONPlaceHolderAPI.Response.UsersResponse;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;

import utilities.RestUtils;

import java.util.List;

public class PerformanceTestingAPIStepDef {

    @Given("TestCase {int}: Verify users API response time using endpoint {string}")
    public void test_case_verify_users_api_response_time_using_endpoint(
            Integer testCase,
            String endpoint) {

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

            if (response.getStatusCode() == 200
                    && responseTime < 1000) {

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
                        "First User Name : "
                                + users.get(0).getName());

                RestUtils.UsersResponseTimeTest.info(
                        "Response Body : "
                                + response.asPrettyString());

            } else {

                RestUtils.UsersResponseTimeTest.fail(
                        "Performance Validation Failed");

                RestUtils.UsersResponseTimeTest.fail(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.UsersResponseTimeTest.fail(
                        "Response Time : "
                                + responseTime
                                + " ms");
            }

        } catch (Exception e) {

            RestUtils.UsersResponseTimeTest.fail(
                    "Error : "
                            + e.toString());

            System.out.println(
                    e.getMessage());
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

            if (response.getStatusCode() == 200
                    && responseTime < 1000) {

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
                        "First Post Id : "
                                + posts.get(0).getId());

                RestUtils.PostsResponseTimeTest.info(
                        "First Post Title : "
                                + posts.get(0).getTitle());

                RestUtils.PostsResponseTimeTest.info(
                        "Response Body : "
                                + response.asPrettyString());

            } else {

                RestUtils.PostsResponseTimeTest.fail(
                        "Performance Validation Failed");

                RestUtils.PostsResponseTimeTest.fail(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.PostsResponseTimeTest.fail(
                        "Response Time : "
                                + responseTime
                                + " ms");
            }

        } catch (Exception e) {

            RestUtils.PostsResponseTimeTest.fail(
                    "Error : "
                            + e.toString());

            System.out.println(
                    e.getMessage());
        }
    }

    @And("TestCase {int}: Verify posts API response size and response time using endpoint {string}")
    public void test_case_verify_posts_api_response_size_and_response_time_using_endpoint(
            Integer testCase,
            String endpoint) {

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

            if (response.getStatusCode() == 200
                    && responseTime < 1000
                    && responseSize > 1000) {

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

            } else {

                RestUtils.ResponseSizeValidationTest.fail(
                        "Performance Validation Failed");

                RestUtils.ResponseSizeValidationTest.fail(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.ResponseSizeValidationTest.fail(
                        "Response Time : "
                                + responseTime
                                + " ms");

                RestUtils.ResponseSizeValidationTest.fail(
                        "Response Size : "
                                + responseSize
                                + " bytes");
            }

        } catch (Exception e) {

            RestUtils.ResponseSizeValidationTest.fail(
                    "Error : "
                            + e.toString());

            System.out.println(
                    e.getMessage());
        }
    }
}