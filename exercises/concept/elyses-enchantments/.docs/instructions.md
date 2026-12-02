# Instructions

As a magician-to-be, Elyse needs to practice some basics.
She has a stack of cards that she wants to manipulate.

To make things a bit easier she only uses the cards 1 to 10 so her stack of cards can be represented by a list of numbers.
The position of a certain card corresponds to the index in the list.
Like most programming languages, Groovy counts list positions from `0`.

The bottom of the stack is the start of the list, and the top of the stack is the end of the list.

## 1. Retrieve a card from a stack

To pick a card, return the card at index `position` from the given stack.

```groovy
def stack = [1, 2, 4, 1]
def position = 2
new ElysesEnchantments().getItem(stack, position)
// => 4
```

## 2. Exchange a card in the stack

Perform some sleight of hand and exchange the card at index `position` with the replacement card provided.
Return the adjusted stack.

```groovy
def stack = [1, 2, 4, 1]
def position = 2
def replacementCard = 6
new ElysesEnchantments().setItem(stack, position, replacementCard)
// => [1, 2, 6, 1]
```

## 3. Insert a card at the top of the stack

Make a card appear by inserting a new card at the top of the stack.
Return the adjusted stack.

```groovy
def stack = [5, 9, 7, 1]
def newCard = 8
new ElysesEnchantments().insertItemAtTop(stack, newCard)
// => [5, 9, 7, 1, 8]
```

## 4. Remove a card from the stack

Make a card disappear by removing the card at the given `position` from the stack.
Return the adjusted stack.

```groovy
def stack = [3, 2, 6, 4, 8]
def position = 2
new ElysesEnchantments().removeItem(stack, position)
// => [3, 2, 4, 8]
```

## 5. Remove the top card from the stack

Make a card disappear by removing the card at the top of the stack.
Return the adjusted stack.

```groovy
def stack = [3, 2, 6, 4, 8]
new ElysesEnchantments().removeItemFromTop(stack)
// => [3, 2, 6, 4]
```

## 6. Insert a card at the bottom of the stack

Make a card appear by inserting a new card at the bottom of the stack.
Return the adjusted stack.

```groovy
def stack = [5, 9, 7, 1]
def newCard = 8
new ElysesEnchantments().insertItemAtBottom(stack, newCard)
// => [8, 5, 9, 7, 1]
```

## 7. Remove a card from the bottom of the stack

Make a card disappear by removing the card at the bottom of the stack.
Return the adjusted stack.

```groovy
def stack = [8, 5, 9, 7, 1]
new ElysesEnchantments().removeItemAtBottom(stack)
// => [5, 9, 7, 1]
```

## 8. Check the size of the stack

Check whether the size of the stack is equal to `stackSize` or not.

```groovy
def stack = [3, 2, 6, 4, 8]
def stackSize = 4
new ElysesEnchantments().checkSizeOfStack(stack, stackSize)
// => false
```
