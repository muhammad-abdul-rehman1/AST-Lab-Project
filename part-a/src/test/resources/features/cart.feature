Feature: Shopping cart
Customers can manage items and see the correct charges.
Background:
Given an empty cart
@smoke
Scenario: Add an item
When the customer adds 1 "Pen"
Then the cart contains 1 "Pen"

@regression
Scenario: Add the same item twice
When the customer adds 1 "Notebook"
And the customer adds 1 "Notebook"
Then the cart contains 2 "Notebook"
@regression
Scenario: Remove an item
Given the customer has added 1 "Pen"
And the customer has added 1 "Notebook"
When the customer removes "Pen"
Then the cart contains 1 "Notebook"
But the cart does not contain "Pen"

@smoke
Scenario: An empty cart has no total
Then the total is $0.00
@regression
Scenario: Calculate a mixed subtotal
When the customer adds these items
| item | quantity |
| Pen | 2 |
| Notebook | 3 |
Then the subtotal is $19.00

@regression
Scenario: Shipping is charged below the threshold
When the customer adds 1 "Backpack"
Then shipping is $5.00
@smoke
Scenario: Shipping is free at the threshold
When the customer adds 1 "Backpack"
And the customer adds 2 "Notebook"
Then shipping is $0.00
@negative
Scenario: Reject zero quantity
When the customer tries to add 0 "Pen"
Then the error is "Quantity must be at least 1"
@negative
Scenario: Reject an eleventh unit
Given the customer has added 10 "Pen"
When the customer tries to add 1 "Pen"
Then the error is "Maximum quantity is 10"
@negative
Scenario: Reject an invalid discount code
When the customer tries to apply code "NOPE"
Then the error is "Invalid code"
@regression
Scenario Outline: Discounts and shipping
When the customer adds <quantity> "<item>"
And the customer applies code "<code>"
Then the discounted subtotal is $<discounted>
And shipping is $<shipping>
And the total is $<total>
Examples:
| quantity | item | code | discounted | shipping | total |
| 1 | Headphones | SAVE10 | 54.00 | 0.00 | 54.00 |
| 2 | Headphones | SAVE20 | 96.00 | 0.00 | 96.00 |
| 1 | Headphones | SAVE20 | 60.00 | 0.00 | 60.00 |
| 1 | Backpack | SAVE10 | 36.00 | 5.00 | 41.00 |

@regression
Scenario: SAVE20 at the threshold
When the customer adds 1 "Backpack"
And the customer adds 1 "Headphones"
And the customer applies code "SAVE20"
Then the discounted subtotal is $80.00
And the total is $80.00

@regression
Scenario Outline: Discount and shipping boundaries
When the cart has these quantities
| item | quantity |
| Pen | <pens> |
| Notebook | <notebooks> |
| Backpack | <backpacks> |
| Headphones | <headphones> |
And the customer attempts code "<code>"
Then the code status is "<status>"
And the subtotal is $<subtotal>
And the discounted subtotal is $<discounted>
And shipping is $<shipping>
And the total is $<total>
Examples:
| pens | notebooks | backpacks | headphones | code | status | subtotal | discounted | shipping | total |
| 0 | 0 | 0 | 1 | SAVE10 | valid | 60.00 | 54.00 | 0.00 | 54.00 |
| 2 | 3 | 2 | 0 | SAVE20 | valid | 99.00 | 99.00 | 0.00 | 99.00 |
| 0 | 0 | 1 | 1 | SAVE20 | valid | 100.00 | 80.00 | 0.00 | 80.00 |
| 0 | 0 | 1 | 0 | BADCODE | invalid | 40.00 | 40.00 | 5.00 | 45.00 |
| 2 | 1 | 1 | 0 | SAVE20 | valid | 49.00 | 49.00 | 5.00 | 54.00 |
| 0 | 2 | 1 | 0 | SAVE20 | valid | 50.00 | 50.00 | 0.00 | 50.00 |
| 0 | 2 | 1 | 0 | SAVE10 | valid | 50.00 | 45.00 | 5.00 | 50.00 |
