package StepDefinition;

import PojoClasses.CartManagementAPI.Request.CreateCartRequestPayloads;
import PojoClasses.CartManagementAPI.Response.CreateCartResponsePayloads;
import com.aventstack.extentreports.Status;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;
import utilities.FileReadersUtils;
import utilities.RestUtils;
import utilities.TestResultTracker;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class CartManagementAPIStepDef {

    private final ObjectMapper mapper =
            new ObjectMapper();

    @Given("TestCase {int}: Create new cart using POST endpoint {string}")
    public void test_case_create_new_cart_using_post_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            FileReadersUtils fileReaders =
                    new FileReadersUtils();

            String requestBody =
                    fileReaders.extractResource(
                            "CartManagementAPITesingJsonFolders/GetAllCartRequest.json");

            // Serialization

            CreateCartRequestPayloads cartRequest =
                    mapper.readValue(
                            requestBody,
                            CreateCartRequestPayloads.class);

            Response response =
                    RestUtils.postCreateCart(
                            endpoint,
                            requestBody);

            assertTrue(
                    "POST Create Cart must return HTTP 200 or 201 but got "
                            + response.getStatusCode(),
                    response.getStatusCode() == 200
                            || response.getStatusCode() == 201);

            // Deserialization

            CreateCartResponsePayloads cartResponse =
                    response.getBody()
                            .as(CreateCartResponsePayloads.class);

            assertTrue(
                    "Created cart id must be a positive value but was "
                            + cartResponse.getId(),
                    cartResponse.getId() > 0);

            System.out.println(
                    "CREATE CART Status : "
                            + response.getStatusCode());

            RestUtils.CreateCartTest.log(
                    Status.PASS,
                    "Create Cart Successful");

            RestUtils.CreateCartTest.info(
                    "Endpoint : "
                            + endpoint);

            RestUtils.CreateCartTest.info(
                    "User Id : "
                            + cartResponse.getUserId());

            RestUtils.CreateCartTest.info(
                    "Cart Id : "
                            + cartResponse.getId());

            RestUtils.CreateCartTest.info(
                    "Date : "
                            + cartResponse.getDate());

            RestUtils.CreateCartTest.info(
                    "Product Id : "
                            + cartResponse.getProducts()
                            .get(0)
                            .getProductId());

            RestUtils.CreateCartTest.info(
                    "Quantity : "
                            + cartResponse.getProducts()
                            .get(0)
                            .getQuantity());

            RestUtils.CreateCartTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.CreateCartTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.CreateCartTest.info(
                    "Request Body : "
                            + requestBody);

            RestUtils.CreateCartTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.CreateCartTest.log(
                    Status.FAIL,
                    "Validation Failed : "
                            + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.CreateCartTest.log(
                    Status.FAIL,
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Get all carts using GET endpoint {string}")
    public void test_case_get_all_carts_using_get_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getALL(endpoint);

            assertEquals(
                    "GET All Carts must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            CreateCartResponsePayloads[] carts =
                    response.getBody()
                            .as(
                                    CreateCartResponsePayloads[].class);

            assertTrue(
                    "GET All Carts must return at least one cart but returned "
                            + carts.length,
                    carts.length > 0);

            System.out.println(
                    "GET ALL CARTS Status : "
                            + response.getStatusCode());

            RestUtils.GetAllCartTest.log(
                    Status.PASS,
                    "GET All Carts Successful");

            RestUtils.GetAllCartTest.info(
                    "Endpoint : "
                            + endpoint);

            RestUtils.GetAllCartTest.info(
                    "Total Carts : "
                            + carts.length);

            RestUtils.GetAllCartTest.info(
                    "Cart Id : "
                            + carts[0].getId());

            RestUtils.GetAllCartTest.info(
                    "User Id : "
                            + carts[0].getUserId());

            RestUtils.GetAllCartTest.info(
                    "Date : "
                            + carts[0].getDate());

            RestUtils.GetAllCartTest.info(
                    "Product Id : "
                            + carts[0]
                            .getProducts()
                            .get(0)
                            .getProductId());

            RestUtils.GetAllCartTest.info(
                    "Quantity : "
                            + carts[0]
                            .getProducts()
                            .get(0)
                            .getQuantity());

            RestUtils.GetAllCartTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.GetAllCartTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.GetAllCartTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.GetAllCartTest.fail(
                    "Validation Failed : "
                    + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.GetAllCartTest.fail(
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
        }
    }
}
