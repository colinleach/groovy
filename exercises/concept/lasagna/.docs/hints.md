# Hints

## General

- You will need to define [methods][methods] inside the `Lasagna` class and use [arithmetic operators][arithmetic].

## 1. Define the expected oven time in minutes

- Define the zero-parameter method `expectedMinutesInOven()`.
- Groovy returns the value of the last expression in a method, so the body can simply be the value.

## 2. Calculate the remaining oven time in minutes

- Define the single-parameter method `remainingMinutesInOven()`.
- You can call `expectedMinutesInOven()` from inside this method.
- Use the [`minus` arithmetic operator][arithmetic] to subtract the parameter from the expected oven time.

## 3. Calculate the preparation time in minutes

- Define the single-parameter method `preparationTimeInMinutes()`.
- Use the [`times` arithmetic operator][arithmetic] to multiply the parameter by `2`.

## 4. Calculate the total working time in minutes

- Define the two-parameter method `totalTimeInMinutes()`.
- You can reuse the `preparationTimeInMinutes()` method defined in the previous task.
- Use the [`plus` arithmetic operator][arithmetic] to add the return value of `preparationTimeInMinutes()` to the second parameter.

[methods]: https://groovy-lang.org/objectorientation.html#_methods
[arithmetic]: https://groovy-lang.org/operators.html#_arithmetic_operators
