import spock.lang.*

class LasagnaSpec extends Specification {

    def "1. Expected minutes in the oven"() {
        expect:
        new Lasagna().expectedMinutesInOven() == 60
    }

    @Ignore
    def "2. Remaining minutes in the oven"() {
        expect:
        new Lasagna().remainingMinutesInOven(minutesInOven) == expected

        where:
        minutesInOven || expected
        25            || 35
        50            || 10
        60            || 0
    }

    @Ignore
    def "3. Preparation time in minutes"() {
        expect:
        new Lasagna().preparationTimeInMinutes(layers) == expected

        where:
        layers || expected
        1      || 2
        4      || 8
    }

    @Ignore
    def "4. Total time in minutes"() {
        expect:
        new Lasagna().totalTimeInMinutes(layers, minutesInOven) == expected

        where:
        layers | minutesInOven || expected
        1      | 30            || 32
        3      | 20            || 26
        4      | 8             || 16
    }

}
