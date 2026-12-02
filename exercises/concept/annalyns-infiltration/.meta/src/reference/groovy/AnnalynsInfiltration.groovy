class AnnalynsInfiltration {

    def canFastAttack(knightIsAwake) {
        !knightIsAwake
    }

    def canSpy(knightIsAwake, archerIsAwake, prisonerIsAwake) {
        knightIsAwake || archerIsAwake || prisonerIsAwake
    }

    def canSignalPrisoner(archerIsAwake, prisonerIsAwake) {
        prisonerIsAwake && !archerIsAwake
    }

    def canFreePrisoner(knightIsAwake, archerIsAwake, prisonerIsAwake, petDogIsPresent) {
        (petDogIsPresent && !archerIsAwake) ||
            (prisonerIsAwake && !knightIsAwake && !archerIsAwake)
    }

}
