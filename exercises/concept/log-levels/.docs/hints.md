# Hints

## General

- Knowledge of regular expressions is not required or expected for this exercise.
- Groovy strings have all the methods of Java's [`String`][java-string] class, plus extra [methods added by Groovy][gdk-string].

## 1. Get message from a log line

- Think about how to split the log line into useful parts: the `split()` method returns an array of strings.
- Leading and trailing white space can be removed with `trim()`.

## 2. Get log level from a log line

- A string can be [indexed with a range][string-index], and negative indices count back from the end of the string.
- The `toLowerCase()` method is useful here.

## 3. Reformat a log line

- You already wrote methods to do much of the work, and using those will help you.
- [String interpolation][interpolation] in a double-quoted string is perhaps the simplest way to join the pieces back together.

[java-string]: https://docs.oracle.com/en/java/javase/25/docs/api/java.base/java/lang/String.html
[gdk-string]: https://docs.groovy-lang.org/latest/html/groovy-jdk/java/lang/String.html
[string-index]: https://groovy-lang.org/syntax.html#all-strings
[interpolation]: https://groovy-lang.org/syntax.html#_string_interpolation
