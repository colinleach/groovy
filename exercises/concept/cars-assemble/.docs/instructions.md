# Instructions

In this exercise you'll be writing code to analyze the production of an assembly line in a car factory.
The assembly line's speed can range from `0` (off) to `10` (maximum).

At its lowest speed (`1`), `221` cars are produced each hour.
The production increases linearly with the speed.
So with the speed set to `4`, it should produce `4 * 221 = 884` cars per hour.
However, higher speeds increase the likelihood that faulty cars are produced, which then have to be discarded.

You have three tasks.
Each of the required methods takes a single integer parameter, the speed of the assembly line.

## 1. Calculate the success rate

Implement the `successRate()` method to calculate the probability of an item being created without error for a given speed.
The following table shows how speed influences the success rate:

- `0`: 0% success rate.
- `1` to `4`: 100% success rate.
- `5` to `8`: 90% success rate.
- `9`: 80% success rate.
- `10`: 77% success rate.

```groovy
new CarsAssemble().successRate(10)
// => 0.77
```

## 2. Calculate the production rate per hour

Implement the `productionRatePerHour()` method to calculate the assembly line's production rate per hour, taking into account its success rate:

```groovy
new CarsAssemble().productionRatePerHour(6)
// => 1193.4
```

Note that the value returned is not a whole number.

## 3. Calculate the number of working items produced per minute

Implement the `workingItemsPerMinute()` method to calculate how many working cars are produced per minute:

```groovy
new CarsAssemble().workingItemsPerMinute(6)
// => 19
```

Note that the value returned is an `int`: incomplete items are not included.
