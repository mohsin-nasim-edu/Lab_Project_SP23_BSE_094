import "./commands";

Cypress.on("uncaught:exception", (err) => {

  if (err.message.includes("Registration failed - push service not available")) {
    return false;
  }

});