# Design

## Goal

The goal of this exercise is to teach the student how to use arithmetic operators, and how to convert between decimal and whole numbers, in Groovy.

## Learning objectives

- Use `+`, `-`, `*` and `/` on integer and decimal numbers.
- Know that `/` returns a decimal (`BigDecimal`) result even for two integers.
- Use `%` to calculate remainders, including with decimal numbers.
- Use `as int` and `as long` to drop the fractional part of a number, and know that an `int` has a limited range.
- Know that `intdiv()` does integer division on whole numbers.

## Out of scope

- Details of the numeric types, such as `float`, `short` and `byte`.
- `MathContext`, scale and rounding modes for `BigDecimal`.

## Concepts

The Concepts this exercise unlocks are:

- `arithmetic`: know the arithmetic operators and how they behave with integer and decimal numbers; know how to convert a decimal to a whole number.

## Prerequisites

- `basics`

There is some overlap with `cars-assemble` (`numbers`) and `freelancer-rates`, so the concepts taught by these three exercises need deciding.

## Representer

This exercise does not require any specific representation logic to be added to the representer.

## Analyzer

This exercise does not require any specific logic to be added to the analyzer.
