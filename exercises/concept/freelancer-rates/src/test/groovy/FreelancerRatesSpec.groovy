import spock.lang.*

class FreelancerRatesSpec extends Specification {

    static final TOLERANCE = 0.000001

    def "1. Calculate the day rate given an hourly rate"() {
        expect:
        Math.abs(new FreelancerRates().dayRate(ratePerHour) - expected) < TOLERANCE

        where:
        ratePerHour || expected
        16          || 128
        25          || 200
        31.4        || 251.2
        89.89       || 719.12
        97.654321   || 781.234568
    }

    @Ignore
    def "2. Calculate the number of workdays given a fixed budget"() {
        expect:
        new FreelancerRates().daysInBudget(budget, ratePerHour) == expected

        where:
        budget | ratePerHour || expected
        1280   | 16          || 10
        1280   | 25          || 6
        835    | 12          || 8
        20000  | 89          || 28
    }

    @Ignore
    def "3. Calculate the discounted rate for large projects"() {
        expect:
        new FreelancerRates().priceWithMonthlyDiscount(ratePerHour, numDays, discount) == expected

        where:
        ratePerHour | numDays | discount || expected
        16          | 70      | 0        || 8960
        16          | 130     | 0.15     || 14528
        29.654321   | 220     | 0.112    || 46347
        29.654321   | 155     | 0.2547   || 27467
        89          | 230     | 0.42     || 97972
    }

}
