# Understand the Full Project Folder Structure:

## Folder `Part-A-Cucumber`
- Contains full Cucumber Project.
- To run all the test run these command from Repo Root:
    - `cd Part-A-Cucumber`
    - `mvn clean test`
- To run specific tests run these commands:
    - Run Smoke Tests : `mvn test "-Dcucumber.filter.tags=@smoke"`
    - Run Regression Tests : `mvn test "-Dcucumber.filter.tags=@regression"`
    - Run Negative Tests : `mvn test "-Dcucumber.filter.tags=@negative"`
    - Exclude Negative Tests : `mvn test "-Dcucumber.filter.tags=not @negative"`
    - Run Smoke or Regression Tests : `mvn test "-Dcucumber.filter.tags=@smoke or @regression"`
- For more details visit this `Part-A-Cucumber` README.md:
    - [Part A README](/Part-A-Cucumber/README.md)
- Here is the Cucumber Report:
    - [Cypress Report](/Part-A-Cucumber/cucumber-report.html)

## Folder `Part-B-Cypress`
- Contains full Cypress Project.
- To run all the test run these command from Repo Root:
    - `cd Part-B-Cypress`
    - To run test Cypress GUI: `npx cypress open`
    - To run test in Headless mode: `npx cypress run`
- To run the specific test run these command from `Part-B-Cypress`.
    - `npx cypress run --spec "cypress/e2e/task-1/login.cy.js"`
- For more details visit this `Part-B-Cypress` README.md:
    - [Part B README](/Part-B-Cypress/README.md)

## Folder `Part-C-DVWA`
- Contains the Word file containing the full Part-C and all the DVWA related things:
    - [Part C Word File](/Part-C-DVWA/SP23-BSE-094(Part-C-DVWA).docx)