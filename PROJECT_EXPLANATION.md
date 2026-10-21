# E-commerce Store Management — API Automation Framework

## Project Overview

This project is a **BDD-style REST API automation framework** built in **Java** to test an e-commerce store's backend APIs. Despite the folder name "E-commerceStoreManagement", the Maven artifact is `SBIB_Api_Automation` and the framework targets public test APIs — primarily **FakeStore API** (`https://fakestoreapi.com`) and **JSONPlaceholder** (`https://jsonplaceholder.typicode.com`).

It automates 30 test cases (TC-001 to TC-030) covering CRUD operations, authentication, error handling, and performance validation, and generates rich **Extent Reports** (HTML, `index.html` at project root).

## Tech Stack

| Component | Technology | Version |
|---|---|---|
| Language | Java | 21 |
| Build Tool | Maven (pom.xml) | — |
| BDD Framework | Cucumber (Java + JUnit + Gherkin) | 7.18 |
| API Testing | REST Assured | 5.4.0 |
| Test Runner | JUnit 4 (Cucumber runner) | 4.11 |
| Reporting | Extent Reports (Spark reporter) | 5.0.8 |
| Serialization | Jackson Databind, Gson, JSON-PATH, json-simple | 2.17.2 / 2.11.0 / 2.7.0 |
| Test Data | JavaFaker (fake data generation) | 1.0.2 |
| Boilerplate Reduction | Lombok | 1.18.34 |
| Others | Apache Commons Lang3/IO, SnakeYAML, fastexcel, logback/slf4j | — |

## Project Structure

```
E-commerceStoreManagement/
├── pom.xml                        # Maven config & dependencies
├── index.html                     # Generated Extent Spark report
├── test-reports/                  # Historical dashboard reports + request logs
└── src/
    ├── main/
    │   ├── java/utilities/
    │   │   ├── RestUtils.java         # Core: REST call helpers + Extent report setup
    │   │   └── FileReadersUtils.java  # Reads JSON resource files from classpath
    │   └── resources/
    │       └── *APITestingJsonFolders/  # Pre-built request payload JSON files
    │           ├── AuthenticationManagementAPITestingJsonFolders/LoginRequest.json
    │           ├── CartManagementAPITesingJsonFolders/GetAllCartRequest.json
    │           ├── ProductManagementApiTestingJsonFolders/ (Post/Put/Patch payloads)
    │           ├── UserManagementApiTestingJsonFolders/ (Post/Put/Patch payloads)
    │           └── JSONPlaceHolderAPITestingJsonFolder/ (Post & invalid payloads)
    └── test/
        ├── java/
        │   ├── PojoClasses/          # Request/Response POJOs (with Lombok) per module
        │   ├── Runner/
        │   │   └── TestRunner.java   # Cucumber JUnit runner + report lifecycle
        │   └── StepDefinition/       # Cucumber step definitions (one class per module)
        └── resources/
            ├── Features/             # Gherkin .feature files (7 files)
            ├── extent-config.xml     # Extent HTML report styling
            ├── extent.properties     # Extent report output config
            └── spark-config.xml      # Spark reporter customization
```

## Tested Modules (30 Test Cases)

| # | Feature File | Module | Base API | Test Cases |
|---|---|---|---|---|
| 1 | `UserManagementAPI.feature` | User Management (CRUD lifecycle) | FakeStore `/users` | TC-001 → TC-006 (GET all, GET by id, POST, PUT, PATCH, DELETE) |
| 2 | `ProductManagementAPI.feature` | Product Management | FakeStore `/products` | TC-007 → TC-012 (GET all, GET by category, POST, PUT, PATCH, DELETE) |
| 3 | `CartManagementAPI.feature` | Cart Management | FakeStore `/carts` | TC-013, TC-014 (Create cart, Get all carts) |
| 4 | `AuthenticationManagementAPI.feature` | Authentication | FakeStore `/auth/login` | TC-015 → TC-018 (Token generation, invalid username / password / credentials) |
| 5 | `JSONPlaceholderAPI.feature` | JSONPlaceholder API | jsonplaceholder.typicode.com | TC-019 → TC-024 (Users, posts by user, create post, comments, pagination) |
| 6 | `ErrorHandlingAPITesting.feature` | Error Handling | Mixed | TC-025 → TC-027 (Non-existent user → 404, invalid endpoint, invalid payload) |
| 7 | `PerformanceTesting.feature` | Performance | jsonplaceholder `/users`, `/posts` | TC-028 → TC-030 (Response-time and payload-size validation) |

## How It Works (Architecture Flow)

1. **Gherkin features** (`src/test/resources/Features/*.feature`) describe each test as numbered `Given` steps, e.g.
   `Given TestCase 1: Get all users using endpoint "/users"`.
2. **TestRunner.java** (`src/test/java/Runner/TestRunner.java`) runs Cucumber via JUnit with `@CucumberOptions` pointing at the features and the `StepDefinition` glue package. It attaches the `ExtentCucumberAdapter` plugin, initializes the Spark report (dark theme), sets REST Assured's default JSON parser, and flushes the report at the end.
3. **Step Definition classes** (`src/test/java/StepDefinition/`) map each Gherkin step to Java code. Each step:
   - Calls a helper in `RestUtils` to fire the REST request.
   - Deserializes the response into the matching **POJO** (`PojoClasses/...` using Lombok getters/setters, Jackson/Gson).
   - Logs status code, response time, key field values, and pass/fail status into the appropriate Extent report node.
4. **RestUtils.java** (`src/main/java/utilities/RestUtils.java`) is the central utility layer:
   - Holds both base URLs (`fakestoreapi.com`, `jsonplaceholder.typicode.com`).
   - Provides reusable request builders (`getALL`, `postCreateUser`, `putUpdateUser`, `PatchUpdateUser`, `deleteUser`, `postCreateCart`, plus JSONPlaceholder variants) using REST Assured with relaxed HTTPS validation and full request/response logging.
   - Creates the entire Extent report hierarchy (`createReport()`): 8 report modules, 30 test nodes named `TC-XXX | <description>`.
5. **Request payloads** live as JSON files under `src/main/resources/` and are loaded via `FileReadersUtils.extractResource()`. Response POJOs mirror the API schema (e.g., `User`, `Address`, `Geo`, `Name`, `Product`, `Rating`, `Cart`).

## How to Run

```bash
# Run all tests (Cucumber + JUnit runner)
mvn clean test

# Or via IDE: run src/test/java/Runner/TestRunner.java as a JUnit test
```

Generated report: `target/APIReport.html` (configured in `RestUtils.createReport()`) and the root-level `index.html`; the `test-reports/` folder contains earlier dashboard exports.

## Key Observations

- **Style**: Logging-oriented — most validations are reported through Extent (`log(Status.PASS/FAIL)`) rather than thrown JUnit assertions; failures in one step do not stop subsequent steps in a scenario (all steps chained with `And`).
- **All tests target live third-party mock APIs**, so results depend on network availability and the state of the public APIs.
- **Note**: `LoginRequest.json` targets `/auth/login` on FakeStore; token-generation tests (TC-015) validate the returned token response POJO.
- Report node IDs duplicate a bit (TC-016/017/018 appear in both Authentication and JSONPlaceholder modules) — cosmetic only.

## Summary

A Cucumber + REST Assured + Extent Reports Java framework providing automated functional, negative, and performance testing of an e-commerce store's REST APIs, organized cleanly by business module (Users, Products, Carts, Auth, Error Handling, Performance), driven by Gherkin feature files with reusable request utilities, typed POJO payloads, and consolidated HTML reporting.
