describe("Pakwheels Alias Tests", () => {

  it("should use an alias for the car search field", () => {

    cy.visit("/");

    // cy.handlePopup();

    // Save the search field as an alias
    cy.get("#home-query").as("carSearch");

    // Use the alias to enter a car name
    cy.get("@carSearch").type("Toyota Corolla");

    // Use the same alias to check the entered value
    cy.get("@carSearch")
      .should("have.value", "Toyota Corolla");
  });

});