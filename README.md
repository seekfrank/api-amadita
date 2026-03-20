# API Mock Amadita

This project is an API automation framework for testing the Amadita Mock API using Java 17, Gradle, and various libraries such as RestAssured, Cucumber, and MockServer.

## Features
- MockServer integration for local API mocking.
- BDD scenarios using Cucumber.
- JSON Schema validation.
- Multi-environment support.
- Logging of requests and responses.
- OWASP security testing.

## Requirements
- Java 17
- Gradle
- MockServer 5.x

## Setup
1. Clone the repository.
2. Run `gradle build` to install dependencies.
3. Execute tests using `gradle test`.

## Project Structure
- `src/main/java`: Contains the main configuration and utility classes.
- `src/test/java`: Contains the test scenarios and step definitions.
- `src/test/resources`: Contains feature files and test data.

## Running Tests
To run tests, execute:
```
gradle test
```

## Generating Allure Reports
After running tests, generate the Allure report:
```
gradle allureServe
```

## MockServer
MockServer is used to simulate API responses. The server starts automatically before tests and stops after tests.

## Contributing
Feel free to fork the repository and submit pull requests.