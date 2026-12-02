# Design

## Goal

The goal of this exercise is to teach the student about decimal numbers and rounding in Groovy.

## Learning objectives

- Know how to write decimal literals, and that they are `BigDecimal` by default.
- Know that `BigDecimal` arithmetic is exact, so `0.1 + 0.2 == 0.3` is `true` in Groovy, unlike `double` arithmetic.
- Know how to round a number down or up with `Math.floor()` and `Math.ceil()`, and that these return a `double`.
- Know how to use the arithmetic operators `+`, `-`, `*`, `/`, `%` and `**`, and `intdiv()`.
- Know about the compound assignment operators (`+=`, etc.).

## Out of scope

- Parsing numbers from strings.
- Converting numbers to strings, and formatting.
- `MathContext`, scale and rounding modes for `BigDecimal`.

## Concepts

The Concepts this exercise unlocks are:

- `numbers`: know about integer, `BigDecimal` and `double` values; know how to round numbers.

## Prerequisites

- `basics`

There is some overlap with `cars-assemble` and `currency-exchange`, so the concepts taught by these three exercises need deciding.

## Representer

This exercise does not require any specific representation logic to be added to the representer.

## Analyzer

This exercise does not require any specific logic to be added to the analyzer.
