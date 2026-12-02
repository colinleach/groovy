import spock.lang.*

class CarsAssembleSpec extends Specification {

    static final TOLERANCE = 0.001

    def "1. Success rate"() {
        expect:
        Math.abs(new CarsAssemble().successRate(speed) - expected) < TOLERANCE

        where:
        speed || expected
        0     || 0.0
        1     || 1.0
        4     || 1.0
        5     || 0.9
        9     || 0.8
        10    || 0.77
    }

    @Ignore
    def "2. Production rate per hour"() {
        expect:
        Math.abs(new CarsAssemble().productionRatePerHour(speed) - expected) < TOLERANCE

        where:
        speed || expected
        0     || 0.0
        1     || 221.0
        4     || 884.0
        7     || 1392.3
        9     || 1591.2
        10    || 1701.7
    }

    @Ignore
    def "3. Working items per minute"() {
        when:
        def result = new CarsAssemble().workingItemsPerMinute(speed)

        then:
        result instanceof Integer
        result == expected

        where:
        speed || expected
        0     || 0
        1     || 3
        5     || 16
        8     || 26
        9     || 26
        10    || 28
    }

}
