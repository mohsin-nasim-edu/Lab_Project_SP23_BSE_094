describe("Pakwheels Negative Assertion Tests", () => {

  it("should not display the login success message", () => {

    cy.visit("/");

    cy.get("#success_div")
      .should("not.be.visible");

  });

});