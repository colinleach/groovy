class ElysesEnchantments {

    def getItem(stack, position) {
        stack[position]
    }

    def setItem(stack, position, replacementCard) {
        stack[position] = replacementCard
        stack
    }

    def insertItemAtTop(stack, newCard) {
        stack << newCard
    }

    def removeItem(stack, position) {
        stack.removeAt(position)
        stack
    }

    def removeItemFromTop(stack) {
        stack.removeLast()
        stack
    }

    def insertItemAtBottom(stack, newCard) {
        stack.add(0, newCard)
        stack
    }

    def removeItemAtBottom(stack) {
        stack.removeFirst()
        stack
    }

    def checkSizeOfStack(stack, stackSize) {
        stack.size() == stackSize
    }

}
