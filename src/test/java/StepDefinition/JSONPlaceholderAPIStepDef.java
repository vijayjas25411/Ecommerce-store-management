package StepDefinition;

import PojoClasses.JSONPlaceHolderAPI.Response.*;
import PojoClasses.JSONPlaceHolderAPI.Request.PostNewPostRequestPayloads;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;

import utilities.FileReadersUtils;
import utilities.RestUtils;

public class JSONPlaceholderAPIStepDef {

    private final ObjectMapper mapper =
            new ObjectMapper();

    @Given("TestCase {int}: Get all JSONPlaceholder users using endpoint {string}")
    public void test_case_get_all_users_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getAllUsersJson(
                            endpoint);

            if (response.getStatusCode() == 200) {

                GetAllUsersResponsePayloads[] users =
                        response.getBody()
                                .as(GetAllUsersResponsePayloads[].class);

                RestUtils.GetAllUsersJsonTest.pass(
                        "GET All Users Successful");

                RestUtils.GetAllUsersJsonTest.info(
                        "Endpoint : " + endpoint);

                RestUtils.GetAllUsersJsonTest.info(
                        "Name : "
                                + users[0].getName());

                RestUtils.GetAllUsersJsonTest.info(
                        "Username : "
                                + users[0].getUsername());

                RestUtils.GetAllUsersJsonTest.info(
                        "Email : "
                                + users[0].getEmail());

                RestUtils.GetAllUsersJsonTest.info(
                        "City : "
                                + users[0]
                                .getAddress()
                                .getCity());

                RestUtils.GetAllUsersJsonTest.info(
                        "Company : "
                                + users[0]
                                .getCompany()
                                .getName());

                RestUtils.GetAllUsersJsonTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.GetAllUsersJsonTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

                RestUtils.GetAllUsersJsonTest.info(
                        "Total Users : "
                                + users.length);

            } else {

                RestUtils.GetAllUsersJsonTest.fail(
                        "GET All Users Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.GetAllUsersJsonTest.fail(
                    "Error : "
                            + e.toString());
        }
    }

    @And("TestCase {int}: Get single JSONPlaceholder user using endpoint {string}")
    public void test_case_get_single_user_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getSingleUserJson(
                            endpoint);

            if (response.getStatusCode() == 200) {

                GetAllUsersResponsePayloads user =
                        response.getBody()
                                .as(GetAllUsersResponsePayloads.class);

                RestUtils.GetSingleUserJsonTest.pass(
                        "GET Single User Successful");

                RestUtils.GetSingleUserJsonTest.info(
                        "ID : "
                                + user.getId());

                RestUtils.GetSingleUserJsonTest.info(
                        "Name : "
                                + user.getName());

                RestUtils.GetSingleUserJsonTest.info(
                        "Username : "
                                + user.getUsername());

                RestUtils.GetSingleUserJsonTest.info(
                        "Email : "
                                + user.getEmail());

                RestUtils.GetSingleUserJsonTest.info(
                        "Company : "
                                + user.getCompany()
                                .getName());

                RestUtils.GetSingleUserJsonTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.GetSingleUserJsonTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

            } else {

                RestUtils.GetSingleUserJsonTest.fail(
                        "GET Single User Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.GetSingleUserJsonTest.fail(
                    "Error : "
                            + e.toString());
        }
    }

    @And("TestCase {int}: Get posts by user using endpoint {string}")
    public void test_case_get_posts_by_user_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getPostsByUser(
                            endpoint);

            if (response.getStatusCode() == 200) {

                GetPostsByUserResponsePayloads[] posts =
                        response.getBody()
                                .as(GetPostsByUserResponsePayloads[].class);

                RestUtils.GetPostsByUserTest.pass(
                        "GET Posts By User Successful");

                RestUtils.GetPostsByUserTest.info(
                        "Post Count : "
                                + posts.length);

                RestUtils.GetPostsByUserTest.info(
                        "User Id : "
                                + posts[0].getUserId());

                RestUtils.GetPostsByUserTest.info(
                        "Post Id : "
                                + posts[0].getId());

                RestUtils.GetPostsByUserTest.info(
                        "Title : "
                                + posts[0].getTitle());

                RestUtils.GetPostsByUserTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.GetPostsByUserTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

            } else {

                RestUtils.GetPostsByUserTest.fail(
                        "GET Posts By User Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.GetPostsByUserTest.fail(
                    "Error : "
                            + e.toString());
        }
    }

    @And("TestCase {int}: Create new post using POST endpoint {string}")
    public void test_case_create_new_post_using_post_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            FileReadersUtils fileReaders =
                    new FileReadersUtils();

            String requestBody =
                    fileReaders.extractResource(
                            "JSONPlaceHolderAPITestingJsonFolder/PostNewPostRequest.json");

            PostNewPostRequestPayloads request =
                    mapper.readValue(
                            requestBody,
                            PostNewPostRequestPayloads.class);

            String updatedRequest =
                    mapper.writeValueAsString(
                            request);

            Response response =
                    RestUtils.postNewPost(
                            endpoint,
                            updatedRequest);

            if (response.getStatusCode() == 201
                    || response.getStatusCode() == 200) {

                PostNewPostResponsePayloads post =
                        response.getBody()
                                .as(PostNewPostResponsePayloads.class);

                RestUtils.CreatePostTest.pass(
                        "POST New Post Successful");

                RestUtils.CreatePostTest.info(
                        "Title : "
                                + post.getTitle());

                RestUtils.CreatePostTest.info(
                        "Body : "
                                + post.getBody());

                RestUtils.CreatePostTest.info(
                        "User Id : "
                                + post.getUserId());

                RestUtils.CreatePostTest.info(
                        "Generated Id : "
                                + post.getId());

                RestUtils.CreatePostTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.CreatePostTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

                RestUtils.CreatePostTest.info(
                        "Response Body : "
                                + response.asPrettyString());

            } else {

                RestUtils.CreatePostTest.fail(
                        "POST Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.CreatePostTest.fail(
                    "Error : "
                            + e.toString());
        }
    }

    @And("TestCase {int}: Get comments by post id using endpoint {string}")
    public void test_case_get_comments_by_post_id_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getComments(
                            endpoint);

            if (response.getStatusCode() == 200) {

                GetCommentsResponsePayloads[] comments =
                        response.getBody()
                                .as(GetCommentsResponsePayloads[].class);

                RestUtils.GetCommentsTest.pass(
                        "GET Comments Successful");

                RestUtils.GetCommentsTest.info(
                        "Comment Count : "
                                + comments.length);

                RestUtils.GetCommentsTest.info(
                        "Post Id : "
                                + comments[0].getPostId());

                RestUtils.GetCommentsTest.info(
                        "Email : "
                                + comments[0].getEmail());

                RestUtils.GetCommentsTest.info(
                        "Comment Id : "
                                + comments[0].getId());

                RestUtils.GetCommentsTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.GetCommentsTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

            } else {

                RestUtils.GetCommentsTest.fail(
                        "GET Comments Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.GetCommentsTest.fail(
                    "Error : "
                            + e.toString());
        }
    }

    @And("TestCase {int}: Verify pagination using endpoint {string}")
    public void test_case_verify_pagination_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getPaginationData(
                            endpoint);

            if (response.getStatusCode() == 200) {

                GetPostsByUserResponsePayloads[] posts =
                        response.getBody()
                                .as(
                                        GetPostsByUserResponsePayloads[].class);

                RestUtils.PaginationTest.pass(
                        "Pagination Successful");

                RestUtils.PaginationTest.info(
                        "Endpoint : "
                                + endpoint);

                RestUtils.PaginationTest.info(
                        "Records Returned : "
                                + posts.length);

                RestUtils.PaginationTest.info(
                        "First Post Id : "
                                + posts[0].getId());

                RestUtils.PaginationTest.info(
                        "First Title : "
                                + posts[0].getTitle());

                RestUtils.PaginationTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.PaginationTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

                RestUtils.PaginationTest.info(
                        "Response Body : "
                                + response.asPrettyString());

                if (posts.length == 10) {

                    RestUtils.PaginationTest.pass(
                            "Pagination Validation Passed");

                } else {

                    RestUtils.PaginationTest.fail(
                            "Pagination Validation Failed");

                    RestUtils.PaginationTest.fail(
                            "Expected Count : 5");

                    RestUtils.PaginationTest.fail(
                            "Actual Count : "
                                    + posts.length);
                }

            } else {

                RestUtils.PaginationTest.fail(
                        "Pagination Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.PaginationTest.fail(
                    "Error : "
                            + e.toString());
        }
    }
    }