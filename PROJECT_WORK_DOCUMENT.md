# Project Work Document

## AI Enhanced API Automation Testing Framework
### Automated Functional, Negative and Performance Testing of E-Commerce Store REST APIs

| Field | Details |
|---|---|
| Project Title | AI Enhanced API Automation Testing Framework |
| Candidate Name | *(to be filled)* |
| Enrollment / Roll No. | *(to be filled)* |
| Programme / Course | *(to be filled)* |
| Organization / Institution | *(to be filled)* |
| Date of Submission | *(to be filled)* |

---

## 1. Broad Area of Work

Software Quality Assurance — specifically **REST API Test Automation** with **Behaviour-Driven Development (BDD)**, **Continuous Integration (CI/CD)**, and **AI-assisted test failure analysis**.

The work falls at the intersection of:

- **API Test Automation** — automated verification of HTTP-based backend services (request construction, response validation, CRUD lifecycle testing)
- **BDD/Test Tooling** — Gherkin-based executable specifications bridging business-readable tests and code
- **Test Reporting & Analytics** — machine-readable execution datasets (CSV) feeding dashboards (Extent Reports, Power BI)
- **Applied AI in Testing** — LLM-driven failure diagnosis (root cause analysis, failure categorization, remediation guidance)

---

## 2. Background

Modern e-commerce platforms expose their core functionality — user accounts, product catalogues, shopping carts and authentication — through REST APIs. Manual verification of these interfaces does not scale: each release requires repeated, error-prone execution of dozens of request/response checks across multiple modules, and regression defects frequently escape to production.

Concurrently, industry practice has shifted toward:

1. **Shift-left automation** — executable specifications (Cucumber/Gherkin) that let non-developers read tests while CI systems execute them continuously;
2. **Machine-readable reporting** — test outcomes captured as structured data rather than screenshots, enabling trend analytics in BI tools (Power BI);
3. **AI-augmented testing** — Large Language Models (LLMs) are increasingly used to accelerate diagnosis: summarizing why a test failed, proposing probable root causes, and recommending debugging steps, thereby reducing mean-time-to-resolution.

Against this backdrop, the project built **AI Enhanced API Automation Testing Framework** — a Java-based, open-source-stack automation suite for the e-commerce store's API surface (modelled on the public FakeStore API and JSONPlaceholder services), delivering functional, negative and performance testing with automated HTML/CSV reporting and Groq-powered failure analysis.

---

## 3. Objectives

1. Design and implement a **BDD-style REST API automation framework** (Java 21, Maven, Cucumber, REST Assured, JUnit) covering the complete e-commerce store API surface.
2. Automate **30 test cases across 7 modules**: User Management, Product Management, Cart Management, Authentication, JSONPlaceholder operations, Error Handling and Performance Testing — covering GET/POST/PUT/PATCH/DELETE methods including negative scenarios.
3. Enforce **hard assertions** so validation failures propagate correctly to the test runner, making CI signal trustworthy.
4. Generate, automatically and with **zero per-test code**, an **Extent HTML report** (module-wise tree, per-step logs, response-time details) and an **append-only CSV execution dataset** (RunId, TestCaseId, Module, HTTP status codes, response time, PASSED/FAILED/SKIPPED status, timestamps) suitable for Power BI dashboards and preserving execution history across runs.
5. Integrate **AI-powered failure analysis**: on failure only, transmit sanitized failure context to the Groq API and record the returned failure reason, probable root cause, failure category and suggested debugging steps — in both the CSV and the HTML report — while guaranteeing that AI unavailability never affects test outcomes.
6. Provide **CI/CD integration** (GitHub Actions) with secrets-managed credentials and downloadable report artifacts, plus complete documentation (README, run guide, Power BI dashboard guide).

---

## 4. Scope of Work

**In scope:**

