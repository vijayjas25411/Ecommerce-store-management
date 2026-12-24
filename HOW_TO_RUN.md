# How to Run This Project — Setup & Explanation Guide

This guide explains what the project does, how to run it step by step, and how to describe it to someone else in one minute.

---

## 1. What Is This Project? (Plain Explanation)

> "This is an **automated API testing framework** for an e-commerce store. Instead of a human manually clicking through APIs in Postman, it runs **30 automated test cases** covering Users, Products, Cart, Login, error handling and performance. It's written in **BDD style (Gherkin)** so the tests read like plain English, and after every run it automatically produces a **dashboard-style HTML report**, a **CSV spreadsheet of results**, and — when a test fails — an **AI-generated failure analysis** (root cause + debugging steps) using the Groq LLM API."

### One-line summary

**Java + Cucumber + REST Assured framework that automatically tests e-commerce store APIs and reports results in HTML, CSV and AI analysis.**

### Test Coverage (30 test cases, 7 modules)

| Module             | Test Cases  | What It Verifies                                                       |
| ------------------ | ----------- | ---------------------------------------------------------------------- |
| User Management    | TC-001..006 | Full CRUD lifecycle on `/users` (get, create, update, patch, delete) |
| Product Management | TC-007..012 | CRUD + category filtering on `/products`                             |
| Cart Management    | TC-013..014 | Create cart, retrieve all carts                                        |
| Authentication     | TC-015..018 | Login token generation + 3 invalid-credential negative tests           |
| JSONPlaceholder    | TC-019..024 | Users, posts, comments, pagination                                     |
| Error Handling     | TC-025..027 | 404 handling, invalid endpoints, invalid payloads                      |
| Performance        | TC-028..030 | Response time < 1000 ms, response size validation                      |

> Note: the framework tests **live public APIs** (FakeStore + JSONPlaceholder) — no local backend is required.

---

## 2. Prerequisites

