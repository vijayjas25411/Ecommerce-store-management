package StepDefinition;

import PojoClasses.JSONPlaceHolderAPI.Request.InvalidPayloadRequestPayloads;
import PojoClasses.JSONPlaceHolderAPI.Response.InvalidPayloadResponsePayloads;

import com.fasterxml.jackson.databind.ObjectMapper;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;

import utilities.FileReadersUtils;
import utilities.RestUtils;
import utilities.TestResultTracker;

import static org.junit.Assert.assertTrue;

public class ErrorHandlingAPIStepDef {

    private final ObjectMapper mapper =
            new ObjectMapper();

    @Given("TestCase {int}: Get non-existent user using endpoint {string}")
    public void test_case_get_non_existent_user_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getJsonPlaceholder(
                            endpoint);

            assertTrue(
                    "Non-existent user request must return HTTP 404 but got "
                            + response.getStatusCode(),
                    response.getStatusCode() == 404);

            RestUtils.InvalidUserTest.pass(
                    "Non Existent User Validation Successful");

            RestUtils.InvalidUserTest.info(
                    "Endpoint : "
                            + endpoint);

            RestUtils.InvalidUserTest.info(
                    "Expected Status Code : 404");

            RestUtils.InvalidUserTest.info(
                    "Actual Status Code : "
                            + response.getStatusCode());

            RestUtils.InvalidUserTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.InvalidUserTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.InvalidUserTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.InvalidUserTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Get invalid endpoint using endpoint {string}")
    public void test_case_get_invalid_endpoint_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getJsonPlaceholder(
                            endpoint);

            assertTrue(
                    "Invalid endpoint request must return HTTP 404 but got "
                            + response.getStatusCode(),
                    response.getStatusCode() == 404);

            RestUtils.InvalidEndpointTest.pass(
                    "Invalid Endpoint Validation Successful");

            RestUtils.InvalidEndpointTest.info(
                    "Endpoint : "
                            + endpoint);

            RestUtils.InvalidEndpointTest.info(
                    "Expected Status Code : 404");

            RestUtils.InvalidEndpointTest.info(
                    "Actual Status Code : "
                            + response.getStatusCode());

            RestUtils.InvalidEndpointTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.InvalidEndpointTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.InvalidEndpointTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.InvalidEndpointTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Create post with invalid payload using POST endpoint {string}")
    public void test_case_create_post_with_invalid_payload_using_post_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            FileReadersUtils fileReaders =
                    new FileReadersUtils();

            String requestBody =
                    fileReaders.extractResource(
                            "JSONPlaceHolderAPITestingJsonFolder/InvalidPayloadRequest.json");

            InvalidPayloadRequestPayloads request =
                    mapper.readValue(
                            requestBody,
                            InvalidPayloadRequestPayloads.class);

            String updatedRequest =
                    mapper.writeValueAsString(
                            request);

            Response response =
                    RestUtils.postNewPost(
                            endpoint,
                            updatedRequest);

            assertTrue(
                    "POST with invalid payload must return HTTP 200 or 201 but got "
                            + response.getStatusCode(),
                    response.getStatusCode() == 201
                            || response.getStatusCode() == 200);

            InvalidPayloadResponsePayloads payload =
                    response.getBody()
                            .as(
                                    InvalidPayloadResponsePayloads.class);

            RestUtils.InvalidPayloadTest.pass(
                    "Invalid Payload Scenario Executed Successfully");

            RestUtils.InvalidPayloadTest.info(
                    "Name : "
                            + payload.getName());

            RestUtils.InvalidPayloadTest.info(
                    "Email : "
                            + payload.getEmail());

            RestUtils.InvalidPayloadTest.info(
                    "Generated Id : "
                            + payload.getId());

            RestUtils.InvalidPayloadTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.InvalidPayloadTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.InvalidPayloadTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.InvalidPayloadTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.InvalidPayloadTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
        }
    }
}