| Area | Details |
|---|---|
| Framework engineering | Maven project (Java 21), layered design: utilities → POJOs → step definitions → hooks/runner |
| Functional testing | CRUD lifecycle tests for Users (6), Products (6), Carts (2) against FakeStore endpoints |
| Authentication testing | Token generation and three negative-login scenarios (invalid username / password / both → HTTP 401) |
| External API testing | JSONPlaceholder operations: users, posts-by-user, post creation, comments, pagination (TC-019..024) |
| Negative testing | Non-existent resources and invalid endpoints (404), invalid payloads (TC-025..027) |
| Performance checks | HTTP 200 + response time < 1000 ms thresholds; response payload size validation (TC-028..030) |
| Reporting | Extent Spark HTML report (dark theme, module tree, 30 nodes); automated CSV generation via Cucumber hooks + ThreadLocal response tracking |
| AI integration | OpenAI-compatible Groq client, prompt engineering, JSON response parsing, sensitive-data sanitization, failure isolation |
| CI/CD | GitHub Actions workflow (push/PR/nightly), Maven caching, artifact publication, job summaries |
| Documentation | README, HOW_TO_RUN guide, Power BI dashboard guide (connection, DAX measures, refresh workflows), project documentation |

**Out of scope:**

- UI/front-end (browser) testing
- Load/stress testing beyond single-request response-time thresholds (no JMeter/Gatling-scale workload generation)
- Testing a locally hosted application instance — the project targets public mock APIs
- Real-time Power BI push-dataset integration (designed but deferred; local CSV refresh mode delivered)
- Test data management for persistent backend databases (stateless public APIs)

---

## 5. Plan of Work

The work was executed in six sequential phases; each phase concluded with a full regression run and a version-control commit.

| Phase | Activity | Key Deliverables |
|---|---|---|
| **Phase 1 — Baseline & Environment** | Set up Java 21/Maven tooling; executed baseline run; diagnosed that unused TestNG dependencies caused Maven Surefire to skip the Cucumber/JUnit runner (0 tests executed); removed unused dependencies; corrected mislabeled Extent report nodes (TC-019..024) | Compiling project; 30/30 test cases executing |
| **Phase 2 — Hard Assertions** | Converted all log-only validations into JUnit assertions across 7 step-definition classes (66 assertion sites); added data-level checks (non-empty collections, token presence, filter correctness, pagination counts, latency thresholds); verified failure propagation via negative spike testing | Trustworthy PASS/FAIL outcomes |
| **Phase 3 — Automatic CSV Reporting** | Implemented `ExecutionResult` model, `TestCaseCatalogue` (metadata for all 30 TCs, pre-registered as SKIPPED), `TestResultTracker` (ThreadLocal response capture), `CSVReportGenerator` (dedupe, quoting/escaping, append-only history) and `CsvReportingHooks` (@Before/@AfterStep/@After) — zero-touch capture for all modules | `test-reports/TestExecutionResults.csv` with preserved history |
| **Phase 4 — AI Failure Analysis** | Built `AIAnalyzer`, `GroqClient` (OpenAI-compatible), `AIConfig` (env-var-first key management), `SensitiveDataSanitizer`, AI CSV generator; wired trigger into the reporting hook (FAILED only); verified live against Groq (`openai/gpt-oss-20b`) and with a local mock endpoint; added AI results to Extent report nodes | `test-reports/AIFailureAnalysis.csv` + AI blocks in HTML report |
| **Phase 5 — Git, CI/CD & Power BI** | Rewrote README; created GitHub Actions workflow (JDK 21, Maven cache, GROQ_API_KEY secret, artifact uploads, job summary); authored Power BI dashboard guide with DAX measures; completed .gitignore hygiene | CI-ready repository with documented dashboard path |
| **Phase 6 — Finalization** | Refreshed project documentation; full end-to-end verification runs (30/30 PASSED); onboarding guide (`HOW_TO_RUN.md`) | Feature-complete, verified, documented deliverable |

