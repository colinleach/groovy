import spock.lang.*

class CurrencyExchangeSpec extends Specification {

    static isWholeNumberType(value) {
        value instanceof Integer || value instanceof Long || value instanceof BigInteger
    }

    def "1. Estimate value after exchange"() {
        expect:
        Math.abs(new CurrencyExchange().exchangeMoney(budget, exchangeRate) - expected) < 0.1

        where:
        budget | exchangeRate || expected
        100000 | 0.8          || 125000
        700000 | 10.0         || 70000
    }

    @Ignore
    def "2. Calculate currency left after an exchange"() {
        expect:
        Math.abs(new CurrencyExchange().getChange(budget, exchangingValue) - expected) < 0.1

        where:
        budget | exchangingValue || expected
        463000 | 5000            || 458000
        1250   | 120             || 1130
        15000  | 1380            || 13620
    }

    @Ignore
    def "3. Calculate value of bills"() {
        expect:
        new CurrencyExchange().getValueOfBills(denomination, numberOfBills) == expected

        where:
        denomination | numberOfBills || expected
        10000        | 128           || 1280000
        50           | 360           || 18000
        200          | 200           || 40000
    }

    @Ignore
    def "4. Calculate number of bills"() {
        when:
        def result = new CurrencyExchange().getNumberOfBills(amount, denomination)

        then:
        isWholeNumberType(result)
        result == expected

        where:
        amount | denomination || expected
        163270 | 50000        || 3
        54361  | 1000         || 54
        127.5  | 5            || 25
    }

    @Ignore
    def "5. Calculate leftover after exchanging into bills"() {
        expect:
        Math.abs(new CurrencyExchange().getLeftoverOfBills(amount, denomination) - expected) < 1e-8

        where:
        amount   | denomination || expected
        10.1     | 10           || 0.1
        654321.0 | 5            || 1.0
        3.14     | 2            || 1.14
    }

    @Ignore
    def "6. Calculate value after exchange"() {
        when:
        def result = new CurrencyExchange().exchangeableValue(budget, exchangeRate, spread, denomination)

        then:
        isWholeNumberType(result)
        result == expected

        where:
        budget | exchangeRate | spread | denomination || expected
        100000 | 10.61        | 10     | 1            || 8568
        1500   | 0.84         | 25     | 40           || 1400
        470000 | 1050         | 30     | 10000000000  || 0
        470000 | 0.00000009   | 30     | 700          || 4017094016600
        425.33 | 0.0009       | 30     | 700          || 363300
    }

}
