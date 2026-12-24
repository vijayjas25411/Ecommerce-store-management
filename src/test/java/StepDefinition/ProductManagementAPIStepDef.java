package StepDefinition;

import PojoClasses.ProductManagementAPI.Response.Root;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;
import utilities.RestUtils;
import utilities.TestResultTracker;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class ProductManagementAPIStepDef {


    @Given("TestCase {int}: Get all products using endpoint {string}")
    public void test_case_get_all_products_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getALL(endpoint);

            assertEquals(
                    "GET All Products must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode()
                    );

            Root[] products =
                    response.getBody()
                            .as(Root[].class);

            assertTrue(
                    "GET All Products must return at least one product but returned "
                            + products.length,
                    products.length > 0);

            System.out.println(
                    "GET ALL PRODUCTS Status : "
                            + response.getStatusCode());

            RestUtils.GetProductTest.log(
                    Status.PASS,
                    "GET All Products Successful");

            RestUtils.GetProductTest.info(
                    "Endpoint : " + endpoint);

            RestUtils.GetProductTest.info(
                    "Title : "
                            + products[0].getTitle());

            RestUtils.GetProductTest.info(
                    "Price : "
                            + products[0].getPrice());

            RestUtils.GetProductTest.info(
                    "Category : "
                            + products[0].getCategory());

            RestUtils.GetProductTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.GetProductTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.GetProductTest.info(
                    "Image URL : "
                            + products[0].getImage());

            RestUtils.GetProductTest.info(
                    "Total Products Returned : "
                            + products.length);

            RestUtils.GetProductTest.pass(
                    "Product Count Validation Passed");

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.GetProductTest.log(
                    Status.FAIL,
                    "Validation Failed : " + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.GetProductTest.log(
                    Status.FAIL,
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Get products by category using endpoint {string}")
    public void test_case_get_products_by_category_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.getALL(endpoint);

            assertEquals(
                    "GET Products By Category must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            Root[] products =
                    response.getBody()
                            .as(Root[].class);

            assertTrue(
                    "GET Products By Category must return at least one product but returned "
                            + products.length,
                    products.length > 0);

            System.out.println(
                    "GET PRODUCTS BY CATEGORY Status : "
                            + response.getStatusCode());

            System.out.println(
                    "Title : "
                            + products[0].getTitle());

            System.out.println(
                    "Price : "
                            + products[0].getPrice());

            System.out.println(
                    "Category : "
                            + products[0].getCategory());

            System.out.println(
                    "Image URL : "
                            + products[0].getImage());

            RestUtils.GetCategoryProductTest.log(
                    Status.PASS,
                    "GET Products By Category Successful");

            RestUtils.GetCategoryProductTest.info(
                    "Endpoint : " + endpoint);

            RestUtils.GetCategoryProductTest.info(
                    "Title : "
                            + products[0].getTitle());

            RestUtils.GetCategoryProductTest.info(
                    "Price : "
                            + products[0].getPrice());

            RestUtils.GetCategoryProductTest.info(
                    "Category : "
                            + products[0].getCategory());

            RestUtils.GetCategoryProductTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.GetCategoryProductTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.GetCategoryProductTest.info(
                    "Image URL : "
                            + products[0].getImage());

            RestUtils.GetCategoryProductTest.info(
                    "Response Body : "
                            + response.asPrettyString());

            assertTrue(
                    "Expected Category : jewelery but got : "
                            + products[0].getCategory(),
                    "jewelery".equalsIgnoreCase(
                            products[0].getCategory()));

            RestUtils.GetCategoryProductTest.pass(
                    "Category Validation Passed");

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.GetCategoryProductTest.log(
                    Status.FAIL,
                    "Validation Failed : " + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.GetCategoryProductTest.log(
                    Status.FAIL,
                    "Error : "
                            + e.toString());

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Create product using endpoint {string}")
    public void test_case_create_product_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            String requestBody = """
                    {
                      "title":"MacBook Pro M3",
                      "price":1999.99,
                      "description":"Apple Laptop",
                      "image":"https://i.pravatar.cc",
                      "category":"electronics"
                    }
                    """;

            Response response =
                    RestUtils.postCreateUser(
                            endpoint,
                            requestBody);

            assertTrue(
                    "POST Create Product must return HTTP 200 or 201 but got "
                            + response.getStatusCode(),
                    response.getStatusCode() == 200
                            || response.getStatusCode() == 201);

            Root product =
                    response.getBody()
                            .as(Root.class);

            RestUtils.PostProductTest.pass(
                    "Create Product Successful");

            RestUtils.PostProductTest.info(
                    "Endpoint : " + endpoint);

            RestUtils.PostProductTest.info(
                    "Title : " + product.getTitle());

            RestUtils.PostProductTest.info(
                    "Price : " + product.getPrice());

            RestUtils.PostProductTest.info(
                    "Category : "
                            + product.getCategory());

            RestUtils.PostProductTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.PostProductTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.PostProductTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.PostProductTest.fail(
                    "Validation Failed : " + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.PostProductTest.fail(
                    "Error : " + e.toString());

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Update product using endpoint {string}")
    public void test_case_update_product_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            String requestBody = """
                    {
                      "title":"Updated MacBook Pro",
                      "price":2499.99,
                      "category":"electronics"
                    }
                    """;

            Response response =
                    RestUtils.putUpdateUser(
                            endpoint,
                            requestBody);

            assertEquals(
                    "PUT Update Product must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            Root product =
                    response.getBody()
                            .as(Root.class);

            RestUtils.PutProductTest.pass(
                    "Update Product Successful");

            RestUtils.PutProductTest.info(
                    "Updated Title : "
                            + product.getTitle());

            RestUtils.PutProductTest.info(
                    "Updated Price : "
                            + product.getPrice());

            RestUtils.PutProductTest.info(
                    "Category : "
                            + product.getCategory());

            RestUtils.PutProductTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.PutProductTest.info(
                    "Response Time : "
                            + response.time() + " ms");

            RestUtils.PutProductTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.PutProductTest.fail(
                    "Validation Failed : " + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.PutProductTest.fail(
                    "Error : " + e.toString());

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Patch product using endpoint {string}")
    public void test_case_patch_product_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            String requestBody = """
                    {
                      "price":2999
                    }
                    """;

            Response response =
                    RestUtils.PatchUpdateUser(
                            endpoint,
                            requestBody);

            assertEquals(
                    "PATCH Product must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            Root product =
                    response.getBody()
                            .as(Root.class);

            RestUtils.PatchProductTest.pass(
                    "Patch Product Successful");

            RestUtils.PatchProductTest.info(
                    "Patched Price : "
                            + product.getPrice());

            RestUtils.PatchProductTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.PatchProductTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.PatchProductTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.PatchProductTest.fail(
                    "Validation Failed : " + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.PatchProductTest.fail(
                    "Error : " + e.toString());

            throw new RuntimeException(e);
        }
    }

    @And("TestCase {int}: Delete product using endpoint {string}")
    public void test_case_delete_product_using_endpoint(
            Integer testCase,
            String endpoint) {

        try {

            Response response =
                    RestUtils.deleteUser(endpoint);

            assertEquals(
                    "DELETE Product must return HTTP 200 but got "
                            + response.getStatusCode(),
                    200,
                    response.getStatusCode());

            RestUtils.DeleteProductTest.pass(
                    "Delete Product Successful");

            RestUtils.DeleteProductTest.info(
                    "Endpoint : "
                            + endpoint);

            RestUtils.DeleteProductTest.info(
                    "Status Code : "
                            + response.getStatusCode());

            RestUtils.DeleteProductTest.info(
                    "Response Time : "
                            + response.time()
                            + " ms");

            RestUtils.DeleteProductTest.info(
                    "Response Body : "
                            + response.asPrettyString());

        } catch (AssertionError e) {

            TestResultTracker.rememberFailure(e.getMessage());

            RestUtils.DeleteProductTest.fail(
                    "Validation Failed : " + e.getMessage());

            throw e;

        } catch (Exception e) {

            RestUtils.DeleteProductTest.fail(
                    "Error : " + e.toString());

            throw new RuntimeException(e);
        }
    }

}
