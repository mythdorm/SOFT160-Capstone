# Burn Plan Evaluation App

The Burn Plan Evaluation App is designed to assist with evaluating burn plans for fire management. It uses weather data
from OpenWeather to assess conditions and determine if a burn plan is feasible. The app calculates various factors,
including the desirability of burns, wind conditions, and time windows for safe execution.

Project status: Mostly finished, still missing features

Authors:

* Ana LaFrance
* Nhi Luu
* Minh Pham
* Jayden Nunes
* Noah Croghan

## Assumptions Made

- **OpenWeather API Key**: It is assumed that the user has a valid OpenWeather API key configured in the app, which is
  required to fetch weather data.
- **Date Formatting**: The date provided by the user must follow a specific format and be no more than five days from
  the current date. If an invalid date is entered, the app will prompt for re-entry.

## Dependencies

The Burn Plan Evaluation App depends on the following software:

- **OpenWeather API**: For retrieving weather forecast data.
- **OpenWeather REST Connector**: Provided by the instructors for handling OpenWeather API connections.
- **JUnit**: For running unit tests JUnit 4 .
- **Maven**: For building and packaging the application.

## Building - NOTICE: This section does not work as intended

The app can be built and packaged as a JAR by running `mvn package` from the root folder. Maven will compile the code
and package it into a JAR file. The user can also import the project into IntelliJ, which will build the classes and
allow you to run the application.

To build the app:

1. Open a terminal in the root folder.
2. Run the following command:
    ```
    mvn package
    ```
3. The JAR file will be generated in the `target/` directory.

## Running

Once the app is built, you can run it by executing the following command:
java -jar burn_plan_evaluation_app.jar

where `burn_plan_evaluation_app.jar` is the name of the JAR that was built (the name may vary based on your Maven
configuration).

The app will prompt for the URI, port number, and login credentials for the OpenWeather server. After entering this
information, the app will ask for a patient ID (or a burn plan ID in this case). The app will generate a report based on
the input data.

## Project Organization

The project is structured into several key folders and files:

- **documentation/**: Contains project-related documentation.
- **src/**: The source code for the app.
    - **main/**: Where functionality for the app is implemented.
        - **java/edu/unl/cse/soft160/group03/burnplan/evaluator**: Main Java package for the app.
            - **BurnPlanEvaluationApp.java**: The main class that runs the app.
            - **BurnPlanEvaluationAlgorithm.java**: Contains the evaluation algorithm logic.
            - **BurnPlan.java**: Represents the burn plan data structure.
            - **BurnDetermination.java**: Determines burn parameters.
            - **BurnType.java**: Defines different types of burns.
            - **Desirability.java**: Class for evaluating desirability conditions for burns.
            - **EquipmentName.java**: Handles equipment-related data.
            - **LandType.java**: Manages land types used in the evaluation.
            - **Supply.java**: Deals with supply-related data.
            - **TimeWindow.java**: Manages the time window data.
            - **Validator.java**: Validates various input data.
            - **Weather.java**: Handles weather data input.
            - **WeatherParameter.java**: Represents weather parameters.
            - **WindDirection.java**: Represents wind direction data.
        - **resources/forecast**: Contains OpenWeather Forecast JSON data for manual system tests
        - **test/**: Contains unit tests for the algorithm.
- **pom.xml**: Maven project configuration file.
- **README.md**: This file containing project details and instructions.
- **system_tests/**: Directory containing manual system test instructions

## Testing & Test Results

The Burn Plan Evaluation App has been verified with automated unit tests and manual system tests:

### Unit Tests

Unit tests cover the core components of the app, ensuring that individual classes and methods function correctly. The
unit tests achieve 100% code coverage of the logic developed. The unit tests are located in the `test` folder.

### System Tests

System tests verify the app's behavior as a whole. These tests ensure that the app interacts properly with the
OpenWeather API and generates correct reports based on the input data.

- System tests are documented in the `system_tests` folder.
- Each test includes the steps to reset the environment, run the app, and verify the output against expected results.

The app passes all unit and system tests, achieving the desired functionality without errors.

## Known Issues

- No UI testing, security testing, or load/stress testing has been performed for this milestone.
- Any unresolved issues are tracked in the issue tracker.