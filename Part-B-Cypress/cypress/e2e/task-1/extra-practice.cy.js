describe("Pakwheels Practice Tests", () => {
  it("Checks whether a button, image, or text is visible on the page", () => {
    cy.visit("/");

    // Click allow button on the notification popup
    // cy.handlePopup();

    // Check for Text on the Page.
    cy.contains("Sell Your Car on PakWheels").should("be.visible");

    // Check for Search Button on the Page.
    cy.get("#home-search-btn").should("be.visible");

    // Check for Slider Image on the Page.
    cy.get(".lazy-car-slider").should("be.visible");
  });

  it("should select a city from the dropdown", () => {
    cy.visit("/");

    // Click allow button on the notification popup
    // cy.handlePopup();

    // Open the city dropdown
    cy.get("#UsedCity_chzn .chzn-single").click();

    // Search for Lahore
    cy.get("#UsedCity_chzn .chzn-search input").type("Lahore");

    // Select Lahore
    cy.contains("#UsedCity_chzn .chzn-results li", "Lahore").click();

    // Check that Lahore is selected
    cy.get("#UsedCity_chzn .chzn-single").should("contain", "Lahore");
  });

  it("should log out successfully", function () {
    const email = Cypress.env("PAKWHEELS_EMAIL");
    const password = Cypress.env("PAKWHEELS_PASSWORD");

    if (!email || !password) {
      this.skip();
    }

    cy.visit("/");

    // Login
    cy.contains("Sign In").click();
    cy.contains("Continue with Email").click();

    cy.get('input[name="username"]').type(email);
    cy.get('input[name="password"]').type(password);

    cy.get("#email-submit-btn")
      .should("be.visible")
      .and("contain.text", "Sign In")
      .click();

    // Verify successful login
    cy.get("#success_div")
      .should("be.visible")
      .and("contain.text", "Sign-In Successful");

    // Check that the user menu is visible
    cy.get("#user-menu").should("be.visible");

    // Open the user dropdown
    cy.get("#user-menu").find("a.username").click();

    // Click Sign Out
    cy.get("#user-menu").find('a[href="/logout"]').should("be.visible").click();

    // Verify logout
    cy.get("#user-menu").should("not.exist");
  });

  it("should take a screenshot of the homepage", () => {
    cy.visit("/");

    // Capture the homepage
    cy.screenshot("pakwheels-homepage");

    // Verify the homepage
    cy.contains("Find Used Cars in Pakistan").should("be.visible");
  });
});
