describe("Pakwheels Assertion Tests", () => {

   // Visit homepage before every test
  beforeEach(() => {
    cy.visit("/");

    // Click allow button on the notification popup
    // cy.handlePopup();
  });

  // Assertion 1: Check whether an element is visible
  it("should check whether the search field is visible", () => {

    // cy.visit("/");(TO BE DONE VIA beforeEach block)

    // Click allow button on the notification popup
    // cy.handlePopup(); (TO BE DONE VIA beforeEach block)

    cy.get(".post-an-ads")
      .should("be.visible");

  });


  // Assertion 2: Check the exact text of an element
  it("should check the default city dropdown text", () => {

    // cy.visit("/");

    // Click allow button on the notification popup
    // cy.handlePopup();    

    cy.get("#UsedCity_chzn .chzn-single span")
      .should("have.text", "All Cities");

  });

  // Assertion 3: Check an element's attribute
  it("should check the New Cars link URL", () => {

    // cy.visit("/");

    cy.contains("li.dropdown > a", "New Cars")
      .should("have.attr", "href", "/new-cars/");
  });

});