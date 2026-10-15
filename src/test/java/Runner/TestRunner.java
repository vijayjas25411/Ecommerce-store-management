package Runner;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.junit.runner.RunWith;
import org.junit.runner.notification.Failure;
import org.testng.ITestResult;
import utilities.RestUtils;

import static utilities.RestUtils.*;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/Features",
        glue = "StepDefinition",
        plugin = {
                "pretty",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        }
)
public class TestRunner {

    public static ExtentTest features;
    public static ExtentTest logger;

    @BeforeClass
    public static void intiReport() throws Exception {

        Sparkreport.config().setTheme(Theme.DARK);
        Sparkreport.config().setDocumentTitle("SBIB Automation Report");
        Sparkreport.config().setReportName("SBIB Automation Report");

        extent.attachReporter(Sparkreport);

        RestAssured.defaultParser = Parser.JSON;

        RestUtils.createReport();
    }

    @AfterClass
    public static void endTest() throws Exception {

        RestUtils.report();
    }

    public static void createFeature(String featureName) {

        features = extent.createTest(featureName);
    }

    public static void scenario(String stepName) {

        logger = features.createNode(stepName);
    }

    public void onTestStart(ITestResult result) {

        // Optional
    }

    public void onTestSuccess(ITestResult result) {

        GetUserTest.log(
                Status.PASS,
                "Test Passed");
    }

    public void onTestFailure(ITestResult result) {

        GetUserTest.fail(
                result.getThrowable());
    }

    public static void executeTests() {

        try {

            System.out.println(
                    "Starting the Cucumber Runner...");

            Result result =
                    JUnitCore.runClasses(
                            TestRunner.class);

            if (result.wasSuccessful()) {

                System.out.println(
                        "Tests executed successfully!");

            } else {

                System.out.println(
                        "Tests failed!");

                for (Failure failure : result.getFailures()) {

                    System.out.println(
                            "Failure : "
                                    + failure);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();

            System.out.println(
                    "Error executing tests : "
                            + e.getMessage());
        }
    }
}