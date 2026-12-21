describe("Pakwheels Login Tests", () => {

  // Login Test 1
  it("should login with valid credentials", function () {

    const email = Cypress.env("PAKWHEELS_EMAIL");
    const password = Cypress.env("PAKWHEELS_PASSWORD");

    // Skip if test credentials are not configured
    if (!email || !password) {
      this.skip();
    }

    cy.visit("/");

    cy.contains("Sign In").click();

    cy.contains("Continue with Email").click();

    cy.get('input[name="username"]')
      .should("be.visible")
      .type(email);

    cy.get('input[name="password"]')
      .should("be.visible")
      .type(password);

    cy.get("#email-submit-btn")
      .should("be.visible")
      .and("contain.text", "Sign In")
      .click()

    // Check that login was successful
    cy.get("#success_div")
      .should("be.visible")
      .and("contain.text", "Sign-In Successful");
  });


  // Login Test 2
  it("should show an error for incorrect password", () => {

    cy.visit("/");

    cy.contains("Sign In").click();

    cy.contains("Continue with Email").click();

    cy.get('input[name="username"]')
      .should("be.visible")
      .type("test@example.com");

    cy.get('input[name="password"]')
      .should("be.visible")
      .type("WrongPassword");

    cy.get("#email-submit-btn")
      .should("be.visible")
      .and("contain.text", "Sign In")
      .click()

    // Verify that an error appears
    cy.get(".text-error")
      .should("be.visible")
      .and("contain.text", "You have provided invalid information.");
  });


  // Login Test 3
  it("should show validation when login fields are empty", () => {

    cy.visit("/");

    cy.contains("Sign In").click();

    cy.contains("Continue with Email").click();

    cy.get('input[name="username"]')
      .should("be.visible");

    cy.get('input[name="password"]')
      .should("be.visible");

    cy.get("#email-submit-btn")
      .should("be.visible")
      .and("contain.text", "Sign In")
      .click()

    // Check that the fields remain empty
    cy.get(".parsley-required")
      .should("be.visible")
      .and("contain.text", "This value is required.");
  });

});