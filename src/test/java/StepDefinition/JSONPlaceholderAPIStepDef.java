package StepDefinition;

import PojoClasses.JSONPlaceHolderAPI.Response.*;
import PojoClasses.JSONPlaceHolderAPI.Request.PostNewPostRequestPayloads;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;

import utilities.FileReadersUtils;
import utilities.RestUtils;
import utilities.TestResultTracker;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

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

            assertEquals(
                    "GET All JSONPlaceholder Users must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            GetAllUsersResponsePayloads[] users =
                    response.getBody()
                            .as(GetAllUsersResponsePayloads[].class);

            assertTrue(
                    "GET All JSONPlaceholder Users must return users but returned "
                            + users.length,
                    users.length > 0);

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

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.GetAllUsersJsonTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.GetAllUsersJsonTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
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

            assertEquals(
                    "GET Single JSONPlaceholder User must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            GetAllUsersResponsePayloads user =
                    response.getBody()
                            .as(GetAllUsersResponsePayloads.class);

            assertEquals(
                    "Single JSONPlaceholder user id must be 3 but was "
                            + user.getId(),
                    3,
                    user.getId());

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

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.GetSingleUserJsonTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.GetSingleUserJsonTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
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

            assertEquals(
                    "GET Posts By User must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            GetPostsByUserResponsePayloads[] posts =
                    response.getBody()
                            .as(GetPostsByUserResponsePayloads[].class);

            assertTrue(
                    "GET Posts By User must return posts but returned "
                            + posts.length,
                    posts.length > 0);

            boolean allBelongToUser = true;

            for (GetPostsByUserResponsePayloads post : posts) {
                if (post.getUserId() != 3) {
                    allBelongToUser = false;
                    break;
                }
            }

            assertTrue(
                    "All posts returned must belong to userId 3 but found a mismatch",
                    allBelongToUser);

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

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.GetPostsByUserTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.GetPostsByUserTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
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

            assertTrue(
                    "POST New Post must return HTTP 200 or 201 but got "
                            + response.getStatusCode(),
                    response.getStatusCode() == 201
                            || response.getStatusCode() == 200);

            PostNewPostResponsePayloads post =
                    response.getBody()
                            .as(PostNewPostResponsePayloads.class);

            assertTrue(
                    "Created post must contain a non-empty title",
                    post.getTitle() != null
                            && !post.getTitle().trim().isEmpty());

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

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.CreatePostTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.CreatePostTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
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

            assertEquals(
                    "GET Comments By Post Id must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            GetCommentsResponsePayloads[] comments =
                    response.getBody()
                            .as(GetCommentsResponsePayloads[].class);

            assertTrue(
                    "GET Comments must return comments but returned "
                            + comments.length,
                    comments.length > 0);

            boolean allBelongToPost = true;

            for (GetCommentsResponsePayloads comment : comments) {
                if (comment.getPostId() != 3) {
                    allBelongToPost = false;
                    break;
                }
            }

            assertTrue(
                    "All comments returned must belong to postId 3 but found a mismatch",
                    allBelongToPost);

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

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.GetCommentsTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.GetCommentsTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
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

            assertEquals(
                    "Pagination Test must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            GetPostsByUserResponsePayloads[] posts =
                    response.getBody()
                            .as(
                                    GetPostsByUserResponsePayloads[].class);

            assertEquals(
                    "Pagination with _limit=10 must return exactly 10 records but returned "
                            + posts.length,
                    10,
                    posts.length);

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

            RestUtils.PaginationTest.pass(
                    "Pagination Validation Passed");

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.PaginationTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.PaginationTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
        }
    }
}
