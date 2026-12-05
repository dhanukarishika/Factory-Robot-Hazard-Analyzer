# Factory Robot Hazard Analyzer

A console-based Java application that calculates factory robot hazard risk from arm precision, worker density and machinery state. Built as a modular object-oriented project demonstrating input validation, a checked custom exception, enums, the Strategy pattern, a simple Factory, and unit testing.

## Requirements

- Java 17 or later
- Maven 3.8 or later (for automated JUnit tests)
- VS Code with Java Extension Pack, or IntelliJ IDEA

## Functionality

The program reads three inputs:

| Input | Valid values |
| --- | --- |
| Arm precision | `0.0` through `1.0`, inclusive |
| Worker density | `1` through `20`, inclusive |
| Machinery state | `Worn`, `Faulty`, `Critical` (case-sensitive) |

The calculation is:

`risk = ((1.0 - armPrecision) * 15.0) + (workerDensity * machineRiskFactor)`

| Machinery state | Risk factor |
| --- | ---: |
| Worn | 1.3 |
| Faulty | 2.0 |
| Critical | 3.0 |

Validation happens in this order: arm precision, worker density, then machinery state. Failures throw `RobotSafetyException` with the exact assignment messages:

- `Error: Arm precision must be 0.0-1.0`
- `Error: Worker density must be 1-20`
- `Error: Unsupported machinery state`

Malformed numeric console input is handled with `Error: Invalid numeric input`.

## Running the application

From the project root:

```bash
mvn clean test
mvn exec:java
```

Alternatively, compile and run directly with a JDK:

```bash
mkdir -p out
javac -d out $(find src/main/java -name '*.java')
java -cp out com.factory.robot.FactoryRobotHazardAnalyzer
```

Example input:

```text
0.5
10
Critical
```

Result:

```text
Enter Arm Precision (0.0 - 1.0):
Enter Worker Density (1 - 20):
Enter Machinery State (Worn/Faulty/Critical):
Robot Hazard Risk Score: 37.5
```

## Package structure

```text
src/main/java/com/factory/robot/
  FactoryRobotHazardAnalyzer.java  Console entry point
  auditor/RobotHazardAuditor.java    Validates and computes hazard scores
  enums/MachineryState.java        Supported states and factors
  exception/RobotSafetyException.java  Checked domain exception
  factory/MachineryRiskFactory.java     Selects strategy for machine state
  model/RobotHazardInput.java          Immutable input object
  strategy/                           Interface and three concrete strategies
  validation/HazardInputValidator.java Input verification
src/test/java/com/factory/robot/       JUnit 5 tests
```

## Use-case mapping

| Use case | Capability demonstrated |
| --- | --- |
| UC1 | Program entry point and console output |
| UC2 | Scanner input for the three hazard parameters |
| UC3 | Formula and machine-state multiplication |
| UC4 | Range checking and conditions |
| UC5 | Separate auditor method |
| UC6 | Custom checked exception and try/catch |
| UC7 | Case-sensitive state mapping |
| UC8 | Modular OOP design, factories, strategies, tests |

**Git note:** This archive contains the final application. It does not contain eight incremental revisions or Git commits. For genuine incremental feature-branch history, implement and commit the use cases separately. See `GIT_SETUP.md`.
