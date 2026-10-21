package utilities;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CSVReportGenerator {

    public static final String CSV_FILE = "test-reports/TestExecutionResults.csv";

    static final String CSV_HEADER =
            "RunId,TestCaseId,ModuleName,Scenario,Description,HttpMethod,Endpoint,"
                    + "ExpectedStatusCode,ActualStatusCode,ResponseTimeMs,Status,ErrorMessage,Timestamp";

    private static final Map<String, ExecutionResult> RESULT_MAP =
            new LinkedHashMap<>();

    private static final Map<String, List<ExecutionResult>> SCENARIO_STEPS =
            new LinkedHashMap<>();

    private CSVReportGenerator() {
    }

    public static synchronized void prepareRun() {

        RESULT_MAP.clear();
        SCENARIO_STEPS.clear();

        TestResultTracker.newRun();

        for (ExecutionResult result : TestCaseCatalogue.buildCatalogue()) {

            RESULT_MAP.put(result.getTestCaseId(), result);
        }

        for (String scenarioName : scenarioNames()) {

            List<ExecutionResult> steps = new ArrayList<>();

            for (ExecutionResult result : RESULT_MAP.values()) {
                if (result.getScenario().equals(scenarioName)) {
                    steps.add(result);
                }
            }

            SCENARIO_STEPS.put(scenarioName, steps);
        }
    }

    public static synchronized List<ExecutionResult> getScenarioSteps(
            String scenarioName) {

        return SCENARIO_STEPS.get(scenarioName);
    }

    public static synchronized void recordStepResult(
            ExecutionResult result) {

        RESULT_MAP.put(result.getTestCaseId(), result);
    }

    public static synchronized ExecutionResult buildResult(
            ExecutionResult template,
            Integer actualStatus,
            Long responseTimeMs,
            String status,
            String errorMessage) {

        return template.toBuilder()
                .runId(TestResultTracker.getRunId())
                .actualStatus(actualStatus)
                .responseTimeMs(responseTimeMs)
                .status(status)
                .errorMessage(errorMessage)
                .executionTimestamp(TestResultTracker.now())
                .build();
    }

    public static synchronized List<ExecutionResult> currentResults() {

        return new ArrayList<>(RESULT_MAP.values());
    }

    public static synchronized void flush() {

        writeCsv();
        printSummary();
    }

    private static List<String> scenarioNames() {
        List<String> names = new ArrayList<>();
        for (ExecutionResult result : RESULT_MAP.values()) {
            if (!names.contains(result.getScenario())) {
                names.add(result.getScenario());
            }
        }
        return names;
    }

    private static void writeCsv() {

        try {

            Path csvPath =
                    Paths.get(CSV_FILE).toAbsolutePath();

            File parentFile =
                    csvPath.toFile().getParentFile();

            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }

            StringBuilder output = new StringBuilder();

            if (!csvPath.toFile().exists() || csvPath.toFile().length() == 0) {
                output.append(CSV_HEADER)
                        .append(System.lineSeparator());
            }

            for (ExecutionResult result : RESULT_MAP.values()) {
                output.append(toCsvRow(result))
                        .append(System.lineSeparator());
            }

            Files.write(
                    csvPath,
                    output.toString()
                            .getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);

            System.out.println(
                    "CSV report appended : "
                            + csvPath);

        } catch (IOException e) {

            System.out.println(
                    "CSV report generation failed : "
                            + e.getMessage());
        }
    }

    private static String toCsvRow(ExecutionResult result) {

        String runId =
                result.getRunId() == null || result.getRunId().isEmpty()
                        ? TestResultTracker.getRunId()
                        : result.getRunId();

        String timestamp =
                result.getExecutionTimestamp() == null
                        || result.getExecutionTimestamp().isEmpty()
                        ? TestResultTracker.now()
                        : result.getExecutionTimestamp();

        return String.join(
                ",",
                escape(runId),
                escape(result.getTestCaseId()),
                escape(result.getModuleName()),
                escape(result.getScenario()),
                escape(result.getDescription()),
                escape(result.getHttpMethod()),
                escape(result.getEndpoint()),
                escape(result.getExpectedStatus()),
                result.getActualStatus() == null
                        ? ""
                        : String.valueOf(result.getActualStatus()),
                result.getResponseTimeMs() == null
                        ? ""
                        : String.valueOf(result.getResponseTimeMs()),
                escape(result.getStatus()),
                escape(result.getErrorMessage()),
                escape(timestamp));
    }

    private static String escape(String value) {

        if (value == null) {
            return "";
        }

        if (value.contains(",")
                || value.contains("\"")
                || value.contains("\n")
                || value.contains("\r")) {

            return "\""
                    + value.replace("\"", "\"\"")
                    + "\"";
        }

        return value;
    }

    private static void printSummary() {

        int total = 0;
        int passed = 0;
        int failed = 0;
        int skipped = 0;

        for (ExecutionResult result : RESULT_MAP.values()) {

            total++;

            if (TestCaseCatalogue.STATUS_PASSED.equals(result.getStatus())) {
                passed++;
            } else if (TestCaseCatalogue.STATUS_FAILED.equals(result.getStatus())) {
                failed++;
            } else {
                skipped++;
            }
        }

        System.out.println(
                "CSV Execution Summary -> Total : "
                        + total
                        + " | Passed : "
                        + passed
                        + " | Failed : "
                        + failed
                        + " | Skipped : "
                        + skipped);
    }
}
