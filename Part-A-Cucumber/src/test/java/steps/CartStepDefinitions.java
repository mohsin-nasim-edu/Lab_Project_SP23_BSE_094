package steps;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.ParameterType;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.*;

public class CartStepDefinitions {

    private final World world;

    public CartStepDefinitions(World world) {
        this.world = world;
    }

    // Hooks

    @Before
    public void create_new_cart() {
        world.cart = new shop.Cart();
        world.caughtException = null;
    }

    @After
    public void clean_up() {
        world.cart = null;
        world.caughtException = null;
    }

    @AfterStep
    public void check_failed_step(Scenario scenario) {
        if (scenario.isFailed()) {
            System.out.println("Scenario failed: " + scenario.getName());
        }
    }

    // Custom Parameter Type

    @ParameterType("\\$\\d+\\.\\d{2}")
    public BigDecimal money(String value) {
        return new BigDecimal(value.substring(1));
    }

    // Given

    @Given("the customer has an empty cart")
    public void customer_has_empty_cart() {
        assertTrue(world.cart.isEmpty());
    }

    @Given("the customer has {int} {string} in the cart")
    public void customer_has_items_in_cart(int quantity, String item) {
        world.cart.addItem(item, quantity);
    }

    @Given("the customer has {int} {string}, {int} {string} and {int} {string} in the cart")
    public void customer_has_mixed_items(
            int quantity1, String item1,
            int quantity2, String item2,
            int quantity3, String item3) {

        world.cart.addItem(item1, quantity1);
        world.cart.addItem(item2, quantity2);
        world.cart.addItem(item3, quantity3);
    }

    @Given("the customer has {int} {string} and {int} {string} in the cart")
    public void customer_has_two_types_of_items(
            int quantity1, String item1,
            int quantity2, String item2) {

        world.cart.addItem(item1, quantity1);
        world.cart.addItem(item2, quantity2);
    }

    @Given("the customer adds these items")
    public void customer_adds_these_items(DataTable dataTable) {

        List<Map<String, String>> items =
                dataTable.asMaps(String.class, String.class);

        for (Map<String, String> item : items) {
            String name = item.get("item");
            int quantity = Integer.parseInt(item.get("quantity"));

            world.cart.addItem(name, quantity);
        }
    }

    @Given("the cart contains {int} Pens, {int} Notebooks, {int} Backpacks and {int} Headphones")
    public void cart_contains_items_for_discount(
            int pens, int notebooks, int backpacks, int headphones) {

        if (pens > 0) {
            world.cart.addItem("Pen", pens);
        }

        if (notebooks > 0) {
            world.cart.addItem("Notebook", notebooks);
        }

        if (backpacks > 0) {
            world.cart.addItem("Backpack", backpacks);
        }

        if (headphones > 0) {
            world.cart.addItem("Headphones", headphones);
        }
    }

    // When

    @When("the customer adds {int} {string} to the cart")
    public void customer_adds_item(int quantity, String item) {
        try {
            world.cart.addItem(item, quantity);
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @When("the customer removes {int} {string} from the cart")
    public void customer_removes_item(int quantity, String item) {
        try {
            world.cart.removeItem(item, quantity);
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @When("the customer applies discount code {string}")
    public void customer_applies_discount_code(String code) {
        try {
            if (!"NONE".equals(code)) {
                world.cart.applyDiscount(code);
            }
        } catch (IllegalArgumentException e) {
            world.caughtException = e;
        }
    }

    @When("the customer checks the cart subtotal")
    public void customer_checks_subtotal() {
        // Subtotal is checked in the Then step.
    }

    @When("the customer checks the cart total")
    public void customer_checks_total() {
        // Total is checked in the Then steps.
    }

    // Then

    @Then("the cart should contain {int} {string}")
    public void cart_should_contain_item(int quantity, String item) {
        assertEquals(quantity, world.cart.getItemQuantity(item));
    }

    @Then("the cart should contain {int} {string}, {int} {string} and {int} {string}")
    public void cart_should_contain_mixed_items(
            int quantity1, String item1,
            int quantity2, String item2,
            int quantity3, String item3) {

        assertEquals(quantity1, world.cart.getItemQuantity(item1));
        assertEquals(quantity2, world.cart.getItemQuantity(item2));
        assertEquals(quantity3, world.cart.getItemQuantity(item3));
    }

    @Then("the cart should be empty")
    public void cart_should_be_empty() {
        assertTrue(world.cart.isEmpty());
    }

    @Then("the cart subtotal should be ${int}")
    public void cart_subtotal_should_be(int subtotal) {
        assertEquals(subtotal, world.cart.getSubtotal());
    }

    @Then("the shipping cost should be ${int}")
    public void shipping_cost_should_be(int shipping) {
        assertEquals(shipping, world.cart.getShippingCost());
    }

    @Then("the cart final total should be ${int}")
    public void cart_final_total_should_be(int total) {
        assertEquals(
                0,
                world.cart.getTotal().compareTo(BigDecimal.valueOf(total))
        );
    }

    @Then("the cart should not contain {string}")
    public void cart_should_not_contain_item(String item) {
        assertEquals(0, world.cart.getItemQuantity(item));
    }

    @Then("the cart should reject the request")
    public void cart_should_reject_request() {
        assertNotNull(world.caughtException);
    }

    @Then("the error message should be {string}")
    public void error_message_should_be(String message) {
        assertNotNull(world.caughtException);
        assertEquals(message, world.caughtException.getMessage());
    }

    // Custom money parameter is used in these two steps.

    @Then("the discount amount should be {money}")
    public void discount_amount_should_be(BigDecimal amount) {
        assertEquals(
                0,
                world.cart.getDiscountAmount().compareTo(amount)
        );
    }

    @Then("the discounted subtotal should be {money}")
    public void discounted_subtotal_should_be(BigDecimal amount) {
        assertEquals(
                0,
                world.cart.getDiscountedSubtotal().compareTo(amount)
        );
    }

    @Then("the discount error should be {string}")
    public void discount_error_should_be(String message) {

        if ("NONE".equals(message)) {
            assertNull(world.caughtException);
        } else {
            assertNotNull(world.caughtException);
            assertEquals(message, world.caughtException.getMessage());
        }
    }
}