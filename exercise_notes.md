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

## The online test runner and `@Stepwise`

Concept exercise specs no longer have `@Ignore` lines, so every test runs.
The online test runner ([`exercism/groovy-test-runner`][runner], checked out at `../groovy-test-runner/`) still treats every exercise as a practice exercise.

In `bin/run.sh`, before running the tests, it makes two `sed` edits to the spec:

- It removes `@Ignore`.
  This is harmless for concept exercises, which have none.
- It inserts `@Stepwise` before the line starting with `class`.
  With `@Stepwise`, Spock runs the test methods in order and **skips every one after the first failure**.

Effects on concept exercises:

- **Online, students see only their first failing task.**
  All the rows of that task's `where:` table run, but later tasks are skipped.
  A student who has solved tasks 1, 3 and 4 but not 2 sees nothing about tasks 3 and 4.
  This rather undoes the point of removing `@Ignore`.
- **Local and online runs differ.**
  `./gradlew test` in a downloaded exercise has no `@Stepwise`, so all tests run and report.
- **Results are not per task.**
  The runner writes a version 1 `results.json`: just `pass`/`fail` plus the sanitized Maven output.
  Exercism shows concept exercises task by task, which needs per-test results (version 2) with a `task_id` for each test (version 3).
  At present the website can only show students one block of Maven output.

Possible changes in the runner, for discussion with the maintainers:

1. **Skip the `@Stepwise` insertion for concept exercises.**
   The runner already reads `.meta/config.json` to find the test file.
   A concept exercise lists `exemplar` under `files`, where a practice exercise lists `example`, so the runner could tell them apart without another config field.
   This is the smallest change.
2. **Write version 2 or 3 results.**
   This means parsing Surefire's XML reports (`target/surefire-reports/*.xml`) into one entry per test.
   For version 3, the task number could come from the leading `N.` in each test name, which all the concept specs already use (`"1. Retrieve a card from a stack"`).
   Data-driven tests report one entry per `where:` row.
3. **Drop `@Stepwise` for all exercises.**
   This would change behavior for practice exercises too, so it needs agreement.
   The comment `TODO: figure out a nicer way to order the tests` suggests `@Stepwise` was only ever a way to keep test order.

Until the runner changes, the introductions and instructions shouldn't promise students that they will see results for every task online.

[runner]: https://github.com/exercism/groovy-test-runner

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

## Exercises added in the second batch

Five more exercises were added after the notes above were written:

- `elyses-enchantments`
- `captains-log`
- `inventory-management`
- `currency-exchange`
- `freelancer-rates`

Updated prerequisite table, as described in each `design.md`:

| Exercise | Concept(s) taught | Prerequisites |
|---|---|---|
| `elyses-enchantments` | `lists` | `conditionals` |
| `captains-log` | `randomness` | `lists`, `strings` |
| `inventory-management` | `maps` | `lists`, `loops` (no exercise yet) |
| `currency-exchange` | `arithmetic` | `basics` |
| `freelancer-rates` | `numbers` | `basics` |

**Decisions needed:**

- **Numbers.**
  `cars-assemble`, `currency-exchange` and `freelancer-rates` all teach number handling (BigDecimal literals, `/`, conversion to whole numbers, rounding).
  One option is:
  - `cars-assemble` teaches only `conditionals`;
  - `freelancer-rates` teaches `numbers` (number types, BigDecimal, rounding);
  - `currency-exchange` teaches `arithmetic` (`%`, `intdiv()`, `int` versus `long`) and needs `numbers` first.
  The introductions will repeat each other unless this is settled.
- **Loops.**
  `inventory-management` needs `for (item in items)` and looping over map entries, but no exercise teaches loops yet.
  Either its introduction covers loops, or a loops exercise comes first.
- **Closures.**
  None of the exemplars use closures (`each`, `collect`, `findAll`), but `captains-log`'s spec does: students reading the tests will see them.
  A closures concept seems a natural next exercise.

## `elyses-enchantments` (lists)

Students must be able to:

- read and assign by index;
- append to a list (`<<` or `add()`);
- insert at index 0 (`add(0, x)`);
- remove by index (`removeAt()`) and at either end (`removeLast()`, `removeFirst()`);
- get the size (`size()`).

Every method except `getItem` and `checkSizeOfStack` must return the changed list.

- **Positions start at 0.**
  The Julia and R versions use 1-based positions, so every position in the tests was shifted down by one.
  The instructions say lists start at 0, and that the bottom of the stack is the start of the list.
