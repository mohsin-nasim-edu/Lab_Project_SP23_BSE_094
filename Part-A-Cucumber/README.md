# Part A — Behaviour Driven Development (Cucumber)
This project implements Behaviour Driven Development (BDD) using Cucumber, Java, Maven, and JUnit 5.

## TASK 1

## TASK 1A. Setup

## Setup Details
Installed Software:
1. Java JDK 17+.
2. Apache Maven.
3. Visual Studio Code.
4. Git and GitHub.

## Maven Dependencies

The project uses following dependencies:

- `cucumber-java`
- `cucumber-junit-platform-engine`
- `junit-platform-suite`
- `junit-jupiter`

## How to run Tests

Open a terminal in the Part-A-Cucumber directory. and Run the following Command

```powershell
mvn test
```

### Clean and run tests

```powershell
mvn clean test
```

The `clean` command removes the previous build output before executing the tests.

## Cucumber Test Runner

The Cucumber Test Runner is located at `powershell src/test/java/runner/RunCucumberTest.java`

It uses JUnit Platform Suite annotations to execute Cucumber scenarios from `powershell src/test/resources/features`

## TASK 1B. Feature File

Cucumber is used to test the shopping cart through feature files written in Gherkin syntax.

The feature file is located at `powershell src/test/resources/features/cart.feature`

Added the Following Scenarios in `cart.feature`:

- Adding one item to the cart.

- Adding the same item twice.

- Removing an item from the cart.

- Checking that an empty cart has a total of $0.

- Calculating the subtotal of mixed items.

- Charging shipping when the subtotal is below $50.

- Providing free shipping when the subtotal is $50 or more.

## TASK 1C. Step Definitions

Cucumber step definitions were implemented in Java under `src/test/java`

The step definitions connect the Gherkin steps to the actual shopping cart code.

Here is the Screenshot of the error snippets before the step definition:

### Screenshots:

#### Screenshot 1:
![Screenshot of the error snippets before the step definition](../Screenshots/Part-A-Task-1C-1.png)

#### Screenshot 2:
![Screenshot of the error snippets before the step definition](../Screenshots/Part-A-Task-1C-2.png)

## TASK 1D. Shopping Cart Implementation

The shopping cart business logic is implemented in `src/main/java/shop/Cart.java`:

The Cart class handles:

- Adding products to the cart.

- Maintaining product quantities.

- Removing products.

- Calculating the cart subtotal.

- Calculating shipping charges.

- Returning cart information for verification.

## TASK 1E. Negative Scenarios

Three additional scenarios were implemented to verify that invalid operations are handled correctly.

These scenarios cover:

- Zero Quantity

- Maximum Quantity

- Removed Item

## TAG COMMANDS

 - Run Smoke Tests : `mvn test "-Dcucumber.filter.tags=@smoke"`
 - Run Regression Tests : `mvn test "-Dcucumber.filter.tags=@regression"`
 - Run Negative Tests : `mvn test "-Dcucumber.filter.tags=@negative"`
 - Exclude Negative Tests : `mvn test "-Dcucumber.filter.tags=not @negative"`
 - Run Smoke or Regression Tests : `mvn test "-Dcucumber.filter.tags=@smoke or @regression"`

## TEST RESULTS SCREENSHOTS

See Screenshots of all the test running in `Screenshots`:

### Screenshot - 1
![Screenshot of all the test running](../Screenshots/All-Test-Running-1.png)

### Screenshot - 2
![Screenshot of all the test running](../Screenshots/All-Test-Running-2.png)

### Screenshot - 3
![Screenshot of all the test running](../Screenshots/All-Test-Running-3.png)

### Screenshot - 4
![Screenshot of all the test running](../Screenshots/All-Test-Running-4.png)

### Screenshot - 5
![Screenshot of all the test running](../Screenshots/All-Test-Running-5.png)

See Screenshot of Smoke Test run in `Screenshots`:

### Screenshot - 6
![Screenshot of Smoke Test](../Screenshots/Smoke-Tag-Test.png)