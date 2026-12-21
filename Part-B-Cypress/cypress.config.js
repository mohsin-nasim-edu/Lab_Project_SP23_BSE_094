const { defineConfig } = require("cypress");
require("dotenv").config();

module.exports = defineConfig({
  e2e: {
    baseUrl: "https://www.pakwheels.com/",
    specPattern: "cypress/e2e/**/*.cy.js",
    supportFile: "cypress/support/e2e.js",
    defaultCommandTimeout: 10000,
  },

  env: {
    PAKWHEELS_EMAIL: process.env.PAKWHEELS_EMAIL,
    PAKWHEELS_PASSWORD: process.env.PAKWHEELS_PASSWORD,
  },
});