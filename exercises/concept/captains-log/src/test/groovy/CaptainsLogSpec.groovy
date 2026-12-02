import spock.lang.*

// Many of these tests check properties of the result, rather than precise values.
// With a big enough sample size (set in REPEATS),
// the rate of false failures should be extremely low.

class CaptainsLogSpec extends Specification {

    static final REPEATS = 10_000

    static final PLANETARY_CLASSES = ['D', 'H', 'J', 'K', 'L', 'M', 'N', 'R', 'T', 'Y']

    def captainsLog = new CaptainsLog()

    // A chi-squared style check that values are spread evenly over three equal bands
    static isUniform(values) {
        def counts = [0, 0, 0]
        values.each { value ->
            if (value < 41333) {
                counts[0]++
            } else if (value < 41667) {
                counts[1]++
            } else {
                counts[2]++
            }
        }
        def expected = values.size() / 3
        counts.sum { (it - expected) ** 2 } / expected < 10
    }

    def "1. All generated planets are valid"() {
        when:
        def planets = (1..REPEATS).collect { captainsLog.randomPlanet().toString() }

        then:
        planets.every { it in PLANETARY_CLASSES }
    }

    @Ignore
    def "1. All valid planets are generated"() {
        when:
        def planets = (1..REPEATS).collect { captainsLog.randomPlanet().toString() }

        then:
        PLANETARY_CLASSES.every { it in planets }
    }

    @Ignore
    def "2. Registry numbers have the correct format and range"() {
        when:
        def registryNumbers = (1..REPEATS).collect { captainsLog.randomShipRegistryNumber().toString() }

        then:
        registryNumbers.every { it.length() == 8 }
        registryNumbers.every { it.startsWith('NCC-') }
        registryNumbers.every { it[4..-1].isInteger() && (it[4..-1] as int) in 1000..9999 }
    }

    @Ignore
    def "3. Stardates have the correct range and are uniformly distributed"() {
        when:
        def stardates = (1..REPEATS).collect { captainsLog.randomStardate() }

        then:
        stardates.every { 41000 <= it && it <= 42000 }
        isUniform(stardates)
    }

    @Ignore
    def "4. Rounded stardates have the correct range and are uniformly distributed"() {
        when:
        def stardates = (1..REPEATS).collect { captainsLog.randomStardateV2() }

        then:
        stardates.every { 41000 <= it && it <= 42000 }
        isUniform(stardates)
    }

    @Ignore
    def "4. Rounded stardates have one decimal place"() {
        when:
        def stardates = (1..REPEATS).collect { captainsLog.randomStardateV2() }

        then:
        stardates.every { Math.abs(it * 10 - Math.round(it * 10)) < 1e-6 }
    }

    @Ignore
    def "5. Picked starships are a random selection from the input list"() {
        given:
        def starships = (1..100).collect { captainsLog.randomShipRegistryNumber().toString() }.unique()
        def original = new ArrayList(starships)

        when:
        def fleet = captainsLog.pickStarships(starships, numberNeeded)

        then: 'the fleet has the requested size'
        fleet.size() == numberNeeded

        and: 'the starships are taken from the input list'
        fleet.every { it in starships }

        and: 'there are no duplicates'
        fleet.unique(false).size() == fleet.size()

        and: 'the starships are chosen at random'
        (0..<numberNeeded).count { fleet[it] == starships[it] } <= 4

        and: 'the input list is unchanged'
        starships == original

        where:
        numberNeeded << [1, 2, 5, 10, 20]
    }

}