**Effort distribution (approximate):** framework/test development 45%, reporting & AI integration 25%, CI/CD & DevOps 15%, documentation 15%.

---

## 6. Literature References

1. Cucumber Limited. *Cucumber: Documentation — Gherkin Syntax, Cucumber for Java.* Cucumber BDD Software. https://cucumber.io/docs/gherkin/reference/ and https://cucumber.io/docs/cucumber/api/
2. REST Assured. *REST Assured: Java DSL for easy testing of REST services.* https://rest-assured.io/ and https://github.com/rest-assured/rest-assured/wiki
3. Apache Software Foundation. *Apache Maven — Introduction to the POM, Surefire Plugin Documentation.* https://maven.apache.org/pom.html and https://maven.apache.org/surefire/maven-surefire-plugin/
4. OpenAI. *Chat Completions API Reference (OpenAI-compatible endpoint specification).* https://platform.openai.com/docs/api-reference/chat
5. Groq Inc. *Groq API Documentation — OpenAI Compatibility, Models.* https://console.groq.com/docs
6. Aventstack. *Extent Reports 5 — Spark Reporter Documentation.* https://www.extentreports.com/docs/versions/5/java/
7. Microsoft. *Power BI REST APIs — Push Datasets (Post Rows).* Microsoft Learn. https://learn.microsoft.com/en-us/rest/api/power-bi/push-datasets/
8. Microsoft. *Real-time streaming in Power BI — push, streaming and PubNub semantic models.* Microsoft Learn. https://learn.microsoft.com/en-us/power-bi/connect-data/service-real-time-streaming
9. FakeStore API. *FakeStore API Documentation — Fake REST API for e-commerce prototyping and testing.* https://fakestoreapi.com/docs
10. JSONPlaceholder. *JSONPlaceholder — Free Fake REST API for testing and prototyping.* https://jsonplaceholder.typicode.com/guide/
11. Fowler, M. *Continuous Integration.* martinfowler.com (2006). https://martinfowler.com/articles/continuousIntegration.html
12. Apache Software Foundation. *Apache HttpComponents — HTTP protocol specification context.* RFC 9110: *HTTP Semantics.* IETF. https://www.rfc-editor.org/rfc/rfc9110

---

## 7. Particulars of the Supervisor and Examiner

### Internal Guide / Supervisor

| Field | Details |
|---|---|
| Name | *(to be filled)* |
| Designation | *(to be filled)* |
| Department / Organization | *(to be filled)* |
| Contact (Email / Phone) | *(to be filled)* |

**Signature of Supervisor:** ______________________  **Date:** ______________

### External Examiner / Company Supervisor

| Field | Details |
|---|---|
| Name | *(to be filled)* |
| Designation | *(to be filled)* |
| Organization | *(to be filled)* |
| Contact (Email / Phone) | *(to be filled)* |

**Signature:** ______________________  **Date:** ______________

### University / Department Examiner

| Field | Details |
|---|---|
| Name | *(to be filled)* |
| Designation | *(to be filled)* |
| Institution | *(to be filled)* |

**Signature:** ______________________  **Date:** ______________

---

## 8. Remarks of the Supervisor

*(To be written and signed by the Supervisor — suggested content areas below.)*

Areas the supervisor may wish to comment on:

- Adequacy of the automation coverage relative to the API surface
- Quality of the BDD specifications and maintainability of the framework (layering, POJO modelling, hooks-based reporting)
- Correctness of the hard-assertion strategy and failure isolation design
- Appropriateness and safety of the AI failure-analysis integration (sanitization, no-impact guarantee)
- DevOps maturity (CI workflow, artifact management, secrets handling)
- Documentation completeness and reproducibility of results

**Remarks:**

_________________________________________________________________

_________________________________________________________________

_________________________________________________________________

**Name:** ______________________  **Designation:** ______________________

**Signature:** ______________________  **Date:** ______________
