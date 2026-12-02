class Lasagna {

    def expectedMinutesInOven() {
        60
    }

    def remainingMinutesInOven(actualMinutesInOven) {
        expectedMinutesInOven() - actualMinutesInOven
    }

    def preparationTimeInMinutes(numberOfLayers) {
        numberOfLayers * 2
    }

    def totalTimeInMinutes(numberOfLayers, actualMinutesInOven) {
        preparationTimeInMinutes(numberOfLayers) + actualMinutesInOven
    }

}
