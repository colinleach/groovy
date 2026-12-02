# Hints

## 1. Calculate the day rate given an hourly rate

- Use the [arithmetic operators][arithmetic].

## 2. Calculate the number of workdays given a budget

- First determine the day rate, then calculate the number of days, and finally round that number down.
- `Math.floor()` rounds down, and `as int` drops the fractional part.

## 3. Calculate the discounted rate for large projects

- Round down the result from division to get the number of full months, or use `intdiv()` on the whole number of days.
- `100% - discount` equals the percentage charged after the discount is applied.
- Use `%`, the remainder operator, to calculate the number of days exceeding full months.
- Add the discounted month rates and full day rates and round it up with `Math.ceil()`.

[arithmetic]: https://groovy-lang.org/operators.html#_arithmetic_operators
