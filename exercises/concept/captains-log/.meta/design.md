# Design

## Goal

The goal of this exercise is to introduce the student to random numbers in Groovy.

## Learning objectives

- Know how to create and reuse a `java.util.Random` object.
- Know how to get random integers, including within limits, with `nextInt()`.
- Know how to get random floating-point numbers with `nextDouble()`.
- Know how to shuffle a list, and the difference between `shuffle()` (in place) and `shuffled()` (a copy).

## Out of scope

- Seeding, reproducibility, and testing code that uses random numbers.
- Secure random numbers (`SecureRandom`) and other random generators.
- Statistical distributions other than uniform.

## Concepts

The Concepts this exercise unlocks are:

- `randomness`: know how to generate random integers and floating-point numbers; know how to shuffle a list.

## Prerequisites

- `lists`
- `strings`

## Test considerations

Most tests check properties of many results, rather than exact values.
With 10 000 samples, the chance of a correct solution failing should be extremely small.

## Representer

This exercise does not require any specific representation logic to be added to the representer.

## Analyzer

This exercise does not require any specific logic to be added to the analyzer.
