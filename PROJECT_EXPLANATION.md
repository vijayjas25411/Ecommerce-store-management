# AI Enhanced API Automation Testing Framework — Project Documentation

## Project Overview

A **BDD-style REST API automation framework** (Maven artifact `AI_Enhanced_API_Automation`) for the e-commerce store backend surface of [FakeStore API](https://fakestoreapi.com) and [JSONPlaceholder](https://jsonplaceholder.typicode.com). It executes **30 test cases across 7 modules** and produces three deliverables per run:

1. **Extent HTML report** (`index.html`, `target/APIReport.html`)
2. **Automatic CSV execution history** (`test-reports/TestExecutionResults.csv`)
3. **AI-powered failure analysis CSV** (`test-reports/AIFailureAnalysis.csv`, via Groq) — also logged into the Extent report

## Tech Stack

| Component | Technology | Version |
|---|---|---|
| Language | Java | 21 |
| Build | Maven | 3.9+ |
| BDD | Cucumber (Java + JUnit + Gherkin) | 7.18 |
| API Testing | REST Assured | 5.4.0 |
| Assertions | JUnit 4 (`assertEquals`/`assertTrue`) | 4.11 |
| Reporting | Extent Reports (Spark) | 5.0.8 |
| AI Analysis | Groq API (`openai/gpt-oss-20b`) via OpenAI-compatible endpoint | — |
| Serialization | Jackson Databind, Gson, JSON-PATH | — |
| Data | JavaFaker, Lombok | — |

## Project Structure

```
E-commerceStoreManagement/
├── pom.xml                              Maven build (JUnit4 provider — TestNG deps removed)
├── index.html                           Extent Spark report (latest run)
├── ai.properties.example                AI config template (ai.properties is git-ignored)
├── docs/POWERBI_DASHBOARD_GUIDE.md      Power BI dashboard setup + DAX measures
├── .github/workflows/api-tests.yml      CI: push/PR/nightly → test → artifacts
├── test-reports/                        Persistent CSV history (git-ignored)
│   ├── TestExecutionResults.csv
│   └── AIFailureAnalysis.csv
└── src/
    ├── main/java/utilities/
    │   ├── RestUtils.java               REST helpers (all 15), Extent lifecycle, REPORT_NODES
    │   ├── FileReadersUtils.java        Classpath JSON reader
    │   ├── ExecutionResult.java         CSV result model (13 fields)
    │   ├── TestCaseCatalogue.java       Catalogue of all 30 TCs (metadata + expected status)
    │   ├── TestResultTracker.java       ThreadLocal: last Response + last assertion message
    │   ├── CSVReportGenerator.java      CSV writer (dedupe, append, escaping, summary)
    │   └── ai/
    │       ├── AIAnalyzer.java          Orchestrator — triggered on FAILED only, isolated
    │       ├── GroqClient.java          OpenAI-compatible chat/completions client
    │       ├── ChatRequestBuilder.java  Request payload builder
    │       ├── AIConfig.java            Key resolution: GROQ_API_KEY env > ai.properties
    │       ├── SensitiveDataSanitizer.java  Redacts secrets before AI calls
    │       ├── AIAnalysisResult.java    AI analysis model
    │       └── AIAnalysisCsvGenerator.java  AI CSV writer
    └── test/java/
        ├── PojoClasses/                 Request/Response POJOs (Lombok)
        ├── Runner/TestRunner.java       Cucumber JUnit runner + Extent lifecycle
        └── StepDefinition/              7 step-def classes + CsvReportingHooks.java
```

## The 30 Test Cases / 7 Modules

| Module | TCs | Base API | Coverage |
|---|---|---|---|
| User Management | TC-001..006 | FakeStore | GET all / GET by id / POST / PUT / PATCH / DELETE `/users` |
| Product Management | TC-007..012 | FakeStore | GET all / GET by category / POST / PUT / PATCH / DELETE `/products` |
| Cart Management | TC-013..014 | FakeStore | POST create cart / GET all carts |
| Authentication | TC-015..018 | FakeStore | Token generation + 3 negative logins (401) |
| JSONPlaceholder | TC-019..024 | jsonplaceholder | Users, posts-by-user, create post, comments, pagination |
| Error Handling | TC-025..027 | jsonplaceholder | 404 user, invalid endpoint, invalid payload POST |
| Performance | TC-028..030 | jsonplaceholder | Response time < 1000 ms, size > 1000 bytes |

## Execution Flow

1. **Features** (`src/test/resources/Features/*.feature`) — 7 scenarios, one per module, each step = one test case (`Given TestCase N: ... endpoint "..."`).
2. **TestRunner** (`@CucumberOptions` glue `StepDefinition`) — `@BeforeClass` initializes Extent + `CSVReportGenerator.prepareRun()` (registers all 30 TCs as SKIPPED, stamps RunId); `@AfterClass` flushes Extent + CSV.
3. **Step definitions** — fire REST calls through `RestUtils` (which remembers each Response into the ThreadLocal tracker), deserialize to POJOs, and **hard-assert** (JUnit). All Extent logging preserved; `catch (AssertionError)` logs + rethrows; `catch (Exception)` logs + rethrows as RuntimeException.
4. **CsvReportingHooks** — `@AfterStep` maps executed step order → catalogue entry, reads captured Response + real assertion message, records PASSED/FAILED (auto-SKIPPED for unexecuted TCs). On FAILED, triggers `AIAnalyzer`.
5. **AIAnalyzer (Groq)** — sanitizes context (passwords/tokens/auth/credit-cards redacted, truncated), sends test metadata + error + sanitized response excerpt, parses JSON reply (failureReason/rootCause/failureCategory/suggestedDebugSteps), appends to AI CSV **and logs into the matching Extent node** (`RestUtils.REPORT_NODES`). Any AI failure → `AI_UNAVAILABLE` row; never affects test outcomes.

## Running

```bash
mvn clean test                                  # full suite
# or run TestRunner.java as JUnit test in IDE
```

Optional AI: `export GROQ_API_KEY=<key>` (free at console.groq.com) or fill `ai.properties`.

## CI/CD (GitHub Actions — `.github/workflows/api-tests.yml`)

- Triggers: push/PR to main|master, nightly cron, manual
- JDK 21 (Temurin) + Maven dependency cache
- `GROQ_API_KEY` from repository secret
- Artifacts on every outcome: Extent HTML, CSV reports, surefire XML
- Job summary built from execution CSV

## Data Contracts (CSV)

**TestExecutionResults.csv** — `RunId, TestCaseId, ModuleName, Scenario, Description, HttpMethod, Endpoint, ExpectedStatusCode, ActualStatusCode, ResponseTimeMs, Status, ErrorMessage, Timestamp`
- One row per TC per run; appends across runs (history); dedupe within run by TestCaseId
- Statuses: PASSED / FAILED / SKIPPED; `multi-value` expected statuses like `200|201` are pipe-separated strings

**AIFailureAnalysis.csv** — `RunId, TestCaseId, ModuleName, Description, HttpMethod, Endpoint, ExpectedStatusCode, ActualStatusCode, AIStatus, AiModel, FailureReason, RootCause, FailureCategory, SuggestedDebugSteps, AnalysisTimestamp`
- AIStatus: ANALYZED / AI_UNAVAILABLE; Category ∈ {AUTH, DATA, ASSERTION, NETWORK, SERVER, TIMEOUT, PERFORMANCE, CONFIG, UNKNOWN}
- Only failures generate rows (linked by RunId + TestCaseId)

## Design Notes

- **Hard assertions everywhere** — check failures propagate to Cucumber (scenario FAILs), verified via negative spike testing
- **Zero-touch CSV capture** — no per-step reporting code; hooks + catalogue + ThreadLocal do the work
- **Failure isolation** — AI/CSV/Extent logging wrapped so reporting can never change test results
- **Secrets** — env var preferred; `ai.properties`/`.env` git-ignored; nothing sensitive in repo
- **History durability** — CSVs live in `test-reports/`, not `target/`, so `mvn clean` doesn't destroy execution history
