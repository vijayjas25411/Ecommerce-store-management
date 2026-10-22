# AI Enhanced API Automation Testing Framework

BDD-style REST API automation framework (Java 21 + Maven + Cucumber + REST Assured) covering the complete e-commerce store backend surface of [FakeStore API](https://fakestoreapi.com) plus [JSONPlaceholder](https://jsonplaceholder.typicode.com), with automatic CSV reporting, AI-powered failure analysis (Groq), Extent HTML reports, and a Power BI-ready dataset.

## Test Coverage — 30 Test Cases / 7 Modules

| Module | Test Cases | Endpoints |
|---|---|---|
| User Management | TC-001..006 (CRUD lifecycle) | `/users`, `/users/1` |
| Product Management | TC-007..012 (CRUD + category) | `/products`, `/products/category/jewelery`, `/products/1` |
| Cart Management | TC-013..014 | `/carts` |
| Authentication | TC-015..018 (token + negative logins) | `/auth/login` |
| JSONPlaceholder | TC-019..024 (users/posts/comments/pagination) | jsonplaceholder.typicode.com |
| Error Handling | TC-025..027 (404, invalid endpoint, invalid payload) | mixed |
| Performance Testing | TC-028..030 (response time/size thresholds) | jsonplaceholder `/users`, `/posts` |

## Prerequisites

- **Java 21** (Temurin/OpenJDK)
- **Maven 3.9+** (or use the IDE's bundled Maven)
- Internet access to fakestoreapi.com and jsonplaceholder.typicode.com (live third-party APIs)
- Optional: a free [Groq](https://console.groq.com) API key for AI failure analysis

## Setup

```bash
git clone <repository-url>
cd E-commerceStoreManagement
```

**AI analysis (optional):** set the key as an environment variable (preferred, never committed):

```bash
export GROQ_API_KEY=<your-groq-key>        # Linux/macOS
setx GROQ_API_KEY <your-groq-key>          # Windows
```

or copy the template and fill it in (file is git-ignored):

```bash
cp ai.properties.example ai.properties
# edit ai.properties -> apiKey=...
```

Model/endpoint are configurable in `ai.properties` (`baseUrl`, `model` — defaults: `https://api.groq.com/openai/v1`, `openai/gpt-oss-20b`). Any OpenAI-compatible provider can be used. Without a key, failed tests still run normally; the AI CSV records an `AI_UNAVAILABLE` row instead.

## Execution

```bash
mvn clean test
```

or run `src/test/java/Runner/TestRunner.java` as a JUnit test from your IDE.

Each execution appends one row per test case to the CSV history — nothing is overwritten.

## Reports (after every run)

| Report | Location | Contents |
|---|---|---|
| Extent HTML report | `index.html` (root) + `target/APIReport.html` | Module-wise tree, per-test logs, PASS/FAIL with messages, AI analysis blocks on failures |
| Execution CSV | `test-reports/TestExecutionResults.csv` | RunId, TestCaseId, Module, Scenario, Description, Method, Endpoint, Expected/Actual status, Response time, PASSED/FAILED/SKIPPED, Error message, Timestamp |
| AI Failure CSV | `test-reports/AIFailureAnalysis.csv` | Per failing test: failureReason, rootCause, failureCategory, suggestedDebugSteps, model, timestamp (rows only for failures) |
| Surefire | `target/surefire-reports/` | JUnit XML results |

## Project Structure

```
src/main/java/utilities/            RestUtils (REST helpers), CSV reporting, AI analysis package
src/main/resources/*JsonFolders/    Request payload JSON files
src/test/java/PojoClasses/          Request/Response POJOs (Lombok)
src/test/java/Runner/TestRunner     Cucumber JUnit runner + Extent lifecycle
src/test/java/StepDefinition/       Step definitions + CsvReportingHooks
src/test/resources/Features/        7 Gherkin feature files
docs/POWERBI_DASHBOARD_GUIDE.md     Power BI dashboard setup
```

## How It Works

1. Gherkin feature files describe each test case as numbered steps (`Given TestCase 1: Get all users using endpoint "/users"`).
2. `TestRunner` boots Cucumber (JUnit) and initializes Extent + the CSV run.
3. Step definitions fire REST calls via `RestUtils`, deserialize responses into POJOs, and assert with hard JUnit assertions — failures propagate so Cucumber marks scenarios FAILED.
4. `CsvReportingHooks` maps each executed step to its catalogue entry and records status/HTTP code/response time automatically; skipped steps remain SKIPPED.
5. On failure, `AIAnalyzer` (Groq) produces failure reason/root cause/category/debug steps — sanitized before sending, fully isolated from test results.
6. Reports flush at suite end: Extent HTML + both CSVs.

## Power BI Dashboard

See [docs/POWERBI_DASHBOARD_GUIDE.md](docs/POWERBI_DASHBOARD_GUIDE.md) for connecting `test-reports/TestExecutionResults.csv` (+ AI CSV) with ready-made DAX measures.

## CI/CD

GitHub Actions workflow (`.github/workflows/api-tests.yml`) runs the suite on push/PR/nightly and publishes Extent + CSV artifacts. Configure the optional `GROQ_API_KEY` as a GitHub repository secret (Settings → Secrets and variables → Actions).

## Conventions

- Reports/logs/target are git-ignored; only sources are committed
- Never commit API keys — use env vars or the ignored `ai.properties`
