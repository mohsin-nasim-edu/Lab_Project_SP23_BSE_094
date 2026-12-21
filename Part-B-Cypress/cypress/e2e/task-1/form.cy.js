describe("Pakwheels Form Tests", () => {

  // Form Test 1
  it("should search for used cars", () => {

    cy.visit("/");

    // Click allow button on the notification popup
    // cy.handlePopup();

    // Enter car name
    cy.get("#home-query")
      .should("be.visible")
      .type("Honda Civic");

    // Select Lahore from the city dropdown
    cy.get("#UsedCity_chzn .chzn-single").click();
    cy.get("#UsedCity_chzn .chzn-search input").type("Lahore");
    cy.contains("#UsedCity_chzn .chzn-results li", "Lahore").click();

    // Click search button
    cy.get("#home-search-btn").click();

    // Check that search results page opens
    cy.url().should("include", "used-cars");

  });

});