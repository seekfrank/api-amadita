# API Amadita v1

This project is a QA automation framework for testing the Amadita API using Java 17, Gradle, JUnit 5, Cucumber, RestAssured, and WireMock.

## Features
- Mock server setup with WireMock 3.x.
- Service layer abstraction for API calls.
- Stubs for mocking API responses.
- Multi-environment support.
- Logging with Log4j2.
- Allure reporting.

## Prerequisites
- Java 17
- Gradle

## Setup
1. Clone the repository.
2. Run `gradle build` to build the project.
3. Run tests with `gradle test`.

## Running Tests
- Tests are located in `src/test/java/com/amadita/tests`.
- Mock server is automatically started and stopped during test execution.

## Reporting
- Allure reports are generated after test execution. Use `gradle allureServe` to view the report.

## Mock Server
- WireMock is used to simulate API responses.
- Stubs are defined in `APIAmaditav1MockStubs.java`.

## Configuration
- Update `config.properties` for environment-specific configurations.

## Contributing
- Follow the coding standards and guidelines provided in the project documentation.
- Ensure all tests pass before submitting a pull request.

## License
This project is licensed under the MIT License.
