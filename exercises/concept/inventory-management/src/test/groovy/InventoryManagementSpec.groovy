import spock.lang.*

class InventoryManagementSpec extends Specification {

    def "1. Create an inventory from a list"() {
        expect:
        new InventoryManagement().createInventory(['wood', 'iron', 'iron', 'diamond', 'diamond']) == [wood: 1, iron: 2, diamond: 2]
    }

    @Ignore
    def "2. Add items from a list to an existing map"() {
        expect:
        new InventoryManagement().addItems(inventory, items) == expected

        where:
        inventory                      | items                       || expected
        [wood: 4, iron: 2]             | ['iron', 'iron']            || [wood: 4, iron: 4]
        [wood: 2, gold: 1, diamond: 3] | ['wood', 'gold', 'gold']    || [wood: 3, gold: 3, diamond: 3]
        [iron: 1, diamond: 2]          | ['iron', 'wood', 'wood']    || [iron: 2, diamond: 2, wood: 2]
        [:]                            | ['iron', 'iron', 'diamond'] || [iron: 2, diamond: 1]
    }

    @Ignore
    def "3. Decrement items from the inventory"() {
        expect:
        new InventoryManagement().decrementItems(inventory, items) == expected

        where:
        inventory                      | items                                                  || expected
        [iron: 3, diamond: 4, gold: 2] | ['iron', 'iron', 'diamond', 'gold', 'gold']            || [iron: 1, diamond: 3, gold: 0]
        [wood: 2, iron: 3, diamond: 1] | ['wood', 'wood', 'wood', 'iron', 'diamond', 'diamond'] || [wood: 0, iron: 2, diamond: 0]
        [iron: 3, gold: 2]             | ['iron', 'wood', 'iron', 'diamond']                    || [iron: 1, gold: 2]
    }

    @Ignore
    def "4. Remove an entry entirely from the inventory"() {
        expect:
        new InventoryManagement().removeItem(inventory, item) == expected

        where:
        inventory                      | item      || expected
        [iron: 1, diamond: 2, gold: 1] | 'diamond' || [iron: 1, gold: 1]
        [iron: 1, diamond: 2, gold: 1] | 'wood'    || [iron: 1, diamond: 2, gold: 1]
    }

    @Ignore
    def "5. Return the entire content of the inventory"() {
        expect:
        new InventoryManagement().listInventory(inventory) == expected

        where:
        inventory                                   || expected
        [coal: 15, diamond: 3, wood: 67, silver: 0] || [['coal', 15], ['diamond', 3], ['wood', 67]]
        [coal: 7, wood: 11, diamond: 2, iron: 7]    || [['coal', 7], ['diamond', 2], ['iron', 7], ['wood', 11]]
        [silver: 0]                                 || []
    }

}
