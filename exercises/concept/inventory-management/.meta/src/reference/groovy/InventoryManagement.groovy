class InventoryManagement {

    def createInventory(items) {
        addItems([:], items)
    }

    def addItems(inventory, items) {
        for (item in items) {
            inventory[item] = inventory.getOrDefault(item, 0) + 1
        }
        inventory
    }

    def decrementItems(inventory, items) {
        for (item in items) {
            if (inventory.containsKey(item)) {
                inventory[item] = Math.max(inventory[item] - 1, 0)
            }
        }
        inventory
    }

    def removeItem(inventory, item) {
        def remaining = new LinkedHashMap(inventory)
        remaining.remove(item)
        remaining
    }

    def listInventory(inventory) {
        def available = []
        for (entry in inventory.sort()) {
            if (entry.value > 0) {
                available << [entry.key, entry.value]
            }
        }
        available
    }

}
