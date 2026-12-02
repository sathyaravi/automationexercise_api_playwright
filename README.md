# APITest-data_LifeCycle_Framework

API test framework for the [Automation Exercise](https://automationexercise.com/api_list) account endpoints, built with Java, Playwright `APIRequestContext`, TestNG, and Allure reporting.

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 25 |
| API Client | Playwright for Java (`APIRequestContext`) |
| Test Framework | TestNG |
| JSON Assertions | Jayway JsonPath, Jackson |
| Reporting | Allure |
| Build Tool | Maven |

## What It Tests

The account lifecycle, run as a chain of independent test methods:

1. Create account (`POST /api/createAccount`)
2. Get account by email (`GET /api/getUserDetailByEmail`)
3. Update account (`PUT /api/updateAccount`)
4. Get account again and verify the update was saved
5. Delete account (`DELETE /api/deleteAccount`)

Each run creates a user with a unique email, and a cleanup hook deletes the user even if a test fails partway.

## Project Structure

```
src/
├── main/java/org/automation/
│   ├── clients/    # UserApiClient: wraps the Playwright API calls
│   ├── config/     # Config: base URL and settings
│   └── data/       # UserData: builds test users
└── test/
    ├── java/org/automation/
    │   ├── base/   # BaseApiTest: sets up and closes the API context
    │   └── tests/  # AccountAPITests
    └── resources/
        ├── testng.xml
        └── allure.properties
```

## Notes on This API

This site returns **HTTP 200 for every response, including errors**. The real result is in the `responseCode` field of the JSON body, so the tests assert on `responseCode` and not on the HTTP status. Requests also use form data, not JSON bodies.

## How to Run

Prerequisites: JDK 25 (or change `maven.compiler` in the pom), Maven. Playwright downloads what it needs on first run.

```bash
mvn clean test
mvn allure:report
```

Open `target/site/allure-maven-plugin/index.html` in a browser to see the report.

## Test Report

![Allure report](docs/allure-report.png)

## Coverage

- [x] Create account
- [x] Get account by email
- [x] Update account
- [x] Verify update (get after update)
- [x] Delete account
- [x] Allure reporting
- [ ] Data-driven negative tests (DataProvider)
- [ ] Verify get after delete returns not found

## Author

**Sathya Ravichandran**, QA Automation Engineer
[LinkedIn](www.linkedin.com/in/sathyakk) · [GitHub](https://github.com/sathyaravi)