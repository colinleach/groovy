# Design

## Goal

The goal of this exercise is to introduce the student to maps in Groovy.

## Learning objectives

- Know how to create a map with a map literal, including the empty map `[:]`.
- Know that unquoted keys in a map literal are strings, so `[wood: 1]` has the key `'wood'`.
- Know how to read, add and update entries with `map[key]`.
- Know how to check for a key, and how to remove an entry.
- Know how to loop over a map's entries, and how to sort a map by its keys.

## Out of scope

- Methods taking closures (`each`, `collect`, `findAll`, `collectEntries`), which are covered in a later Concept.
- The Elvis operator `?:`, and `withDefault()`.
- Non-string keys, and the difference between `map.key` and `map[key]`.

## Concepts

The Concepts this exercise unlocks are:

- `maps`: know how to create a map; know how to read, add, update and remove entries; know how to loop over a map's entries.

## Prerequisites

- `lists`
- `loops` (not yet in the track)

## Representer

This exercise does not require any specific representation logic to be added to the representer.

## Analyzer

This exercise does not require any specific logic to be added to the analyzer.
