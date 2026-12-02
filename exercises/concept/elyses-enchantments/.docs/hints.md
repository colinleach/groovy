# Hints

## General

- Groovy lists have all the methods of Java's [`List`][java-list] interface, plus extra [methods added by Groovy][gdk-list].

## 1. Retrieve a card from a stack

- List indices start at `0`.
- You can retrieve the value at index `n` in a list `list` with `list[n]`.

## 2. Exchange a card in the stack

- Lists are mutable: you can change their contents at any time by assigning a new value to an index.

## 3. Insert a card at the top of the stack

- The `<<` operator, or the `add()` method, appends a value to the end of a list.

## 4. Remove a card from the stack

- The `removeAt()` method removes the element at a given index.
- On a list of numbers, `remove()` can be ambiguous: does `remove(2)` mean the index `2` or the value `2`?
  `removeAt()` avoids the question.

## 5. Remove the top card from the stack

- There is a method to remove the last element of a list.
- Negative indices count back from the end of a list, so `list[-1]` is the last element.

## 6. Insert a card at the bottom of the stack

- The `add()` method can take an index as well as a value.

## 7. Remove a card from the bottom of the stack

- There is a method to remove the first element of a list.

## 8. Check the size of the stack

- The `size()` method returns the number of elements in a list.

[java-list]: https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/util/List.html
[gdk-list]: https://docs.groovy-lang.org/latest/html/groovy-jdk/java/util/List.html