- **`remove(int)` on a list of integers** removes by _index_ (Java's overload), which is a classic trap.
  The hints point to `removeAt()`; the introduction should explain it.
- **`pop()` and `push()` work on the front of the list, not the end.**
  This changed in Groovy 2.5, and a lot of online material predates it.
  Either explain this or steer students to `removeLast()`/`removeFirst()`, which the exemplar uses.
  (`removeFirst`/`removeLast` are also Java 21 `SequencedCollection` methods.)
- **Negative indices:** `list[-1]` is the last element.
- **Returning the list after `removeAt()`.**
  `removeAt()` returns the removed _element_, not the list, so the method has to return `stack` on a separate line.
  `<<` returns the list, so `insertItemAtTop` can be a single expression.
- **Mutability.**
  Lists are mutable and passed by reference.
  Whether to say more is your choice: the tests don't check for mutation.

## `captains-log` (randomness)

Students must be able to:

- create a `java.util.Random` and use `nextInt(bound)`, `nextInt(origin, bound)` and `nextDouble()`;
- shuffle a list without changing it (`shuffled()`);
- take the first n elements (`take(n)`).

- **Exclusive upper bounds.**
  `nextInt(origin, bound)` excludes `bound`, so registry numbers need `nextInt(1000, 10000)`.
- **Java 17+ methods.**
  `nextInt(origin, bound)` and `nextDouble(origin, bound)` come from Java 17's `RandomGenerator`, which older tutorials don't mention.
- **Task 4.**
  The exemplar uses `random.nextInt(410000, 420001) / 10`, which gives an exact one-decimal `BigDecimal` thanks to Groovy's `/`.
  Your Julia version used a floating-point range; this is the Groovy equivalent.
  The introduction could set this up by reminding students that `/` gives a `BigDecimal`, without giving the trick away.
- **`shuffle()` versus `shuffled()`.**
  `shuffle()` mutates the list, `shuffled()` returns a copy.
  Task 5 tests that the input list is unchanged, so this distinction matters.
- **No equivalent of Julia's `rand(collection)`.**
  Groovy has no built-in method to pick a random element, so students index with `nextInt(size())`.
- **Planets as strings.**
  `randomPlanet()` should return a one-letter `String`.
  The tests call `toString()`, so a `char` also passes.
- **Julia's optional task 5a was dropped,** because it was about Julia's iterable types.
- **Tests.**
  They check properties over 10 000 samples, like the Julia tests.
  Five reruns of the full suite showed no false failures.

## `inventory-management` (maps)

Students must be able to:

- create a map (`[:]`);
- read and update with `map[key]`;
- check for keys (`containsKey()`) or use `getOrDefault()`;
- remove entries (`remove()`);
- loop over a map's entries (`entry.key`, `entry.value`);
- sort a map by key (`sort()`).

- **Map literal keys are strings.**
  In `[wood: 1]`, the key is the string `'wood'`.
  The tests use this form throughout, so the introduction must explain it.
  `[(variable): 1]` uses a variable's value as the key; that is worth a mention, though the exercise doesn't need it.
- **Missing keys give `null`.**
  `map['gold']` is `null` when the key is missing, and `null + 1` throws a `NullPointerException`.
  This is why `containsKey()`/`getOrDefault()` are needed.
  The Elvis operator (`map[k] ?: 0`) is a neat alternative but is listed as out of scope.
- **Task 5's return value.**
  It returns a list of two-element lists (`[['coal', 15], ...]`), standing in for Julia's pairs.
  Maps and lists compare by content with `==`, so the tests don't depend on map order.
- **`map.key` versus `map[key]`.**
  `map.class` doesn't return the map's class, because it looks up the key `'class'`.
  This is a known trap, best kept for a later concept.
- **`removeItem` and mutation.**
  The exemplar copies the map, so the input isn't mutated (Julia used `copy()`), but the tests don't check this.
  The Julia note about mutation was dropped, because it relied on Julia's `!` naming convention.

## `currency-exchange` (arithmetic)

Students must be able to:

- use `/`, `-` and `*`;
- convert a decimal to a whole number (`as long`);
- use `%` with decimals.

- **Tasks 4 and 6 must return a whole-number type** (`Integer`, `Long` or `BigInteger`).
  The tests check the type, as the Julia note asks.
- **`int` overflow.**
  One task 6 case expects `4017094016600`, which is too big for an `int`.
  `as int` silently gives a wrong number rather than an error, so the introduction should mention the `int` and `long` ranges.
  The exemplar uses `as long`.
- **`%` works on `BigDecimal` in Groovy** (`10.1 % 10 == 0.1`, exactly).
  This differs from Java, where `%` doesn't work on `BigDecimal` at all.
- **`intdiv()` doesn't help on decimals.**
  It works only on integer types, so it can't be used directly on `127.5`.
- **The tests mix number types.**
  Their data includes integers, `BigDecimal` literals and a `Long` (`10000000000`), and the exemplar works with all of them.

## `freelancer-rates` (numbers)

Students must be able to:

- multiply;
- round down (`Math.floor()` or `as int`);
- round up (`Math.ceil()`);
- use `intdiv()` and `%` on whole numbers.

- **`Math.floor()` and `Math.ceil()` return a `double`**, even when given a `BigDecimal`.
  The tests compare with `==`, and in Groovy `28.0d == 28` is `true`, so this is fine.
- **BigDecimal makes this exercise exact.**
  The JavaScript design's learning objective about `0.1 + 0.2` doesn't carry over: in Groovy, `0.1 + 0.2 == 0.3` is `true` (BigDecimal).
  Writing `0.1d + 0.2d` shows the floating-point version.
  This is a good point for the introduction, and it is in `design.md`.
- **Test values.**
  I added the instructions' examples (`20000, 89` and `89, 230, 0.42`) to the JavaScript tests.
