# API Mock Amadita

This project is an API automation framework built using Java 17, Gradle, and RestAssured. It uses WireMock for mocking API responses and follows best practices for clean architecture and service layer design.

## Features
- Mock server setup using WireMock
- API testing with RestAssured
- BDD scenarios using Cucumber
- JSON Schema validation
- Logging with Log4j2
- Multi-environment support
- Allure reporting

## Requirements
- Java 17
- Gradle

## How to Run
1. Clone the repository.
2. Run `gradle clean test` to execute the tests.
3. View the Allure report by running `allure serve build/allure-results`.

## Project Structure
- `src/main/java`: Contains the main application code.
- `src/test/java`: Contains test cases and mock server configurations.
- `src/test/resources`: Contains test data and feature files.

## Multi-Environment Support
The framework supports multiple environments. Configure the environment properties in the `src/test/resources/config` folder.

## Mock Server
The mock server is implemented using WireMock. It starts automatically before tests and stops after tests.

## Logging
Log4j2 is used for logging request and response details. Logs are stored in the `logs` folder.

## Reporting
Allure is used for generating test reports. Reports are saved in the `build/allure-results` folder.

## Contributing
Feel free to fork this repository and contribute by submitting pull requests.