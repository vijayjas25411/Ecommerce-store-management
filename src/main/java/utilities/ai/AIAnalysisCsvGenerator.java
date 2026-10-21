package utilities.ai;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

public class AIAnalysisCsvGenerator {

    public static final String CSV_FILE = "test-reports/AIFailureAnalysis.csv";

    static final String CSV_HEADER =
            "RunId,TestCaseId,ModuleName,Description,HttpMethod,Endpoint,"
                    + "ExpectedStatusCode,ActualStatusCode,AIStatus,AiModel,"
                    + "FailureReason,RootCause,FailureCategory,SuggestedDebugSteps,AnalysisTimestamp";

    private AIAnalysisCsvGenerator() {
    }

    public static synchronized void append(AIAnalysisResult result) {

        try {

            Path csvPath =
                    Paths.get(CSV_FILE)
                            .toAbsolutePath();

            File parentFile =
                    csvPath.toFile().getParentFile();

            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }

            StringBuilder output =
                    new StringBuilder();

            if (!csvPath.toFile().exists()
                    || csvPath.toFile().length() == 0) {

                output.append(CSV_HEADER)
                        .append(System.lineSeparator());
            }

            output.append(toCsvRow(result))
                    .append(System.lineSeparator());

            Files.write(
                    csvPath,
                    output.toString()
                            .getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);

        } catch (IOException e) {

            System.out.println(
                    "AI analysis CSV write failed : "
                            + e.getMessage());
        }
    }

    private static String toCsvRow(AIAnalysisResult result) {

        return String.join(
                ",",
                escape(result.getRunId()),
                escape(result.getTestCaseId()),
                escape(result.getModuleName()),
                escape(result.getDescription()),
                escape(result.getHttpMethod()),
                escape(result.getEndpoint()),
                escape(result.getExpectedStatus()),
                result.getActualStatus() == null
                        ? ""
                        : String.valueOf(result.getActualStatus()),
                escape(result.getAiStatus()),
                escape(result.getAiModel()),
                escape(result.getFailureReason()),
                escape(result.getRootCause()),
                escape(result.getFailureCategory()),
                escape(result.getSuggestedDebugSteps()),
                escape(result.getAnalysisTimestamp()));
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
}
