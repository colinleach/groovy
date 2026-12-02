# Hints

## General

- A [`java.util.Random`][random] object can generate random numbers of several types.
  Create one with `new Random()`, and reuse it rather than creating a new one for every number.

## 1. Generate a random planet

- A random index into a list of the planetary classes will give a random class.
- `nextInt(bound)` returns a random `int` from `0` (inclusive) up to `bound` (exclusive).

## 2. Generate a random starship registry number

- `nextInt(origin, bound)` returns a random `int` from `origin` (inclusive) up to `bound` (exclusive).
- Remember string interpolation.

## 3. Generate a random stardate

- `nextDouble()` returns a random number from `0.0` (inclusive) up to `1.0` (exclusive).
- Think about scaling and shifting the raw result, or look for a version of `nextDouble()` that takes limits.

## 4. Generate a rounded stardate

- Is there a random _integer_ which, divided by a suitable number, gives the result you need?
- Remember that, in Groovy, `/` does not discard the fractional part.

## 5. Pick some random starships from a list

- For randomness, the list needs to be shuffled.
- Groovy adds two methods to lists: `shuffle()` changes the list itself, while `shuffled()` returns a shuffled copy.
  Only one of these leaves the input unchanged.
- Groovy also adds a method to take the first few elements of a list.

[random]: https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Random.html
