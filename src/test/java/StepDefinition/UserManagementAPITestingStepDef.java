package StepDefinition;

import PojoClasses.UserManagementAPI.Response.GetAllUserPaneQuote.GetAllUsers;
import PojoClasses.UserManagementAPI.Response.GetSingleUser.GetSingleUser;
import PojoClasses.UserManagementAPI.Response.PatchUpdateUser.PatchUpdateUser;
import PojoClasses.UserManagementAPI.Response.PostCreateUser.PostCreateUser;
import PojoClasses.UserManagementAPI.Response.PutUpdateUser.PutUpdateUser;

import com.aventstack.extentreports.Status;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;

import io.restassured.response.Response;


import utilities.FileReadersUtils;
import utilities.RestUtils;

import static io.restassured.RestAssured.given;

public class UserManagementAPITestingStepDef {

    private final ObjectMapper mapper = new ObjectMapper();

    // ---------- Steps ----------

    @Given("TestCase {int}: Get all users using endpoint {string}")
    public void test_case_get_all_users_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getALL(endpoint);

            if (response.getStatusCode() == 200) {

                GetAllUsers[] users =
                        response.getBody()
                                .as(GetAllUsers[].class);

                RestUtils.GetUserTest.pass(
                        "GET All Users Successful");

                RestUtils.GetUserTest.info(
                        "Endpoint : " + endpoint);

                RestUtils.GetUserTest.info(
                        "First Name : "
                                + users[0]
                                .getName()
                                .getFirstname());

                RestUtils.GetUserTest.info(
                        "Last Name : "
                                + users[0]
                                .getName()
                                .getLastname());

                RestUtils.GetUserTest.info(
                        "Email : "
                                + users[0]
                                .getEmail());

                RestUtils.GetUserTest.info(
                        "Username : "
                                + users[0]
                                .getUsername());

                RestUtils.GetUserTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.GetUserTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

                RestUtils.GetUserTest.info(
                        "Total Users Returned : "
                                + users.length);

                if (users.length > 0) {

                    RestUtils.GetUserTest.pass(
                            "User Count Validation Passed");
                }

            } else {

                RestUtils.GetUserTest.fail(
                        "GET All Users Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.GetUserTest.fail(
                    "Error : " + e);
        }
    }

    @And("TestCase {int}: Get single user using endpoint {string}")
    public void test_case_get_single_user_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getSingleUser(endpoint);

            if (response.getStatusCode() == 200) {

                GetSingleUser user =
                        response.getBody()
                                .as(GetSingleUser.class);

                RestUtils.GetSingleUserTest.pass(
                        "GET Single User Successful");

                RestUtils.GetSingleUserTest.info(
                        "Endpoint : " + endpoint);

                RestUtils.GetSingleUserTest.info(
                        "Name : "
                                + user.getName()
                                .getFirstname());

                RestUtils.GetSingleUserTest.info(
                        "Email : "
                                + user.getEmail());

                RestUtils.GetSingleUserTest.info(
                        "Username : "
                                + user.getUsername());

                RestUtils.GetSingleUserTest.info(
                        "Phone : "
                                + user.getPhone());

                RestUtils.GetSingleUserTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.GetSingleUserTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

            } else {

                RestUtils.GetSingleUserTest.fail(
                        "GET Single User Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.GetSingleUserTest.fail(
                    "Error : " + e);
        }
    }

    @And("TestCase {int}: Create new user using POST endpoint {string}")
    public void test_case_create_new_user_using_post_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            FileReadersUtils fileReaders =
                    new FileReadersUtils();

            String requestBody =
                    fileReaders.extractResource(
                            "UserManagementApiTestingJsonFolders/PostCreateUser.json");

            Response response =
                    RestUtils.postCreateUser(
                            endpoint,
                            requestBody);

            if (response.getStatusCode() == 200
                    || response.getStatusCode() == 201) {

                PostCreateUser user =
                        response.getBody()
                                .as(PostCreateUser.class);

                RestUtils.PostUserTest.pass(
                        "POST Create User Successful");

                RestUtils.PostUserTest.info(
                        "Endpoint : " + endpoint);

                RestUtils.PostUserTest.info(
                        "User ID : " + user.getId());


                RestUtils.PostUserTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.PostUserTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

                RestUtils.PostUserTest.info(
                        "Response Body : "
                                + response.asPrettyString());

            } else {

                RestUtils.PostUserTest.fail(
                        "POST Create User Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.PostUserTest.fail(
                    "Error : " + e);
        }
    }

    @And("TestCase {int}: Update user using PUT endpoint {string}")
    public void test_case_update_user_using_put_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            FileReadersUtils fileReaders =
                    new FileReadersUtils();

            String requestBody =
                    fileReaders.extractResource(
                            "UserManagementApiTestingJsonFolders/PutUpdateUser.json");

            PutUpdateUser req =
                    mapper.readValue(
                            requestBody,
                            PutUpdateUser.class);

            req.setEmail("VI40141983@gmail.com");
            req.setUsername("VI40141983");

            String updated =
                    mapper.writeValueAsString(req);

            Response response =
                    RestUtils.putUpdateUser(
                            endpoint,
                            updated);

            if (response.getStatusCode() == 200) {

                RestUtils.PutUserTest.pass(
                        "PUT Update Successful");

                RestUtils.PutUserTest.info(
                        "Endpoint : " + endpoint);

                RestUtils.PutUserTest.info(
                        "Updated Username : "
                                + req.getUsername());

                RestUtils.PutUserTest.info(
                        "Updated Email : "
                                + req.getEmail());

                RestUtils.PutUserTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.PutUserTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

                RestUtils.PutUserTest.info(
                        "Response Body : "
                                + response.asPrettyString());

            } else {

                RestUtils.PutUserTest.fail(
                        "PUT Update Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.PutUserTest.fail(
                    "Error : " + e);
        }
    }

    @And("TestCase {int}: Patch user email using endpoint {string}")
    public void test_case_patch_user_email_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            FileReadersUtils fileReaders =
                    new FileReadersUtils();

            String reqBody =
                    fileReaders.extractResource(
                            "UserManagementApiTestingJsonFolders/PatchUpdateUser.json");

            PatchUpdateUser patchReq =
                    mapper.readValue(
                            reqBody,
                            PatchUpdateUser.class);

            patchReq.setEmail("john@gmail.com");

            String updated =
                    mapper.writeValueAsString(
                            patchReq);

            Response response =
                    RestUtils.PatchUpdateUser(
                            endpoint,
                            updated);

            if (response.getStatusCode() == 200) {

                RestUtils.PatchUserTest.pass(
                        "PATCH User Update Successful");

                RestUtils.PatchUserTest.info(
                        "Endpoint : " + endpoint);

                RestUtils.PatchUserTest.info(
                        "Updated Email : "
                                + patchReq.getEmail());

                RestUtils.PatchUserTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.PatchUserTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

                RestUtils.PatchUserTest.info(
                        "Response Body : "
                                + response.asPrettyString());

            } else {

                RestUtils.PatchUserTest.fail(
                        "PATCH Update Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.PatchUserTest.fail(
                    "Error : " + e);
        }
    }

    @And("TestCase {int}: Delete the user using endpoint {string}")
    public void test_case_delete_the_user_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.deleteUser(endpoint);

            if (response.getStatusCode() == 200
                    || response.getStatusCode() == 204) {

                RestUtils.DeleteUserTest.pass(
                        "DELETE User Successful");

                RestUtils.DeleteUserTest.info(
                        "Endpoint : " + endpoint);

                RestUtils.DeleteUserTest.info(
                        "Status Code : "
                                + response.getStatusCode());

                RestUtils.DeleteUserTest.info(
                        "Response Time : "
                                + response.time()
                                + " ms");

                RestUtils.DeleteUserTest.info(
                        "Response Body : "
                                + response.asPrettyString());

            } else {

                RestUtils.DeleteUserTest.fail(
                        "DELETE Failed : "
                                + response.getStatusCode());
            }

        } catch (Exception e) {

            RestUtils.DeleteUserTest.fail(
                    "Error : " + e);
        }
    }
}