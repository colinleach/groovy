# Notes for writing the concept exercise introductions

These notes cover the four concept exercises in `exercises/concept/`.
Each `.docs/introduction.md` currently holds only its `# Introduction` heading.

For each exercise, the notes list:

- what a student must already know to pass the tests;
- what the hints and instructions promise the introduction will explain;
- Groovy-specific traps that the R and Julia introductions don't have to deal with.

## Across all exercises

- **How the tests call student code.**
  Every spec calls instance methods on a new object, e.g. `new Lasagna().expectedMinutesInOven()`.
  The introduction to `lasagna` should therefore explain that code lives in methods inside a `class`.
  It should also say that students don't need to understand objects yet: "put your methods inside the class you are given" is enough.
- **Stubs differ.**
  The `lasagna` stub contains only TODO comments, so students write the method definitions themselves.
  The other three stubs give the full signatures, with bodies that `throw new UnsupportedOperationException(...)`.
  Somewhere early, perhaps in `lasagna` or in a track-level doc, say that students should replace the `throw` line.
- **`def` and types.**
  All the reference solutions use `def` and untyped parameters, following your choice for `lasagna`.
  Each introduction could mention in one sentence that types are optional and can be added (`int`, `String`, `boolean`).
- **Prerequisite chain.**
  This is how I described it in each `design.md`; the `config.json` entries don't encode it yet, since no `concepts/` exist:

  | Exercise | Concept(s) taught | Prerequisites |
  |---|---|---|
  | `lasagna` | `basics` | none |
  | `annalyns-infiltration` | `booleans` | `basics` |
  | `cars-assemble` | `conditionals`, `numbers` | `booleans` |
  | `log-levels` | `strings` | `basics` |

  An exercise's `introduction.md` usually becomes (or is generated from) the matching `concepts/<slug>/introduction.md`.
  It may be worth writing the concept docs and the exercise introductions together.
- **Hint links are unverified.**
  groovy-lang.org timed out when I checked, so every groovy-lang.org anchor in the `hints.md` files needs a click-through.
  The anchors are `operators.html#_arithmetic_operators`, `#_logical_operators`, `#_operator_precedence` and `#_relational_operators`; `semantics.html#_conditional_structures`; `objectorientation.html#_methods`; and `syntax.html#integer_division`, `#all-strings` and `#_string_interpolation`.
  The introductions could link to the same pages.
- **Exercism note blocks** use `~~~~exercism/note` fences, as in `log-levels/.docs/instructions.md`.

## `lasagna` (basics)

Students must be able to:

- define a method inside a class, with zero, one and two parameters;
- return a value (the stub gives no example of a method at all);
- call one method from another in the same class (`remainingMinutesInOven` uses `expectedMinutesInOven`);
- use `+`, `-` and `*` on integers.

Suggested content:

- **Variables:** `def x = 42`.
  Semicolons are optional, and `//` and `/* */` start comments.
- **Methods:** `def name(a, b) { ... }`.
  The last expression evaluated is returned automatically, as in R and Julia; `return` is optional, but allowed anywhere.
  This is the main thing the hints rely on ("the body can simply be the value").
- **Calling methods:** `name(1, 2)`, including from another method of the same class.
  Groovy allows dropping parentheses in some calls (`println 'hi'`).
  You might mention that and then stay with parentheses throughout.
- **Arithmetic:** `+ - * / %` and `**`.
  The integer-division trap belongs here or in `cars-assemble`: `7 / 2` is `3.5` (a `BigDecimal`), not `3`.
  Use `7.intdiv(2)` to get `3`.
  Lasagna itself never divides, so it is safe to postpone.
- **Naming:** camelCase for methods and variables, PascalCase for classes.
  The instructions use names like `preparationTimeInMinutes`.

Possibly out of scope: `static`, properties/fields, closures, explicit types beyond a mention.

## `annalyns-infiltration` (booleans)

Students must be able to:

- use `true`/`false`, `!`, `&&` and `||`;
- combine operators in one expression (task 4 needs something like `(dog && !archer) || (prisoner && !knight && !archer)`).

The hints promise:

- three logical operators;
- the precedence order `!`, then `&&`, then `||`;
- the advice that parentheses make intent clearer.

Suggested content, mirroring the R/Julia introductions:

- **Values:** `true` and `false`, of type `boolean`/`Boolean`.
- **`&&`, `||` and `!`,** with short examples.
  Mention that `&&` and `||` short-circuit.
- **Parenthesised compound expressions.**

Groovy-specific points:

- **Groovy truth:** `!null`, `!0`, `!''` and `![]` are all `true`.
  The tests pass only real booleans, so this can be postponed (I listed it as out of scope in `design.md`).
  A one-line warning might still help students who experiment in `groovysh`.
