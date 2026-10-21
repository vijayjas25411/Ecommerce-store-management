package StepDefinition;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.restassured.response.Response;
import utilities.CSVReportGenerator;
import utilities.ExecutionResult;
import utilities.TestResultTracker;
import utilities.TestCaseCatalogue;
import utilities.ai.AIAnalyzer;

import java.util.List;

public class CsvReportingHooks {

    private ThreadLocal<Integer> stepIndex = new ThreadLocal<>();

    @Before
    public void beforeScenario(Scenario scenario) {

        stepIndex.set(0);

        TestResultTracker.clearThreadData();
    }

    @AfterStep
    public void afterStep(Scenario scenario) {

        List<ExecutionResult> steps =
                CSVReportGenerator.getScenarioSteps(
                        scenario.getName());

        int index = stepIndex.get();

        if (steps != null && index < steps.size()) {

            recordCase(
                    steps,
                    index,
                    scenario);
        }

        stepIndex.set(index + 1);

        TestResultTracker.clearThreadData();
    }

    @After
    public void afterScenario(Scenario scenario) {

        stepIndex.remove();

        TestResultTracker.clearThreadData();
    }

    private void recordCase(
            List<ExecutionResult> steps,
            int index,
            Scenario scenario) {

        ExecutionResult template =
                steps.get(index);

        Response response =
                TestResultTracker.lastResponse();

        Integer actualStatus = null;
        Long responseTime = null;

        if (response != null) {

            actualStatus =
                    response.getStatusCode();

            responseTime =
                    response.time();
        }

        String status;
        String errorMessage;

        if (scenario.isFailed()) {

            status =
                    TestCaseCatalogue.STATUS_FAILED;

            errorMessage =
                    buildFailureMessage(
                            template,
                            actualStatus,
                            responseTime);

        } else {

            status =
                    TestCaseCatalogue.STATUS_PASSED;

            errorMessage =
                    "";
        }

        ExecutionResult result =
                CSVReportGenerator.buildResult(
                        template,
                        actualStatus,
                        responseTime,
                        status,
                        errorMessage);

        CSVReportGenerator.recordStepResult(
                result);

        if (TestCaseCatalogue.STATUS_FAILED
                .equals(result.getStatus())) {

            AIAnalyzer.analyzeFailure(
                    result,
                    response);
        }
    }

    private String buildFailureMessage(
            ExecutionResult template,
            Integer actualStatus,
            Long responseTime) {

        String assertionMessage =
                TestResultTracker.lastFailureMessage();

        if (assertionMessage != null
                && !assertionMessage.trim().isEmpty()) {

            return assertionMessage
                    + " (details : index.html)";
        }

        if (actualStatus == null) {

            return "Step failed before HTTP request completed"
                    + " (details : index.html)";
        }

        return "Step failed during validation : HTTP status "
                + actualStatus
                + " (expected "
                + template.getExpectedStatus()
                + "), response time "
                + responseTime
                + " ms (assertion details : index.html)";
    }
}
