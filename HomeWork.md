# ShoppingCart

## Problem Statement

Design a `ShoppingCart` class that manages items, a single promotional
discount, and checkout.

The cart begins open for changes. Once checkout succeeds, it becomes a
record of the order and must reject any further attempt to add items or
apply a discount.

## Implement the `ShoppingCart` Class

-   `ShoppingCart()` creates an empty cart that has not been checked
    out.

-   `boolean addItem(String name, double price)` adds an item and
    returns `true`. If the cart has already been checked out, it leaves
    the cart unchanged and returns `false`.

-   `boolean applyDiscount(String code)` applies a 10% discount and
    returns `true`, but only when:

    -   The code is `"SAVE10"`.
    -   No discount has been applied before.
    -   The cart is still open.

    If any condition fails, the method returns `false` without changing
    the cart. The discount may be applied even when the cart is empty.

-   `double getTotal()` returns the sum of all item prices, multiplied
    by `0.9` when the discount is active.

    Store the original item prices and apply the discount while
    calculating the total. This ensures that items added after the code
    was accepted receive the discount too.

-   `boolean checkout()` checks out a non-empty, open cart and returns
    `true`. If the cart is empty or has already been checked out, it
    returns `false` without changing anything.

-   `boolean isCheckedOut()` returns whether checkout has succeeded.

## Encapsulation Requirements

Keep the item collection, discount state, and checkout state
encapsulated. Callers must not be able to modify any of them directly or
bypass the rules above.

## Example

``` text
operations = [
  "ShoppingCart",
  "addItem",
  "addItem",
  "getTotal",
  "applyDiscount",
  "getTotal"
]

args = [
  [],
  ["Laptop", 1000],
  ["Mouse", 30],
  [],
  ["SAVE10"],
  []
]

output = [null, true, true, 1030.0, true, 927.0]
```

### Explanation

1.  Create an empty cart.
2.  Add a Laptop priced at `1000`. The operation returns `true`.
3.  Add a Mouse priced at `30`. The operation returns `true`.
4.  The total before discount is `1000 + 30 = 1030.0`.
5.  Apply the valid code `"SAVE10"`. The operation returns `true`.
6.  The discounted total is `1030 × 0.9 = 927.0`.

> Note: The BankAccount explanation included with the original prompt
> does not match this ShoppingCart problem, so it has been replaced with
> the relevant explanation above.
