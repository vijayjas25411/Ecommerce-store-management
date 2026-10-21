package StepDefinition;

import PojoClasses.AuthenticationManagementAPI.Request.LoginRequestPojo;
import PojoClasses.AuthenticationManagementAPI.Responce.ResponseTokenGenerate;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;

import utilities.RestUtils;
import utilities.TestResultTracker;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class AuthenticationManagementAPIStepDef {

    private final ObjectMapper mapper =
            new ObjectMapper();

    @Given("TestCase {int}: Generate authentication token using POST endpoint {string}")
    public void testCase15GenerateAuthenticationTokenUsingPOSTEndpoint(
            Integer testCase,
            String endpoint) {

        try {

            LoginRequestPojo request =
                    new LoginRequestPojo();

            request.setUsername("mor_2314");
            request.setPassword("83r5^_");

            String requestBody =
                    mapper.writeValueAsString(request);

            Response response =
                    RestUtils.postCreateUser(
                            endpoint,
                            requestBody);

            assertTrue(
                    "POST /auth/login must return HTTP 200 or 201 but got "
                            + response.getStatusCode(),
                    response.getStatusCode() == 200
                            || response.getStatusCode() == 201);

            ResponseTokenGenerate tokenResponse =
                    response.getBody()
                            .as(ResponseTokenGenerate.class);

            assertTrue(
                    "A non-empty authentication token must be returned",
                    tokenResponse.getToken() != null
                            && !tokenResponse.getToken().trim().isEmpty());

            RestUtils.GenerateTokenTest.pass(
                    "Authentication Successful");

            RestUtils.GenerateTokenTest.info(
                    "Endpoint : " + endpoint);

            RestUtils.GenerateTokenTest.info(
                    "Token : "
                            + tokenResponse.getToken());

            RestUtils.GenerateTokenTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.GenerateTokenTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.GenerateTokenTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.GenerateTokenTest.fail(
                    "Validation Failed : " + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.GenerateTokenTest.fail(
                    "Error : " + e);

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Verify login failure for invalid username using POST endpoint {string}")
    public void testCase16VerifyLoginFailureForInvalidUsernameUsingPOSTEndpoint(
            Integer testCase,
            String endpoint) {

        try {

            LoginRequestPojo request =
                    new LoginRequestPojo();

            request.setUsername("invalid_user");
            request.setPassword("83r5^_");

            String requestBody =
                    mapper.writeValueAsString(request);

            Response response =
                    RestUtils.postCreateUser(
                            endpoint,
                            requestBody);

            assertEquals(
                    "Invalid username login must return HTTP 401 but got "
                            + response.getStatusCode(),
                    401,
                    response.getStatusCode());

            RestUtils.InvalidUsernameTest.pass(
                    "Invalid Username Validation Successful");

            RestUtils.InvalidUsernameTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.InvalidUsernameTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.InvalidUsernameTest.info(
                    "Response Body : "
                            + response.asString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.InvalidUsernameTest.fail(
                    "Validation Failed : " + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.InvalidUsernameTest.fail(
                    "Error : " + e);

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Verify login failure for invalid password using POST endpoint {string}")
    public void testCase17VerifyLoginFailureForInvalidPasswordUsingPOSTEndpoint(
            Integer testCase,
            String endpoint) {

        try {

            LoginRequestPojo request =
                    new LoginRequestPojo();

            request.setUsername("mor_2314");
            request.setPassword("wrongPassword");

            String requestBody =
                    mapper.writeValueAsString(request);

            Response response =
                    RestUtils.postCreateUser(
                            endpoint,
                            requestBody);

            assertEquals(
                    "Invalid password login must return HTTP 401 but got "
                            + response.getStatusCode(),
                    401,
                    response.getStatusCode());

            RestUtils.InvalidPasswordTest.pass(
                    "Invalid Password Validation Successful");

            RestUtils.InvalidPasswordTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.InvalidPasswordTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.InvalidPasswordTest.info(
                    "Response Body : "
                            + response.asString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.InvalidPasswordTest.fail(
                    "Validation Failed : " + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.InvalidPasswordTest.fail(
                    "Error : " + e);

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Verify login failure for invalid credentials using POST endpoint {string}")
    public void testCase18VerifyLoginFailureForInvalidCredentialsUsingPOSTEndpoint(
            Integer testCase,
            String endpoint) {

        try {

            LoginRequestPojo request =
                    new LoginRequestPojo();

            request.setUsername("wrongUser");
            request.setPassword("wrongPassword");

            String requestBody =
                    mapper.writeValueAsString(request);

            Response response =
                    RestUtils.postCreateUser(
                            endpoint,
                            requestBody);

            assertEquals(
                    "Invalid credentials login must return HTTP 401 but got "
                            + response.getStatusCode(),
                    401,
                    response.getStatusCode());

            RestUtils.InvalidCredentialTest.pass(
                    "Invalid Credentials Validation Successful");

            RestUtils.InvalidCredentialTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.InvalidCredentialTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.InvalidCredentialTest.info(
                    "Response Body : "
                            + response.asString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.InvalidCredentialTest.fail(
                    "Validation Failed : " + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.InvalidCredentialTest.fail(
                    "Error : " + e);

            throw new RuntimeException(e);
        }
    }
}
