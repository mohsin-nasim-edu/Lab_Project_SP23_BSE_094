Cypress.Commands.add("login", () => {

  const email = Cypress.env("PAKWHEELS_EMAIL");
  const password = Cypress.env("PAKWHEELS_PASSWORD");

  if (!email || !password) {
    throw new Error("Please configure PakWheels credentials in the .env file");
  }

  // Open login form
  cy.contains("Sign In").click();
  cy.contains("Continue with Email").click();

  // Enter login credentials
  cy.get('input[name="username"]').type(email);
  cy.get('input[name="password"]').type(password);

  // Submit login form
  cy.get("#email-submit-btn").click();

});

Cypress.Commands.add("handlePopup", () => {
  cy.get("body").then(($body) => {
    const popupButton = $body.find(
      ".notification-prompt .deny-btn"
    );

    if (popupButton.length > 0) {
      cy.wrap(popupButton).click({ force: true });
    }
  });
});