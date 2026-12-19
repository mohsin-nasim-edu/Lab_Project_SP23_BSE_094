# Part A — Behaviour Driven Development (Cucumber)

This project implements Behaviour Driven Development (BDD) using Cucumber, Java, Maven, and JUnit 5.

The system under test is a Shopping Cart application. The project uses Gherkin feature files to describe expected shopping-cart behaviour and Java step definitions to connect those scenarios to the application logic.

## TASK 1A. Setup

## Setup Details

Install the following software:

1. Java Development Kit (JDK 17 or higher).
2. Apache Maven.
3. Visual Studio Code or another Java IDE.
4. Git and GitHub.

Verify the installations using:

```powershell
java -version
javac -version
mvn -version
```

## Maven Dependencies

The project uses the following dependencies:

- `cucumber-java`
- `cucumber-junit-platform-engine`
- `junit-platform-suite`
- `junit-jupiter`

These dependencies are configured in the project's `pom.xml` file.

## How to run Tests

Open a terminal in the project root directory. and Run the following Command

```powershell
mvn test
```

### Clean and run tests

```powershell
mvn clean test
```

The `clean` command removes the previous build output before executing the tests.