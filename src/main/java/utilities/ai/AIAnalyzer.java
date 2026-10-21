package utilities.ai;

import io.restassured.response.Response;

import utilities.ExecutionResult;
import utilities.RestUtils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

public class AIAnalyzer {

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static final String AI_STATUS_ANALYZED = "ANALYZED";

    private static final String AI_STATUS_UNAVAILABLE = "AI_UNAVAILABLE";

    private static final String SYSTEM_PROMPT =
            "You are an expert API test automation failure analyst. "
                    + "You receive the context of a failed REST API test case "
                    + "(test metadata, HTTP status codes, error message and a "
                    + "sanitized excerpt of the API response). "
                    + "Respond ONLY with a compact JSON object and nothing else, "
                    + "using exactly these keys: "
                    + "\"failureReason\" (one clear sentence describing why the test failed), "
                    + "\"rootCause\" (probable root cause in one clear sentence), "
                    + "\"failureCategory\" (exactly one of: AUTH, DATA, ASSERTION, NETWORK, "
                    + "SERVER, TIMEOUT, PERFORMANCE, CONFIG, UNKNOWN), "
                    + "\"suggestedDebugSteps\" (an array of 3 to 5 short actionable steps).";

    private AIAnalyzer() {
    }

    public static void analyzeFailure(
            ExecutionResult failedResult,
            Response response) {

        if (!AIConfig.isEnabled()) {
            return;
        }

        try {

            runAnalysis(failedResult, response);

        } catch (Throwable e) {

            recordUnavailable(
                    failedResult,
                    "AI analysis unavailable : "
                            + e.getClass().getSimpleName()
                            + " - "
                            + e.getMessage());
        }
    }

    private static void runAnalysis(
            ExecutionResult failedResult,
            Response response) {

        String apiKey =
                AIConfig.getApiKey();

        if (apiKey.isEmpty()) {

            recordUnavailable(
                    failedResult,
                    "AI API key not configured "
                            + "(set GROQ_API_KEY environment variable "
                            + "or ai.properties file)");

            return;
        }

        String userPrompt =
                buildUserPrompt(
                        failedResult,
                        response);

        String content =
                GroqClient.complete(
                        apiKey,
                        AIConfig.getBaseUrl(),
                        AIConfig.getModel(),
                        SYSTEM_PROMPT,
                        userPrompt);

        AnalysisOutput output =
                parseAnalysis(content);

        AIAnalysisResult result =
                AIAnalysisResult.builder()
                        .runId(failedResult.getRunId())
                        .testCaseId(failedResult.getTestCaseId())
                        .moduleName(failedResult.getModuleName())
                        .description(failedResult.getDescription())
                        .httpMethod(failedResult.getHttpMethod())
                        .endpoint(failedResult.getEndpoint())
                        .expectedStatus(failedResult.getExpectedStatus())
                        .actualStatus(failedResult.getActualStatus())
                        .failureReason(output.failureReason)
                        .rootCause(output.rootCause)
                        .failureCategory(output.failureCategory)
                        .suggestedDebugSteps(output.suggestedDebugSteps)
                        .aiStatus(AI_STATUS_ANALYZED)
                        .aiModel(AIConfig.getModel())
                        .analysisTimestamp(timestamp())
                        .build();

        AIAnalysisCsvGenerator.append(result);

        logToExtentReport(
                result,
                AI_STATUS_ANALYZED);

        System.out.println(
                "AI analysis recorded for "
                        + result.getTestCaseId()
                        + " ("
                        + result.getFailureCategory()
                        + ")");
    }

    private static String buildUserPrompt(
            ExecutionResult failedResult,
            Response response) {

        StringBuilder context =
                new StringBuilder();

        context.append("FAILED TEST CASE CONTEXT (sanitized):")
                .append(System.lineSeparator())
                .append("TestCaseId : ")
                .append(failedResult.getTestCaseId())
                .append(System.lineSeparator())
                .append("Module : ")
                .append(failedResult.getModuleName())
                .append(System.lineSeparator())
                .append("Description : ")
                .append(failedResult.getDescription())
                .append(System.lineSeparator())
                .append("Request : ")
                .append(failedResult.getHttpMethod())
                .append(" ")
                .append(failedResult.getEndpoint())
                .append(System.lineSeparator())
                .append("Expected HTTP status : ")
                .append(failedResult.getExpectedStatus())
                .append(System.lineSeparator());

        if (failedResult.getActualStatus() != null) {

            context.append("Actual HTTP status : ")
                    .append(failedResult.getActualStatus())
                    .append(System.lineSeparator());
        }

        context.append("Error message : ")
                .append(failedResult.getErrorMessage())
                .append(System.lineSeparator());

        if (response != null) {

            context.append("Sanitized response body excerpt : ")
                    .append(SensitiveDataSanitizer.sanitize(
                            response.asString()))
                    .append(System.lineSeparator());
        }

        return SensitiveDataSanitizer.sanitize(
                context.toString());
    }

