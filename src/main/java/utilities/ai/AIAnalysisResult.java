package utilities.ai;

import lombok.Builder;
import lombok.Data;

@Data
@Builder(toBuilder = true)
public class AIAnalysisResult {

    private String runId;

    private String testCaseId;

    private String moduleName;

    private String description;

    private String httpMethod;

    private String endpoint;

    private String expectedStatus;

    private Integer actualStatus;

    private String failureReason;

    private String rootCause;

    private String failureCategory;

    private String suggestedDebugSteps;

    private String aiStatus;

    private String aiModel;

    private String analysisTimestamp;
}
