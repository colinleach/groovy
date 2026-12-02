# Hints

## 1. Calculate the success rate

- You need to translate the speed into a success rate, using the rules given in the instructions.
- The returned value is not a whole number.
- An [`if` statement][if-else] can test the speed against each range, using [relational operators][relational] such as `==` and `<=`.
- Once a method has found its answer, `return` can end it early, so `else` is often unnecessary.

## 2. Calculate the production rate per hour

- The total theoretical production rate depends on the base production rate (a constant) and the speed.
- Return the actual production rate, which also depends on the success rate.

## 3. Calculate the number of working items produced per minute

- The hourly production rate was calculated in task 2.
- This task requires the rate per minute.
- Only complete, working cars are counted in this exercise, so you will need to remove part-complete cars from the count.
- In Groovy, the [division operator][division] `/` never discards the fractional part: `7 / 2` is `3.5`, not `3`.
- A value can be converted to a whole number with `as int`, which drops the fractional part.
- The return value must be an `int` (for example `7`, not `7.0`).

[if-else]: https://groovy-lang.org/semantics.html#_conditional_structures
[relational]: https://groovy-lang.org/operators.html#_relational_operators
[division]: https://groovy-lang.org/syntax.html#integer_division
