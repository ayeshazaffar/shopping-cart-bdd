Feature: Shopping Cart
  As a customer
  I want to add items and see my totals and shipping
  So that I know what I will pay at checkout

  Background:
    Given an empty cart

  @smoke @regression
  Scenario: Add one item to the cart
    When I add 1 "Notebook" to the cart
    Then the cart should contain 1 "Notebook"
    And the subtotal should be $5

  @regression
  Scenario: Adding the same item twice increases its quantity
    When I add 1 "Pen" to the cart
    And I add 1 "Pen" to the cart
    Then the cart should contain 2 "Pen"
    And the subtotal should be $4

  @regression
  Scenario: Remove an item from the cart
    Given I add 1 "Backpack" to the cart
    When I remove "Backpack" from the cart
    Then the cart should be empty
    But the subtotal should be $0

  @regression
  Scenario: An empty cart has a total of zero
    Then the subtotal should be $0

  @regression
  Scenario: Subtotal of mixed items
    When I add 2 "Pen" to the cart
    And I add 1 "Backpack" to the cart
    Then the subtotal should be $44

  @smoke @regression
  Scenario: A small order is charged shipping
    When I add 1 "Notebook" to the cart
    Then the subtotal should be $5
    And the shipping should be $5

  @negative
  Scenario: Adding a quantity of zero is rejected
    When I try to add 0 "Pen" to the cart
    Then I should see the error "Quantity must be at least 1"

  @negative
  Scenario: Adding an eleventh unit is rejected
    Given I add 10 "Pen" to the cart
    When I try to add 1 "Pen" to the cart
    Then I should see the error "Cannot have more than 10 of an item"

  @regression
  Scenario: A removed item no longer appears in the cart
    Given I add 1 "Backpack" to the cart
    When I remove "Backpack" from the cart
    Then the cart should not contain "Backpack"

  @smoke @regression
  Scenario Outline: Discount codes and shipping are applied correctly
    When I add <quantity> "<item>" to the cart
    And I apply the code "<code>"
    Then the total should be $<total>

    Examples:
      | item       | quantity | code   | total |
      | Notebook   | 2        | SAVE10 | 14    |
      | Headphones | 1        | SAVE10 | 54    |
      | Backpack   | 1        | SAVE10 | 41    |
      | Backpack   | 2        | SAVE20 | 80    |
      | Backpack   | 3        | SAVE20 | 96    |
      | Headphones | 1        | SAVE20 | 60    |

  @negative
  Scenario: An unknown discount code is rejected
    When I add 1 "Notebook" to the cart
    And I try to apply the code "SAVE99"
    Then I should see the error "Invalid code"

  @regression
  Scenario: Add several items using a data table
    When the customer adds these items
      | item     | quantity |
      | Pen      | 3        |
      | Notebook | 2        |
    Then the subtotal should be $16

  @regression
  Scenario: A discount can produce a total with cents
    When I add 1 "Pen" to the cart
    And I apply the code "SAVE10"
    Then the total should be $6.80