| Requirement  | Version | Check Command                                                                  |
| ------------ | ------- | ------------------------------------------------------------------------------ |
| Java (JDK)   | 21+     | `java -version`                                                              |
| Maven        | 3.8+    | `mvn -version`                                                               |
| Internet     | —      | Needed to reach fakestoreapi.com / jsonplaceholder.typicode.com                |
| Git          | any     | `git --version` (optional, for cloning)                                      |
| Groq API key | —      | Optional — only for AI failure analysis ([free key](https://console.groq.com)) |

**Verify Java 21 first** — the project will not compile on Java 17 or lower.

---

## 3. Getting the Code

```bash
git clone <repository-url>
cd E-commerceStoreManagement
```

(or simply open the existing project folder in IntelliJ IDEA / Eclipse / VS Code)

---

## 4. How to Run

### Option A — Command line (recommended)

```bash
mvn clean test
```

That single command: compiles the code → runs all 7 Cucumber scenarios (30 test cases) → generates all reports.

**What success looks like:**

```
Tests run: 7, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
CSV Execution Summary -> Total : 30 | Passed : 30 | Failed : 0 | Skipped : 0
```

### Option B — From IntelliJ IDEA

1. Open the project folder (Maven imports automatically)
2. Right-click `src/test/java/Runner/TestRunner.java` → **Run 'TestRunner'**
3. Reports appear in the project root when the run finishes

### Option C — From Eclipse / VS Code

- **Eclipse:** right-click the project → Run As → Maven test
- **VS Code:** install *Test Runner for Java* + *Cucumber* extensions → run `TestRunner.java`

### Run a single module (optional)

Each module lives in its own feature file — run just one by filtering:

```bash
mvn test -Dcucumber.filter="src/test/resources/Features/AuthenticationManagementAPI.feature"
```

---

## 5. Where the Results Are

After every run you get **three reports**:

| Report                                        | Location                                                     | How to View                                                                                                                   |
| --------------------------------------------- | ------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------- |
| **Extent HTML report** (main dashboard) | `index.html` in project root (+ `target/APIReport.html`) | Open in any browser — dark-themed Spark report with module tree, every step logged, response times, PASS/FAIL per test case  |
| **Execution CSV** (spreadsheet history) | `test-reports/TestExecutionResults.csv`                    | Open in Excel / Power BI — one row per test case with RunId, module, endpoint, HTTP status, response time, status, timestamp |
| **AI Failure Analysis CSV**             | `test-reports/AIFailureAnalysis.csv`                       | Created **only when tests fail** — AI reason, root cause, category, suggested debug steps                              |

**Important:** every run **appends** to the CSVs (execution history is preserved — old rows are never deleted). `mvn clean` does **not** destroy them because they live in `test-reports/`, not `target/`.

---

## 6. Enabling AI Failure Analysis (Optional)

When a test fails, the framework can ask Groq's LLM to analyze the failure (root cause, category, debugging steps). Setup:

**Option 1 — environment variable (preferred, never stored in files):**

```bash
export GROQ_API_KEY=<your-key>          # Linux / macOS
setx GROQ_API_KEY <your-key>            # Windows
```

**Option 2 — local config file:**

```bash
cp ai.properties.example ai.properties
# then edit ai.properties and set: apiKey=<your-key>
```

(the file is git-ignored — it will never be committed)

**No key? Everything still works** — failures are recorded with `AI_UNAVAILABLE` status and tests behave normally.

**Behavior guarantees:**

- AI runs **only** for failed test cases (green runs never call the API)
- All sensitive data (passwords, tokens, auth headers) is **sanitized before** anything is sent
- If the AI service is down/slow/wrong key, tests are **never affected**

---

## 7. Troubleshooting

| Symptom                                   | Cause                                        | Fix                                                                                   |
| ----------------------------------------- | -------------------------------------------- | ------------------------------------------------------------------------------------- |
| `Tests run: 0`                          | Maven picked the wrong test provider         | Ensure you didn't re-add the TestNG dependency to `pom.xml`                         |
| `invalid target release: 21`            | Old JDK                                      | Install JDK 21, set `JAVA_HOME`                                                     |
| Connection timeouts                       | Public API down / no internet / slow network | Retry; check fakestoreapi.com status; response-time tests may fail if network is slow |
| `model_not_found` (AI)                  | Retired Groq model                           | Update `model=` in `ai.properties` (e.g. `openai/gpt-oss-20b`)                  |
| `model_permission_blocked_project` (AI) | Model disabled in your Groq project          | Enable the model at console.groq.com → Settings → Project limits                    |
| 401 failures on login tests               | FakeStore credentials changed upstream       | Update credentials in `AuthenticationManagementAPIStepDef`                          |
| Reports missing                           | Run didn't complete                          | Check console output for BUILD FAILURE details                                        |

---

## 8. Explaining the Framework to Someone (Interview/Review Cheat-Sheet)

**Architecture in 5 sentences:**

1. **Feature files** (`src/test/resources/Features/*.feature`) describe each test case in Gherkin — e.g. `Given TestCase 1: Get all users using endpoint "/users"`.
2. **TestRunner.java** boots Cucumber via JUnit and initializes the Extent report.
3. **Step Definition classes** map each plain-English step to Java: build the request via **RestUtils** (REST Assured), deserialize the response into typed **POJOs** (Lombok), and verify with **hard JUnit assertions** — a failed check genuinely fails the scenario.
4. **CsvReportingHooks** automatically captures every step's result (status, HTTP code, response time, error message) into the CSV — no per-test reporting code needed; skipped steps are recorded too.
5. On failure, **AIAnalyzer** sends sanitized failure context to **Groq (openai/gpt-oss-20b)** and gets back failure reason, root cause, category and debugging steps — saved to CSV and the Extent report.

**Key design points to mention:**

- BDD/Gherkin = tests readable by non-developers
- Hard assertions = reliable CI signal (failures are real failures)
- Catalogue-driven CSV = every test case always recorded (PASS/FAIL/SKIPPED)
- ThreadLocal response tracking = zero-touch result capture
- Sanitized AI calls + full failure isolation = safe LLM usage
- Append-only CSV history in `test-reports/` = Power BI-ready dataset
- GitHub Actions CI with report artifacts (`.github/workflows/api-tests.yml`)

**Project map (for orienting others):**

```
src/main/java/utilities/        → RestUtils (REST helpers), CSV reporting, AI package
src/main/resources/*JsonFolders → Request payload JSON files
src/test/java/PojoClasses/      → Request/Response models (Lombok)
src/test/java/Runner/           → TestRunner (Cucumber + JUnit)
src/test/java/StepDefinition/   → Step defs + CsvReportingHooks
src/test/resources/Features/    → 7 Gherkin feature files
test-reports/                   → CSV history (persists across runs)
index.html                      → Extent report (latest run)
```

---

## 9. Quick Start Summary (Copy-Paste)

```bash
# 1. Prerequisites: Java 21 + Maven
java -version && mvn -version

# 2. Run everything
mvn clean test

# 3. View results
#    - Browser:  index.html
#    - Excel:    test-reports/TestExecutionResults.csv

# 4. (Optional) Enable AI failure analysis
export GROQ_API_KEY=<your-free-groq-key>
mvn clean test
#    → failures analyzed in test-reports/AIFailureAnalysis.csv
```
