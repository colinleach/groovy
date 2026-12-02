import spock.lang.*

class ElysesEnchantmentsSpec extends Specification {

    def "1. Retrieve a card from a stack"() {
        expect:
        new ElysesEnchantments().getItem(stack, position) == expected

        where:
        stack     | position || expected
        [1, 2, 3] | 0        || 1
        [4, 5, 6] | 1        || 5
        [9, 8, 7] | 2        || 7
    }

    @Ignore
    def "2. Exchange a card in the stack"() {
        expect:
        new ElysesEnchantments().setItem(stack, position, replacementCard) == expected

        where:
        stack     | position | replacementCard || expected
        [1, 2, 3] | 0        | 7               || [7, 2, 3]
        [2, 2, 2] | 1        | 5               || [2, 5, 2]
        [7, 7, 6] | 2        | 7               || [7, 7, 7]
    }

    @Ignore
    def "3. Insert a card at the top of the stack"() {
        expect:
        new ElysesEnchantments().insertItemAtTop(stack, newCard) == expected

        where:
        stack     | newCard || expected
        [1]       | 5       || [1, 5]
        [1, 5]    | 9       || [1, 5, 9]
        [1, 5, 9] | 2       || [1, 5, 9, 2]
        [1, 5, 9] | 8       || [1, 5, 9, 8]
    }

    @Ignore
    def "4. Remove a card from the stack"() {
        expect:
        new ElysesEnchantments().removeItem(stack, position) == expected

        where:
        stack        | position || expected
        [1, 2, 3, 4] | 0        || [2, 3, 4]
        [1, 2, 3, 4] | 3        || [1, 2, 3]
        [1, 2, 3, 4] | 1        || [1, 3, 4]
    }

    @Ignore
    def "5. Remove the top card from the stack"() {
        expect:
        new ElysesEnchantments().removeItemFromTop(stack) == expected

        where:
        stack     || expected
        [1]       || []
        [1, 2, 3] || [1, 2]
    }

    @Ignore
    def "6. Insert a card at the bottom of the stack"() {
        expect:
        new ElysesEnchantments().insertItemAtBottom(stack, newCard) == expected

        where:
        stack     | newCard || expected
        [1]       | 5       || [5, 1]
        [5, 1]    | 9       || [9, 5, 1]
        [9, 5, 1] | 2       || [2, 9, 5, 1]
        [9, 5, 1] | 8       || [8, 9, 5, 1]
    }

    @Ignore
    def "7. Remove a card from the bottom of the stack"() {
        expect:
        new ElysesEnchantments().removeItemAtBottom(stack) == expected

        where:
        stack     || expected
        [1]       || []
        [1, 2, 3] || [2, 3]
    }

    @Ignore
    def "8. Check the size of the stack"() {
        expect:
        new ElysesEnchantments().checkSizeOfStack(stack, stackSize) == expected

        where:
        stack           | stackSize || expected
        []              | 0         || true
        []              | 1         || false
        [7]             | 0         || false
        [7]             | 1         || true
        [7]             | 2         || false
        [2, 4, 6, 8]    | 3         || false
        [2, 4, 6, 8]    | 4         || true
        [2, 4, 6, 8]    | 15        || false
        [1, 3, 5, 7, 9] | 3         || false
        [1, 3, 5, 7, 9] | 4         || false
        [1, 3, 5, 7, 9] | 5         || true
    }

}