- **`&` and `|`** also work on booleans, but they don't short-circuit.
  The R introduction mentioned its vector versions; for Groovy it is probably best left out.

## `cars-assemble` (conditionals and numbers)

This is the introduction with the most Groovy-specific content, because it is easy to fail the tests on number types.

Students must be able to:

- write `if` chains using `==` and `<=` (task 1);
- return decimal values such as `0.9` (task 1);
- multiply an integer by a decimal (task 2);
- turn a decimal into a whole number, dropping the fraction (task 3).
  The test checks `result instanceof Integer`, so `7.0`, a `long` or a `BigDecimal` fails.

The hints promise:

- `if` statements and relational operators;
- that an early `return` makes `else` unnecessary;
- that `/` never discards the fractional part;
- that `as int` converts to a whole number by dropping the fraction.

Suggested content:

- **Conditionals:**
  - `if (cond) { ... } else if (cond) { ... } else { ... }`.
    Parentheses around the condition are required, unlike in R and Julia.
  - The relational operators `== != < <= > >=`.
    In Groovy, `==` compares values (it calls `equals`/`compareTo`), so `1 == 1.0` is `true`.
    This is worth one sentence, because Java programmers expect it to compare references.
  - Early `return` as an alternative to `else`, as the reference solution does it.
- **Numbers:**
  - Integer literals are `int`/`Integer`.
    A literal too big for `int` becomes `long` or `BigInteger`, but arithmetic does not widen: `Integer.MAX_VALUE + 1` overflows.
  - Decimal literals such as `0.9` are **`BigDecimal`**, not `double`.
    A `d` suffix (`0.9d`) gives a `double`.
    This surprises everyone coming from other languages, and it is why `221 * 7 * 0.9` gives exactly `1392.3`.
  - `/` on two integers gives a `BigDecimal` (`7 / 2 == 3.5`).
    `intdiv()` does integer division, but only on integer types, so it doesn't help here.
  - Converting to an integer: `x as int` truncates, as do `(int) x` and `x.toInteger()`.
    `Math.floor()` returns a `double`, so it would still need converting.
    `Math.round()` returns a `long` and rounds rather than truncating, which gives wrong answers here (e.g. speed 1: 221 / 60 = 3.68).

Possibly out of scope (listed in `design.md`): `switch`, including Groovy's range cases such as `case 5..8`; the ternary and Elvis operators.
`switch` with ranges would make a lovely later exercise, since it fits task 1 perfectly.

## `log-levels` (strings)

Students must be able to:

- split a string on `': '`;
- pick out the parts of the result;
- trim whitespace, including `\t`, `\r` and `\n`;
- remove the square brackets from `[ERROR]`;
- lowercase a string;
- build a new string from parts.

The hints promise:

- that Groovy strings have all of Java's `String` methods, plus methods added by Groovy;
- `split()`, which returns an array;
- `trim()`;
- indexing with a range, where negative indices count from the end;
- `toLowerCase()`;
- interpolation in double-quoted strings.

Suggested content:

- **Single-quoted and double-quoted strings.**
  `'...'` is a plain `java.lang.String`.
  `"..."` is a GString when it contains `${...}` (or `$name`), and a plain `String` otherwise.
  Escapes such as `\t` and `\n` work in both.
- **Interpolation:** `"${message(line)} (${level})"`.
  A warning that `$` in double quotes is special is useful.
- **Concatenation with `+`,** as the alternative to interpolation (the Java reference uses it).
- **Indexing:** `s[0]`, `s[-1]`, and ranges such as `s[1..-2]`.
  The range form is the neat Groovy way to strip the brackets.
  Java's `substring()` also works.
- **Common methods:**
  - `split()`, `trim()`, `toLowerCase()`/`toUpperCase()`, `size()`/`length()`, `contains()`, `startsWith()`, `indexOf()`.
  - `split` takes a **regex**, so splitting on `.` or `|` needs escaping.
    That doesn't matter for `': '`, but it trips people up later.
  - `split(': ', 2)` limits the result to two parts, which protects against messages that themselves contain `': '`.
    The reference solution uses it, but the tests don't require it.
- **Strings are immutable:** each method returns a new string.

Groovy-specific traps:

- A GString is **not** a `String`.
  `==` between them works, as the `reformat` test relies on, but `"a${x}".equals('a1')` is `false`.
  GStrings also make bad map keys.
  This could be a one-line note, or left for a later strings concept.
- **ASCII only:** the instructions already carry the "ASCII only" note.
  Groovy strings are UTF-16 internally, so indexing can split characters outside the Basic Multilingual Plane, such as emoji.
  That belongs in a later concept.

Possibly out of scope (listed in `design.md`): regular expressions (`=~`, `==~`, slashy strings `/.../`), multi-line strings (`'''` / `"""`), Unicode.
