# API Amadita Mock Project

## Overview
This project is a mock-first automation framework for testing the Amadita API. It uses WireMock for mocking endpoints, RestAssured for API testing, and follows clean architecture principles.

## Features
- Mock server setup using WireMock.
- Service layer abstraction for API calls.
- Dynamic port configuration for local and CI environments.
- Logging and validation of API responses.

## Requirements
- Java 17
- Gradle

## Setup
1. Clone the repository.
2. Run `gradle build` to compile the project.
3. Execute tests using `gradle test`.

## Structure
- `src/main/java`: Contains configuration and service layer classes.
- `src/test/java`: Contains mock server setup, stubs, and test cases.

## Running Tests
1. Start the mock server.
2. Execute tests using `gradle test`.

## Dependencies
- RestAssured
- WireMock
- JUnit 5
- Log4j2
- Allure

## License
MIT License.