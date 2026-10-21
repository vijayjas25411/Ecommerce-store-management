# Power BI Dashboard Guide — API Test Execution

This guide connects Power BI Desktop to the framework's CSV outputs and builds a dashboard showing total test cases, pass/fail counts, module-wise results, HTTP status analysis, response time analysis and AI failure analysis, with refresh-on-new-execution.

## Source Files

| File | Purpose |
|---|---|
| `test-reports/TestExecutionResults.csv` | Execution results — one row per test case per run (PASSED / FAILED / SKIPPED) |
| `test-reports/AIFailureAnalysis.csv` | AI failure analysis — one row per failed test case (ANALYZED / AI_UNAVAILABLE) |

Both files are appended after every run; history is preserved and keyed by `RunId`.

## Step 1 — Connect the Data

1. Open **Power BI Desktop** → **Get Data → Text/CSV**
2. Select `test-reports/TestExecutionResults.csv` → **Transform Data** (Power Query)
3. Set column types:
   - `RunId, TestCaseId, ModuleName, Scenario, Description, HttpMethod, Endpoint, ExpectedStatusCode, Status, ErrorMessage, Timestamp` → **Text**
   - `ActualStatusCode, ResponseTimeMs` → **Whole Number**
   - `Timestamp` → keep Text (or Date/Time using `en-GB` culture, format `yyyy-MM-dd HH:mm:ss`)
4. **Close & Apply**
5. Repeat **Get Data → Text/CSV** for `AIFailureAnalysis.csv` (types as above)

## Step 2 — Model Relationship (AI analysis → test cases)

1. Go to **Model view**
2. Drag `TestExecutionResults[RunId]` → `AIFailureAnalysis[RunId]` (1..*)
3. Add second relationship: `TestExecutionResults[TestCaseId]` → `AIFailureAnalysis[TestCaseId]`
   - Use **Both** relationship or a key column `RunId + TestCaseId` if needed:
     ```powerquery
     = Table.CombineColumns(Table.Combine({#"TestExecutionResults", #"AIFailureAnalysis"}), ...)
     ```
   Simpler approach: create a computed key in each table (`Data → New Column`):
   ```dax
   ExecutionKey = TestExecutionResults[RunId] & "|" & TestExecutionResults[TestCaseId]
   ```
   ```dax
   ExecutionKey = AIFailureAnalysis[RunId] & "|" & AIFailureAnalysis[TestCaseId]
   ```
   and relate the two `ExecutionKey` columns (1..*).

## Step 3 — DAX Measures (in `TestExecutionResults` table)

```dax
Total Tests =
CALCULATE ( COUNTROWS ( TestExecutionResults ), ALLEXCEPT ( TestExecutionResults, TestExecutionResults[RunId] ) )
```

```dax
Passed Tests =
CALCULATE (
    COUNTROWS ( TestExecutionResults ),
    TestExecutionResults[Status] = "PASSED",
    ALLEXCEPT ( TestExecutionResults, TestExecutionResults[RunId] )
)
```

```dax
Failed Tests =
CALCULATE (
    COUNTROWS ( TestExecutionResults ),
    TestExecutionResults[Status] = "FAILED",
    ALLEXCEPT ( TestExecutionResults, TestExecutionResults[RunId] )
)
```

```dax
Skipped Tests =
CALCULATE (
    COUNTROWS ( TestExecutionResults ),
    TestExecutionResults[Status] = "SKIPPED",
    ALLEXCEPT ( TestExecutionResults, TestExecutionResults[RunId] )
)
```

```dax
Pass Rate % =
DIVIDE ( [Passed Tests], [Total Tests], 0 ) * 100
```

```dax
Avg Response Time (ms) =
AVERAGEX (
    FILTER ( TestExecutionResults, NOT ISBLANK ( TestExecutionResults[ResponseTimeMs] ) ),
    TestExecutionResults[ResponseTimeMs]
)
```

```dax
Max Response Time (ms) =
MAXX (
    FILTER ( TestExecutionResults, NOT ISBLANK ( TestExecutionResults[ResponseTimeMs] ) ),
    TestExecutionResults[ResponseTimeMs]
)
```

## Step 4 — Dashboard Visuals

| # | Visual | Fields | Purpose |
|---|---|---|---|
| 1 | **Card** ×3 | `Total Tests`, `Passed Tests`, `Failed Tests` | Totals at a glance |
| 2 | **Card** | `Pass Rate %` | Health KPI |
| 3 | **Stacked bar chart** | Axis: `ModuleName` · Values: `Passed Tests`, `Failed Tests`, `Skipped Tests` | Module-wise execution results |
| 4 | **Column chart** | Axis: `ActualStatusCode` · Values: `Count` | HTTP status analysis |
| 5 | **Line chart** | Axis: `RunId` · Values: `Avg Response Time (ms)` | Response time trend |
| 6 | **Table / Matrix** | `TestCaseId`, `Description`, `Status`, `ActualStatusCode`, `ResponseTimeMs`, `ErrorMessage` | Latest-run detail table (filter `RunId = max`) |
| 7 | **Table (AI)** | From `AIFailureAnalysis`: `TestCaseId`, `FailureCategory`, `FailureReason`, `RootCause`, `SuggestedDebugSteps` | AI failure analysis panel |
| 8 | **Slicer** | `RunId` + `ModuleName` | Switch between executions / drill into modules |

## Step 5 — Refresh with New Execution Data

**Local refresh:** every `mvn clean test` run appends new rows to the CSVs — in Power BI simply press **Refresh** (Home ribbon).

**Auto-refresh options:**
1. **GitHub-hosted data:** push CSV artifacts to the repo (or use the CI-uploaded artifacts) and connect via the **Web** connector to the raw file URL:
   `https://raw.githubusercontent.com/<org>/<repo>/main/test-reports/TestExecutionResults.csv`
2. **Power BI Service scheduled refresh:** publish the report, then set a daily refresh (data source = CSV on OneDrive/SharePoint).

## Notes

- `SKIPPED` rows appear when a failure stops a scenario's remaining steps — the dashboard intentionally distinguishes them from PASSED/FAILED
- The AI CSV only gains rows on failures; if no failures occurred in recent runs the AI panel will be empty — this is correct
- `AIStatus = AI_UNAVAILABLE` means the failure was recorded but the AI provider was not reachable/configured at run time
