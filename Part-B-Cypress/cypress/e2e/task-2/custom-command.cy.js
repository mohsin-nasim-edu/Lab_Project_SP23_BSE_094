it("should login using the custom command", () => {

    cy.visit("/")

    // Use the custom login command
    cy.login();

    // Verify successful login
    cy.get("#success_div")
        .should("be.visible")
        .and("contain.text", "Sign-In Successful");
});
