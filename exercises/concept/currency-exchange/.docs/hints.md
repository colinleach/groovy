# Hints

## 1. Estimate value after exchange

- You can use the [division operator][arithmetic] to get the value of exchanged currency.

## 2. Calculate currency left after an exchange

- You can use the [subtraction operator][arithmetic] to get the amount of change.

## 3. Calculate value of bills

- You can use the [multiplication operator][arithmetic] to get the value of bills.

## 4. Calculate number of bills

- You need to divide `amount` by `denomination`.
- In Groovy, `/` never discards the fractional part: `7 / 2` is `3.5`.
- `as int` or `as long` converts a number to a whole number by dropping the fractional part.
- An `int` can only hold values up to about 2 billion, and the tests in Task 6 need more than that.
- `intdiv()` does integer division, but only when both numbers are whole numbers.

## 5. Calculate leftover after exchanging into bills

- You need to find the remainder of `amount` that does not equal a whole `denomination`.
- The [remainder operator][arithmetic] `%` can help find the remainder.
  In Groovy, it also works with decimal numbers.

## 6. Calculate value after exchange

- You need to calculate `spread` percent of `exchangeRate` using multiplication and division, and add it to `exchangeRate` to get the total exchange rate (see the example in the instructions).
- Once you have the total exchange rate, you need to calculate the total value of an exchange.
- With the total exchange rate, the exchange can be done in three steps in the app:
  - You can calculate the exchangeable value from scratch, or...
  - You can use three of your methods from earlier tasks.
- Pay attention to the order of the method calls:
  - Start with a method that uses an exchange rate.
  - The output of a method should hint at which is needed next.

[arithmetic]: https://groovy-lang.org/operators.html#_arithmetic_operators
