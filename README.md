
# Factory Robot Hazard Analyzer

## Overview

Factory Robot Hazard Analyzer is a Java-based console application designed to evaluate factory robot hazard risks using arm precision, worker density, and machinery condition.

The project demonstrates Java fundamentals, Object-Oriented Programming (OOP), modular application design, input validation, and custom exception handling.

## Technologies Used

- Java 17
- Maven
- JUnit 5
- Git and GitHub
- Visual Studio Code

## Features

- Accept robot arm precision, worker density, and machinery state.
- Validate inputs against predefined safety constraints.
- Calculate hazard risk scores using a mathematical formula.
- Handle invalid inputs using a custom exception.
- Map machinery conditions to specific risk factors.
- Separate business logic, validation, and user interaction.
- Support automated unit testing.

## Hazard Risk Calculation

The hazard risk score is calculated using:

Hazard Risk = ((1.0 - Arm Precision) * 15.0) + (Worker Density * Machine Risk Factor)

### Machinery Risk Factors

| Machinery State | Risk Factor |
|-----------------|-------------|
| Worn | 1.3 |
| Faulty | 2.0 |
| Critical | 3.0 |

## Input Validation

| Parameter | Valid Values |
|-----------|--------------|
| Arm Precision | 0.0 to 1.0 |
| Worker Density | 1 to 20 |
| Machinery State | Worn, Faulty, Critical |

Machinery state validation is case-sensitive.

## Use Cases

| Use Case | Description |
|----------|-------------|
| UC1 | Display Static Hazard Message |
| UC2 | Accept Robot Hazard Inputs |
| UC3 | Calculate Hazard Risk Score |
| UC4 | Introduce Input Validation |
| UC5 | Refactor Validation into a Separate Method |
| UC6 | Introduce RobotSafetyException |
| UC7 | Machinery State Risk Mapping |
| UC8 | Fully Modular OOP-Compliant Hazard Analyzer |

## Project Structure

The application follows a modular package structure to separate its responsibilities.

- `auditor` - Hazard risk calculation
- `enums` - Machinery state definitions
- `exception` - Custom safety exceptions
- `factory` - Object creation
- `model` - Robot hazard data
- `strategy` - Risk calculation strategies
- `validation` - Input validation
- `test` - Automated unit tests

## Running the Application

Compile the project using Maven:

```bash
mvn clean compile
```

Execute the application using the configured main class in your IDE.

Run the automated tests:

```bash
mvn test
```

## Sample Output

```text
Enter Arm Precision (0.0 - 1.0):
0.5
Enter Worker Density (1 - 20):
10
Enter Machinery State (Worn/Faulty/Critical):
Critical
Robot Hazard Risk Score: 37.5
```

## Git Workflow

The project follows a feature-based Git workflow:

1. Maintain `main` as the primary repository branch.
2. Use `develop` for integrating completed features.
3. Implement each use case in a separate feature branch.
4. Commit and push each use case independently.
5. Merge completed features into `develop`.
6. Integrate the completed application into `main` when required.

## Author

Dhanuka Rishika

## Conclusion

The Factory Robot Hazard Analyzer demonstrates the progressive development of a Java application, from basic console interaction to modular OOP design and exception handling.
