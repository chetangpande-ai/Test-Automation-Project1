# Test Automation Project 1

Java Maven TestNG automation framework for User Management CRUD API tests.

## Tech Stack

- Java 17
- Maven
- TestNG
- REST Assured
- ExtentReports
- Log4j2
- Jackson JSON parser

## Framework Structure

```text
src
|-- main/java/com/chetanpande/automation
|   |-- api          Reusable API client and route constants
|   |-- config       Configuration reader
|   |-- reporting    Extent report helpers
|   |-- utils        JSON test-data utilities
|-- test/java/com/chetanpande/automation
|   |-- base         Shared test setup
|   |-- listeners    TestNG report/log listener
|   |-- tests/api    User Management CRUD tests
|-- test/resources
|   |-- config       Runtime properties
|   |-- testdata     JSON test data
```

## Run Tests

Run the full suite:

```bash
mvn clean test
```

Run only API tests:

```bash
mvn clean test -Dgroups=api
```

Run only User Management CRUD tests:

```bash
mvn clean test -Dgroups=user-management
```

## Configuration

Update `src/test/resources/config/config.properties` for API base URL and report/log settings.

Default tests use the public JSONPlaceholder API:

```text
https://jsonplaceholder.typicode.com
```

JSONPlaceholder simulates write operations. POST, PUT, PATCH, and DELETE return successful responses but do not persist changes.

## Reports And Logs

After execution:

- Extent report: `test-output/ExtentReport.html`
- Logs: `logs/automation.log`

## Design Standards

- Tests reuse `BaseApiTest`, `ApiClient`, `UserRoutes`, and JSON test data.
- Test classes contain assertions and flow only; endpoint and request details stay in reusable layers.
- Configuration and test data are externalized.
- Reporting and logging are centralized through TestNG listeners.
