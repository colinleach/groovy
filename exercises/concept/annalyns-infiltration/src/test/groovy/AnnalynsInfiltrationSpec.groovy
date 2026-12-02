import spock.lang.*

class AnnalynsInfiltrationSpec extends Specification {

    def "1. Can fast attack if the knight is sleeping"() {
        expect:
        new AnnalynsInfiltration().canFastAttack(knightIsAwake) == expected

        where:
        knightIsAwake || expected
        true          || false
        false         || true
    }

    @Ignore
    def "2. Can spy if at least one character is awake"() {
        expect:
        new AnnalynsInfiltration().canSpy(knightIsAwake, archerIsAwake, prisonerIsAwake) == expected

        where:
        knightIsAwake | archerIsAwake | prisonerIsAwake || expected
        false         | false         | false           || false
        true          | false         | false           || true
        false         | true          | false           || true
        false         | false         | true            || true
        false         | true          | true            || true
        true          | false         | true            || true
        true          | true          | false           || true
        true          | true          | true            || true
    }

    @Ignore
    def "3. Can signal the prisoner if the archer is sleeping and the prisoner is awake"() {
        expect:
        new AnnalynsInfiltration().canSignalPrisoner(archerIsAwake, prisonerIsAwake) == expected

        where:
        archerIsAwake | prisonerIsAwake || expected
        false         | true            || true
        true          | false           || false
        false         | false           || false
        true          | true            || false
    }

    @Ignore
    def "4. Can free the prisoner"() {
        expect:
        new AnnalynsInfiltration().canFreePrisoner(knightIsAwake, archerIsAwake, prisonerIsAwake, petDogIsPresent) == expected

        where:
        knightIsAwake | archerIsAwake | prisonerIsAwake | petDogIsPresent || expected
        true          | true          | true            | true            || false
        true          | true          | true            | false           || false
        false         | false         | false           | true            || true
        false         | false         | false           | false           || false
        false         | false         | true            | true            || true
        false         | false         | true            | false           || true
        false         | true          | false           | true            || false
        false         | true          | false           | false           || false
        true          | false         | false           | true            || true
        true          | false         | false           | false           || false
        false         | true          | true            | true            || false
        false         | true          | true            | false           || false
        true          | false         | true            | true            || true
        true          | false         | true            | false           || false
        true          | true          | false           | true            || false
        true          | true          | false           | false           || false
    }

}
