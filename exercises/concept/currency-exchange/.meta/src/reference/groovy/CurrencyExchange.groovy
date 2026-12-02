class CurrencyExchange {

    def exchangeMoney(budget, exchangeRate) {
        budget / exchangeRate
    }

    def getChange(budget, exchangingValue) {
        budget - exchangingValue
    }

    def getValueOfBills(denomination, numberOfBills) {
        denomination * numberOfBills
    }

    def getNumberOfBills(amount, denomination) {
        (amount / denomination) as long
    }

    def getLeftoverOfBills(amount, denomination) {
        amount % denomination
    }

    def exchangeableValue(budget, exchangeRate, spread, denomination) {
        def exchangeFee = exchangeRate * spread / 100
        def exchangeValue = exchangeMoney(budget, exchangeRate + exchangeFee)
        def numberOfBills = getNumberOfBills(exchangeValue, denomination)
        getValueOfBills(denomination, numberOfBills)
    }

}
