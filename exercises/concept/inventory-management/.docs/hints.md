# Hints

## General

- Groovy maps have all the methods of Java's [`Map`][java-map] interface, plus extra [methods added by Groovy][gdk-map].

## 1. Create an inventory based on a list

- It may help to look at Task 2 before starting this.
- An empty map is written `[:]`.

## 2. Add items from a list to an existing map

- The simplest approach is to loop over the input list one item at a time.
- `map[key]` reads a value, and `map[key] = value` sets one.
- The `containsKey()` method checks whether a key is present.
  Alternatively, `getOrDefault()` returns a default value for a missing key.

## 3. Decrement items from the inventory

- The code is quite similar to Task 2, with a sign change.
- Remember not to let the item count fall below zero.
- `if`/`else` logic works, but `Math.max()` allows concise code.

## 4. Remove an entry entirely from the inventory

- Maps have a method to remove an entry by its key.

## 5. Return the entire content of the inventory

- Remember to leave out items with zero count.
- Looping over a map gives its entries, each with a `key` and a `value`.
- Groovy's `sort()` method sorts a map by its keys.
- Beginners may find it easiest to loop over the entries and add a two-element list to the result when the count is above zero.

[java-map]: https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/Map.html
[gdk-map]: https://docs.groovy-lang.org/latest/html/groovy-jdk/java/util/Map.html
