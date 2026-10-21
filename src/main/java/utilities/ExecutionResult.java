package utilities;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class ExecutionResult {

    private String runId;

    private String testCaseId;

    private String moduleName;

    private String scenario;

    private String description;

    private String httpMethod;

    private String endpoint;

    private String expectedStatus;

    private Integer actualStatus;

    private Long responseTimeMs;

    private String status;

    private String errorMessage;

    private String executionTimestamp;
}
