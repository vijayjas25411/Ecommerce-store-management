package utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.gherkin.model.Scenario;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import io.cucumber.java.Before;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;

public class RestUtils {
    public static ExtentReports extent = new ExtentReports();
    public static ExtentSparkReporter Sparkreport = new ExtentSparkReporter("index.html");
    public static Scenario scenario;

    public static final Map<String, ExtentTest> REPORT_NODES =
            new HashMap<>();


    // USER TESTS Managemen Test

    public static ExtentTest UserManagementModule;

    public static ExtentTest GetUserTest;
    public static ExtentTest GetSingleUserTest;
    public static ExtentTest PostUserTest;
    public static ExtentTest PutUserTest;
    public static ExtentTest PatchUserTest;
    public static ExtentTest DeleteUserTest;


    // PRODUCT TESTS
    public static ExtentTest ProductManagementModule;


    public static ExtentTest GetProductTest;
    public static ExtentTest GetCategoryProductTest;
    public static ExtentTest PostProductTest;
    public static ExtentTest PutProductTest;
    public static ExtentTest PatchProductTest;
    public static ExtentTest DeleteProductTest;

    // Cart test

    public static ExtentTest CartManagementModule;

    public static ExtentTest CreateCartTest;
    public static ExtentTest GetAllCartTest;


    // Authentication
    public static ExtentTest AuthenticationAPI;

    public static ExtentTest GenerateTokenTest;
    public static ExtentTest InvalidUsernameTest;
    public static ExtentTest InvalidPasswordTest;
    public static ExtentTest InvalidCredentialTest;


    //JsonHolder

    // JSON PlaceHolder API

    public static ExtentTest JSONPlaceHolderAPI;

    public static ExtentTest GetAllUsersJsonTest;
    public static ExtentTest GetSingleUserJsonTest;
    public static ExtentTest GetPostsByUserTest;
    public static ExtentTest CreatePostTest;
    public static ExtentTest GetCommentsTest;
    public static ExtentTest PaginationTest;

    // Error Handling

    public static ExtentTest ErrorHandlingAPI;

    public static ExtentTest InvalidUserTest;
    public static ExtentTest InvalidEndpointTest;
    public static ExtentTest InvalidPayloadTest;


    // Performance Testing

    public static ExtentTest PerformanceTestingAPI;

    public static ExtentTest UsersResponseTimeTest;
    public static ExtentTest PostsResponseTimeTest;
    public static ExtentTest ResponseSizeValidationTest;

    private static final String BASE_URL = "https://fakestoreapi.com";

    public static final String JSONPLACEHOLDER_BASE_URL =
            "https://jsonplaceholder.typicode.com";

    // Get ALL USERS
    public static Response getALL(String endpoint) {
        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(BASE_URL)
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract().response();

        TestResultTracker.remember(response);

        return response;

    }


    // GET SINGLE USER
    public static Response getSingleUser(String endpoint) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(BASE_URL)
                .when()
                .get(endpoint)
                .then()
                .log().all()
                .extract().response();

        TestResultTracker.remember(response);

