describe("Pakwheels Navigation Tests", () => {

  // Navigation Test 1
  it("should open a category page", () => {

    cy.visit("/");

    // click allow button on the notification popup
    // cy.handlePopup();

    // Click a category link
    cy.contains("li.dropdown > a", "New Cars").click();

    // Checks the Correct Pages opens
    cy.title().should("contain", "New Car");
    // Check that the URL changes
    cy.url().should("include", "/new-cars/");
  });


  // Navigation Test 2
  it("should visit two different pages", () => {

    cy.visit("/");

    // click allow button on the notification popup
    // cy.handlePopup();

    // 1. Click a category link
    cy.contains("li.dropdown > a", "New Cars").click();

    // Check the Page Title.
    cy.title().should("contain", "New Car");

    // Check Page heading.
    cy.contains("New Cars").should("be.visible");

    // 1. Click a category link
    cy.contains("li.dropdown > a", "Used Cars").click();

    // Check the Page Title.
    cy.title().should("contain", "Used Cars");

    // Check Page heading.
    cy.contains("Used Cars").should("be.visible");
  });

});