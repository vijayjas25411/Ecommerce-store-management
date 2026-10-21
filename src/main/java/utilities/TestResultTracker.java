package utilities;

import io.restassured.response.Response;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestResultTracker {

    private static final DateTimeFormatter RUN_ID_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd'_'HHmmss");

    private static final DateTimeFormatter TIMESTAMP_FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private static final ThreadLocal<Response> LAST_RESPONSE =
            new ThreadLocal<>();

    private static final ThreadLocal<String> LAST_FAILURE_MESSAGE =
            new ThreadLocal<>();

    private static volatile String runId = "";

    public TestResultTracker() {
    }

    public static void remember(Response response) {

        LAST_RESPONSE.set(response);
    }

    public static Response lastResponse() {

        return LAST_RESPONSE.get();
    }

    public static void rememberFailure(String message) {

        LAST_FAILURE_MESSAGE.set(message);
    }

    public static String lastFailureMessage() {

        return LAST_FAILURE_MESSAGE.get();
    }

    public static void clearThreadData() {

        LAST_RESPONSE.remove();

        LAST_FAILURE_MESSAGE.remove();
    }

    public static void newRun() {

        runId = "RUN-"
                + LocalDateTime.now()
                .format(RUN_ID_FORMAT);

        LAST_RESPONSE.remove();
    }

    public static String getRunId() {

        return runId;
    }

    public static String now() {

        return LocalDateTime.now()
                .format(TIMESTAMP_FORMAT);
    }
}
