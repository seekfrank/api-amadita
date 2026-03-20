# API Mock Amadita

This project is an API automation framework for testing the Amadita Mock API using Java 17, Gradle, and various testing libraries.

## Features
- Mock server setup using WireMock
- API testing with RestAssured
- Behavior-driven development (BDD) with Cucumber
- Test reporting with Allure
- Logging with Log4j2
- JSON Schema Validation
- OWASP Security Testing
- Multi-environment support

## Requirements
- Java 17
- Gradle

## Setup
1. Clone the repository.
2. Run `gradle build` to install dependencies.
3. Run `gradle test` to execute tests.
4. Generate Allure report using `gradle allureServe`.

## Project Structure
- `src/main/java`: Contains the main application code.
- `src/test/java`: Contains test code.
- `src/test/resources`: Contains test resources such as feature files and JSON schemas.

## Running Tests
To run tests, execute:
```
gradle test
```

To view the Allure report:
```
gradle allureServe
```
