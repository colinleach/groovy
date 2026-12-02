# Instructions

Mary is a big fan of the TV series _Star Trek: The Next Generation_.
She often plays pen-and-paper role playing games, where she and her friends pretend to be the crew of the _Starship Enterprise_.
Mary's character is Captain Picard, which means she has to keep the captain's log.
She loves the creative part of the game, but doesn't like to generate random data on the spot.

Help Mary by creating random generators for data commonly appearing in the captain's log.

## 1. Generate a random planet

The _Starship Enterprise_ encounters many planets in its travels.
Planets in the Star Trek universe are split into categories based on their properties.
For example, Earth is a class M planet.
All possible planetary classes are: D, H, J, K, L, M, N, R, T, and Y.

Implement the `randomPlanet()` method.
It should return one of the planetary classes at random, as a one-letter string.

```groovy
new CaptainsLog().randomPlanet()
// => 'K'
```

## 2. Generate a random starship registry number

Enterprise (registry number NCC-1701) is not the only starship flying around!
When it rendezvous with another starship, Mary needs to log the registry number of that starship.

Registry numbers start with the prefix "NCC-" and then use a number from 1000 to 9999 (inclusive).

Implement the `randomShipRegistryNumber()` method that returns a random starship registry number.

```groovy
new CaptainsLog().randomShipRegistryNumber()
// => 'NCC-1947'
```

## 3. Generate a random stardate

What's the use of a log if it doesn't include dates?

A stardate is a floating point number.
The adventures of the _Starship Enterprise_ from the first season of _The Next Generation_ take place between the stardates 41000.0 and 42000.0.
The "4" stands for the 24th century, the "1" for the first season.

Implement the `randomStardate()` method that returns a floating point number between 41000.0 (inclusive) and 42000.0.

```groovy
new CaptainsLog().randomStardate()
// => 41458.15721310934
```

## 4. Generate a rounded stardate

There have been complaints about having too many decimal places in stardates, so Mary decides to round logs to one decimal place.

Though this could be done by rounding values from `randomStardate()`, you realize that there is a much simpler approach.

Implement the `randomStardateV2()` method that returns a number between 41000.0 and 42000.0 (inclusive), with a single decimal place.

```groovy
new CaptainsLog().randomStardateV2()
// => 41732.6
```

## 5. Pick some random starships from a list

One version of the game involves interacting with other starships, and Mary needs a selection.

There is a full list of possible starships, but only a few of these are needed in each game, and they should be chosen at random.

Implement the `pickStarships(starships, numberNeeded)` method, which takes a list of unique starship registry numbers, and returns a list of length `numberNeeded`.
Result values should be taken from `starships`, with no duplicates.
The `starships` list must not be changed.

```groovy
new CaptainsLog().pickStarships(['NCC-5011', 'NCC-1228', 'NCC-7039', 'NCC-3978', 'NCC-1476'], 2)
// => ['NCC-1228', 'NCC-5011']
```
