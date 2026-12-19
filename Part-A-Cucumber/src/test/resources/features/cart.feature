Feature: Shopping Cart

  As a customer
  I want to manage items in my shopping cart
  So that I can purchase the items I need

  Background:
    Given the customer has an empty cart

  # Task - 1B: 6 Scenarios.
  @smoke @regression
  Scenario: Add one item to the cart
    When the customer adds 1 "Pen" to the cart
    Then the cart should contain 1 "Pen"
    And the cart subtotal should be $2

  @smoke @regression
  Scenario: Add the same item twice
    When the customer adds 1 "Pen" to the cart
    And the customer adds 1 "Pen" to the cart
    Then the cart should contain 2 "Pen"
    And the cart subtotal should be $4

  @regression
  Scenario: Remove an item from the cart
    Given the customer adds 2 "Pen" to the cart
    When the customer removes 1 "Pen" from the cart
    Then the cart should contain 1 "Pen"
    And the cart subtotal should be $2

  @smoke @regression
  Scenario: Empty cart has zero total
    When the customer checks the cart subtotal
    Then the cart should be empty
    And the cart subtotal should be $0

  @regression
  Scenario: Calculate subtotal for mixed items
    Given the customer adds these items
      | item     | quantity |
      | Pen      | 1        |
      | Notebook | 3        |
      | Backpack | 1        |
    When the customer checks the cart subtotal
    Then the cart should contain 1 "Pen", 3 "Notebook" and 1 "Backpack"
    And the cart subtotal should be $57

  @regression
  Scenario: Charge shipping for a subtotal below $50
    Given the customer adds 1 "Pen" to the cart
    And the customer adds 3 "Notebook" to the cart
    When the customer checks the cart total
    Then the cart subtotal should be $17
    And the shipping cost should be $5
    And the cart final total should be $22

  @regression
  Scenario: Provide free shipping for a subtotal of $50 or more
    Given the customer adds 4 "Notebook" to the cart
    And the customer adds 1 "Backpack" to the cart
    When the customer checks the cart total
    Then the cart subtotal should be $60
    And the shipping cost should be $0
    And the cart final total should be $60

  # NEGATIVE SCENARIOS

  @negative
  Scenario: Reject adding an item with zero quantity
    When the customer adds 0 "Pen" to the cart
    Then the cart should reject the request
    And the error message should be "Quantity must be at least 1"

  @negative
  Scenario: Reject adding more than 10 units of an item
    Given the customer adds 10 "Pen" to the cart
    When the customer adds 1 "Pen" to the cart
    Then the cart should reject the request
    And the error message should be "Maximum quantity is 10"

  @negative
  Scenario: Reject an invalid discount code
    Given the customer adds 1 "Backpack" to the cart
    And the customer adds 1 "Headphones" to the cart
    When the customer applies discount code "BADCODE"
    Then the cart should reject the request
    And the error message should be "Invalid code"

  @negative @regression
  Scenario: Removed item should not appear in the cart
    Given the customer adds 1 "Pen" to the cart
    When the customer removes 1 "Pen" from the cart
    Then the cart should not contain "Pen"

  # DISCOUNT SCENARIOS

  @regression
  Scenario Outline: Apply discount code to the cart
    Given the cart contains <pens> Pens, <notebooks> Notebooks, <backpacks> Backpacks and <headphones> Headphones
    When the customer applies discount code "<code>"
    Then the cart subtotal should be $<subtotal>
    And the discount amount should be <discount>
    And the discounted subtotal should be <discountedSubtotal>
    And the shipping cost should be $<shipping>
    And the discount error should be "<error>"

    Examples:
      | pens | notebooks | backpacks | headphones | code    | subtotal | discount | discountedSubtotal | shipping | error        |
      | 0    | 2         | 1         | 0          | SAVE10  | 50       | $5.00    | $45.00             | 5        | NONE         |
      | 0    | 0         | 1         | 1          | SAVE10  | 100      | $10.00   | $90.00             | 0        | NONE         |
      | 7    | 9         | 1         | 0          | SAVE20  | 99       | $0.00    | $99.00             | 0        | NONE         |
      | 0    | 0         | 1         | 1          | SAVE20  | 100      | $20.00   | $80.00             | 0        | NONE         |
      | 0    | 0         | 1         | 1          | BADCODE | 100      | $0.00    | $100.00            | 0        | Invalid code |
      | 0    | 2         | 1         | 0          | NONE    | 50       | $0.00    | $50.00             | 0        | NONE         |