# Part B — Cypress E2E Testing

## Website choosen for Testing

Website: Pakwheels

URL: https://www.pakwheels.com/

## How to Run the Tests

### Run test via Cypress GUI

To run the Cypress Tests via GUI, from the Folder `Part-B-Cypress`, run the following command:
- `npx cypress open`
- Select E2E Testing.
- Select the preffered browser.
- Click the Test you want to run to from the Dashboard.

### Run test in Headless Mode

To run all the test at once, run the following command:
- `npx cypress run`

To run a specific test, such that login form tests, run the following command:
- `npx cypress run --spec "cypress/e2e/task-1/login.cy.js"`

## Screenshots of Test Passing

### Cypress Login Test running using GUI: 

#### Screenshot - 1: Cypress Login Test running using GUI - 1
![Cypress Login Test running using GUI - 1](../Screenshots/Cypress-Login-Test-GUI-1.png)

#### Screenshot - 2: Cypress Login Test running using GUI - 2
![Cypress Login Test running using GUI - 2](../Screenshots/Cypress-Login-Test-GUI-2.png)

### Cypress Login Test running in Headless Mode:

#### Screenshot - 3: Cypress Login Test running in Headless Mode
![Cypress Login Test running in Headless Mode](../Screenshots/Cypress-Login-Test-Terminal.png)

## One thing I found difficult and how I solved it
The website https://www.pakwheels.com/, shows the notification permission popup when ever the wesbite reloaded, if you don't add the permission either Allow or Deny. In starting I'm running all the tests using Cypress GUI, and directly allowing the notification popup using cypress, but from the chrome setting didn't set any permission. Till here it works perfectly fine. But as soon as I shifted to headless mode it start showing the error unable to found that notification Allow button. Then I realizes that in headless mode there notification popup, so properly added the `handlepopup` function in `support/commands.js`, first it checks if the popup appears and then it click the allow button if the popup is visible.