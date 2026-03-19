# API Amadita Automation Framework

## Overview
This project automates API testing for the Amadita Mock-First API using Java 17, Gradle, and RestAssured. It includes support for multi-environment configurations, JSON schema validation, and logging.

## Features
- **Login Service Automation**: Covers authentication endpoints.
- **BDD Testing**: Scenarios written in Gherkin syntax.
- **Multi-environment support**: Configurable base URLs.
- **Logging**: Request and response logging.
- **Allure Reports**: Integrated reporting.

## Requirements
- Java 17
- Gradle

## Setup
1. Clone the repository.
2. Run `gradle build` to compile the project.
3. Execute tests using `gradle test`.

## Folder Structure
- `src/main/java`: Contains service and configuration classes.
- `src/test/java`: Contains test classes.
- `src/test/resources/features`: Contains BDD feature files.

## Running Tests
Use the following command to run tests:
```bash
gradle test
```

## Reporting
Allure reports are generated automatically. To view the report:
```bash
allure serve build/allure-results
```