        return response;

    }

    // Post Create User

    public static Response postCreateUser(String endpoint, String requestBody) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .log().all()
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }

    //  Cart Management API
    public static Response postCreateCart(String endpoint, String requestBody) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .log().all()
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .log().all()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }


    public static Response putUpdateUser(String endpoint, String requestBody) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .log().all()
                .body(requestBody)
                .when()
                .put(endpoint)
                .then()
                .log().all()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }

    public static Response PatchUpdateUser(String endpoint, String requestBody) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .log().all()
                .body(requestBody)
                .when()
                .patch(endpoint)
                .then()
                .log().all()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }

    public static Response deleteUser(String endpoint) {
        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(BASE_URL)
                .header("Content-Type", "application/json")
                .when()
                .delete(endpoint)
                .then()
                .log().all()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }


    public static Response postRequest(String endpoint,
                                       Object requestBody) {

        Response response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }

    //  J
    public static Response getAllUsersJson(
            String endpoint) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(JSONPLACEHOLDER_BASE_URL)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }
    //
    public static Response getSingleUserJson(
            String endpoint) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(JSONPLACEHOLDER_BASE_URL)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }
    public static Response getPostsByUser(
            String endpoint) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(JSONPLACEHOLDER_BASE_URL)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }
    public static Response postNewPost(
            String endpoint,
            String requestBody) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(JSONPLACEHOLDER_BASE_URL)
                .header("Content-Type",
                        "application/json")
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }

    public static Response getComments(
            String endpoint) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(JSONPLACEHOLDER_BASE_URL)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }

    public static Response getPaginationData(
            String endpoint) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(JSONPLACEHOLDER_BASE_URL)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }

    public static Response getJsonPlaceholder(
            String endpoint) {

        Response response = given()
                .relaxedHTTPSValidation()
                .baseUri(JSONPLACEHOLDER_BASE_URL)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();

        TestResultTracker.remember(response);

        return response;
    }


    public static void createReport() throws IOException, IOException {

        CSVReportGenerator.prepareRun();

        final File CONF = new File("src/test/resources/spark-config.xml");
        ExtentSparkReporter Sparkreport = new ExtentSparkReporter("target/APIReport.html");
        Sparkreport.loadXMLConfig(String.valueOf(CONF));
        extent.attachReporter(Sparkreport);
        // USER MANAGEMENT MODULE

        UserManagementModule =
                extent.createTest("User Management & Authentication API");


        GetUserTest =
                UserManagementModule.createNode(
                        "TC-001 | Retrieve All Users");

        GetSingleUserTest =
                UserManagementModule.createNode(
                        "TC-002 | Retrieve User By ID");

        PostUserTest =
                UserManagementModule.createNode(
                        "TC-003 | Create New User");

        PutUserTest =
                UserManagementModule.createNode(
                        "TC-004 | Update User");

        PatchUserTest =
                UserManagementModule.createNode(
                        "TC-005 | Partial User Update");

        DeleteUserTest =
                UserManagementModule.createNode(
                        "TC-006 | Delete User");


        ProductManagementModule = extent.createTest("PRODUCT MANAGEMENT");
        GetProductTest =
                ProductManagementModule.createNode(
                        "TC-007 | Retrieve All Products");

        GetCategoryProductTest =
                ProductManagementModule.createNode(
                        "TC-008 | Retrieve Products By Category");

        PostProductTest =
                ProductManagementModule.createNode(
                        "TC-009 | Create New Product");

        PutProductTest =
                ProductManagementModule.createNode(
                        "TC-010 | Update Existing Product");

        PatchProductTest =
                ProductManagementModule.createNode(
                        "TC-011 | Partial Product Update");

        DeleteProductTest =
                ProductManagementModule.createNode(
                        "TC-012 | Delete Product");

        CartManagementModule =
                extent.createTest(
                        "CART MANAGEMENT API");

        CreateCartTest =
                CartManagementModule.createNode(
                        "TC-013 | Create New Cart");

        GetAllCartTest =
                CartManagementModule.createNode(
                        "TC-014 | Retrieve All Carts");

        // Authentication Management

        AuthenticationAPI =
                extent.createTest("AUTHENTICATION MANAGEMENT API");

        GenerateTokenTest =
                AuthenticationAPI.createNode(
                        "TC-015 | Generate Authentication Token");

        InvalidUsernameTest =
                AuthenticationAPI.createNode(
                        "TC-016 | Invalid Username Login");

        InvalidPasswordTest =
                AuthenticationAPI.createNode(
                        "TC-017 | Invalid Password Login");

        InvalidCredentialTest =
                AuthenticationAPI.createNode(
                        "TC-018 | Invalid Username And Password Login");
        // JSON PlaceHolder API

        JSONPlaceHolderAPI =
                extent.createTest(
                        "JSON PLACEHOLDER API TESTING");

        GetAllUsersJsonTest =
                JSONPlaceHolderAPI.createNode(
                        "TC-019 | GET All Users");

        GetSingleUserJsonTest =
                JSONPlaceHolderAPI.createNode(
                        "TC-020 | GET Single User");

        GetPostsByUserTest =
                JSONPlaceHolderAPI.createNode(
                        "TC-021 | GET Posts By User");

        CreatePostTest =
                JSONPlaceHolderAPI.createNode(
                        "TC-022 | POST New Post");

        GetCommentsTest =
                JSONPlaceHolderAPI.createNode(
                        "TC-023 | GET Comments By Post Id");

        PaginationTest =
                JSONPlaceHolderAPI.createNode(
                        "TC-024 | Pagination Test");

        ErrorHandlingAPI =
                extent.createTest(
                        "ERROR HANDLING API");

        InvalidUserTest =
                ErrorHandlingAPI.createNode(
                        "TC-025 | Non Existent User");

        InvalidEndpointTest =
                ErrorHandlingAPI.createNode(
                        "TC-026 | Invalid Endpoint");

        InvalidPayloadTest =
                ErrorHandlingAPI.createNode(
                        "TC-027 | Invalid Payload");

        PerformanceTestingAPI =
                extent.createTest(
                        "PERFORMANCE TESTING API");

        UsersResponseTimeTest =
                PerformanceTestingAPI.createNode(
                        "TC-028 | Users Response Time Validation");

        PostsResponseTimeTest =
                PerformanceTestingAPI.createNode(
                        "TC-029 | Posts Response Time Validation");

        ResponseSizeValidationTest =
                PerformanceTestingAPI.createNode(
                        "TC-030 | Response Size And Performance Validation");

        registerReportNodes();

    }

    private static void registerReportNodes() {

        REPORT_NODES.put("TC-001", GetUserTest);
        REPORT_NODES.put("TC-002", GetSingleUserTest);
        REPORT_NODES.put("TC-003", PostUserTest);
        REPORT_NODES.put("TC-004", PutUserTest);
        REPORT_NODES.put("TC-005", PatchUserTest);
        REPORT_NODES.put("TC-006", DeleteUserTest);
        REPORT_NODES.put("TC-007", GetProductTest);
        REPORT_NODES.put("TC-008", GetCategoryProductTest);
        REPORT_NODES.put("TC-009", PostProductTest);
        REPORT_NODES.put("TC-010", PutProductTest);
        REPORT_NODES.put("TC-011", PatchProductTest);
        REPORT_NODES.put("TC-012", DeleteProductTest);
        REPORT_NODES.put("TC-013", CreateCartTest);
        REPORT_NODES.put("TC-014", GetAllCartTest);
        REPORT_NODES.put("TC-015", GenerateTokenTest);
        REPORT_NODES.put("TC-016", InvalidUsernameTest);
        REPORT_NODES.put("TC-017", InvalidPasswordTest);
        REPORT_NODES.put("TC-018", InvalidCredentialTest);
        REPORT_NODES.put("TC-019", GetAllUsersJsonTest);
        REPORT_NODES.put("TC-020", GetSingleUserJsonTest);
        REPORT_NODES.put("TC-021", GetPostsByUserTest);
        REPORT_NODES.put("TC-022", CreatePostTest);
        REPORT_NODES.put("TC-023", GetCommentsTest);
        REPORT_NODES.put("TC-024", PaginationTest);
        REPORT_NODES.put("TC-025", InvalidUserTest);
        REPORT_NODES.put("TC-026", InvalidEndpointTest);
        REPORT_NODES.put("TC-027", InvalidPayloadTest);
        REPORT_NODES.put("TC-028", UsersResponseTimeTest);
        REPORT_NODES.put("TC-029", PostsResponseTimeTest);
        REPORT_NODES.put("TC-030", ResponseSizeValidationTest);
    }

    public static ExtentTest getReportNode(String testCaseId) {

        return REPORT_NODES.get(testCaseId);
    }

    public static void report() throws InterruptedException {


        extent.flush();

        CSVReportGenerator.flush();
    }

    @Before
    public void setup(io.cucumber.java.Scenario scenario) {

        scenario.log("log generated");

    }
}