    private static AnalysisOutput parseAnalysis(String content) {

        String json =
                stripCodeFences(content);

        try {

            com.fasterxml.jackson.databind.JsonNode node =
                    new com.fasterxml.jackson.databind.ObjectMapper()
                            .readTree(json);

            StringBuilder steps =
                    new StringBuilder();

            if (node.has("suggestedDebugSteps")
                    && node.get("suggestedDebugSteps")
                    .isArray()) {

                for (var step : node.get("suggestedDebugSteps")) {

                    if (steps.length() > 0) {
                        steps.append(" | ");
                    }

                    steps.append(step.asText());
                }
            }

            return new AnalysisOutput(
                    node.path("failureReason").asText(""),
                    node.path("rootCause").asText(""),
                    node.path("failureCategory").asText("UNKNOWN"),
                    steps.toString());

        } catch (Exception e) {

            throw new IllegalStateException(
                    "AI response could not be parsed : "
                            + e.getMessage(),
                    e);
        }
    }

    private static String stripCodeFences(String content) {

        String cleaned =
                content.trim();

        if (cleaned.startsWith("```")) {

            cleaned =
                    cleaned.substring(
                            cleaned.indexOf('\n') + 1);
        }

        if (cleaned.endsWith("```")) {

            cleaned =
                    cleaned.substring(
                            0,
                            cleaned.lastIndexOf("```"));
        }

        return cleaned.trim();
    }

    private static void recordUnavailable(
            ExecutionResult failedResult,
            String note) {

        AIAnalysisResult result =
                AIAnalysisResult.builder()
                        .runId(failedResult.getRunId())
                        .testCaseId(failedResult.getTestCaseId())
                        .moduleName(failedResult.getModuleName())
                        .description(failedResult.getDescription())
                        .httpMethod(failedResult.getHttpMethod())
                        .endpoint(failedResult.getEndpoint())
                        .expectedStatus(failedResult.getExpectedStatus())
                        .actualStatus(failedResult.getActualStatus())
                        .failureReason(failedResult.getErrorMessage())
                        .rootCause("")
                        .failureCategory("UNKNOWN")
                        .suggestedDebugSteps(note)
                        .aiStatus(AI_STATUS_UNAVAILABLE)
                        .aiModel(AIConfig.getModel())
                        .analysisTimestamp(timestamp())
                        .build();

        AIAnalysisCsvGenerator.append(result);

        logToExtentReport(
                result,
                AI_STATUS_UNAVAILABLE);

        System.out.println(
                "AI analysis skipped for "
                        + result.getTestCaseId()
                        + " : "
                        + note);
    }

    private static void logToExtentReport(
            AIAnalysisResult result,
            String aiStatus) {

        try {

            ExtentTest node =
                    RestUtils.getReportNode(
                            result.getTestCaseId());

            if (node == null) {
                return;
            }

            node.info("AI Failure Analysis ("
                    + aiStatus
                    + ") : "
                    + result.getAiModel());

            if (AI_STATUS_ANALYZED.equals(aiStatus)) {

                node.info("AI Failure Reason : "
                        + result.getFailureReason());

                node.info("AI Root Cause : "
                        + result.getRootCause());

                node.info("AI Failure Category : "
                        + result.getFailureCategory());

                node.info("AI Suggested Debug Steps : "
                        + result.getSuggestedDebugSteps());

            } else {

                node.info("AI Suggested Debug Steps : "
                        + result.getSuggestedDebugSteps());
            }

        } catch (Throwable e) {

            System.out.println(
                    "AI analysis Extent logging failed : "
                            + e.getMessage());
        }
    }

    private static String timestamp() {

        return LocalDateTime.now()
                .format(TIMESTAMP_FORMAT);
    }

    private static final class AnalysisOutput {

        private final String failureReason;
        private final String rootCause;
        private final String failureCategory;
        private final String suggestedDebugSteps;

        private AnalysisOutput(String failureReason,
                               String rootCause,
                               String failureCategory,
                               String suggestedDebugSteps) {

            this.failureReason = failureReason;
            this.rootCause = rootCause;
            this.failureCategory = failureCategory;
            this.suggestedDebugSteps = suggestedDebugSteps;
        }
    }
}
