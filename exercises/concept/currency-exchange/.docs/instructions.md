# Instructions

Your friend Chandler plans to visit exotic countries all around the world.
Sadly, Chandler's math skills aren't good.
He's pretty worried about being scammed by currency exchanges during his trip, and he wants you to make a currency calculator for him.
Here are his specifications for the app:

## 1. Estimate value after exchange

Create the `exchangeMoney()` method, taking 2 parameters:

1. `budget`: The amount of money you are planning to exchange.
2. `exchangeRate`: The amount of domestic currency equal to one unit of foreign currency.

This method should return the value of the exchanged currency.

**Note:** If your currency is USD and you want to exchange USD for EUR with an exchange rate of `1.20`, then `1.20 USD == 1 EUR`.

```groovy
new CurrencyExchange().exchangeMoney(127.5, 1.2)
// => 106.25
```

## 2. Calculate currency left after an exchange

Create the `getChange()` method, taking 2 parameters:

1. `budget`: Amount of money before exchange.
2. `exchangingValue`: Amount of money that is _taken_ from the budget to be exchanged.

This method should return the amount of money that _is left_ from the budget.

```groovy
new CurrencyExchange().getChange(127.5, 120)
// => 7.5
```

## 3. Calculate value of bills

Create the `getValueOfBills()` method, taking 2 parameters:

1. `denomination`: The value of a single bill.
2. `numberOfBills`: The total number of bills.

This exchanging booth only deals in cash of certain increments.
The total you receive must be divisible by the value of one "bill" or unit, which can leave behind a fraction or remainder.
Your method should return only the total value of the bills (_excluding fractional amounts_) the booth would give back.
Unfortunately, the booth gets to keep the remainder/change as an added bonus.

```groovy
new CurrencyExchange().getValueOfBills(5, 128)
// => 640
```

## 4. Calculate number of bills

Create the `getNumberOfBills()` method, taking `amount` and `denomination`.

This method should return the _number of currency bills_ that you can receive within the given _amount_.
In other words: how many _whole bills_ of currency fit into the starting amount?
Remember: you can only receive _whole bills_, not fractions of bills, so remember to divide accordingly.
Effectively, you are rounding _down_ to the nearest whole bill/denomination.

```groovy
new CurrencyExchange().getNumberOfBills(127.5, 5)
// => 25
```

**Note:** The returned value should be a whole number type, such as `int` or `long`.

## 5. Calculate leftover after exchanging into bills

Create the `getLeftoverOfBills()` method, taking `amount` and `denomination`.

This method should return the _leftover amount_ that cannot be returned from your starting _amount_ given the denomination of bills.
It is very important to know exactly how much the booth gets to keep.

```groovy
new CurrencyExchange().getLeftoverOfBills(127.5, 20)
// => 7.5
```

## 6. Calculate value after exchange

Create the `exchangeableValue()` method, taking `budget`, `exchangeRate`, `spread`, and `denomination`.

Parameter `spread` is the _percentage taken_ as an exchange fee, written as an integer.
It needs to be converted to decimal by dividing it by 100.
If `1.00 EUR == 1.20 USD` and the _spread_ is `10`, the total exchange rate will actually be: `1.00 EUR == 1.32 USD` because 10% of 1.20 is 0.12, and this additional fee is added to the exchange.

This method should return the maximum value of the new currency after calculating the _exchange rate_ plus the _spread_.
Remember that the currency _denomination_ is a whole number, and cannot be sub-divided.

```groovy
new CurrencyExchange().exchangeableValue(127.25, 1.20, 10, 20)
// => 80

new CurrencyExchange().exchangeableValue(127.25, 1.20, 10, 5)
// => 95
```

**Note:** The returned value should be a whole number type, such as `int` or `long`.
Some of the tests use very large numbers.
