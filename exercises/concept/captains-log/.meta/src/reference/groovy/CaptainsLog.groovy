class CaptainsLog {

    def random = new Random()

    def planetaryClasses = ['D', 'H', 'J', 'K', 'L', 'M', 'N', 'R', 'T', 'Y']

    def randomPlanet() {
        planetaryClasses[random.nextInt(planetaryClasses.size())]
    }

    def randomShipRegistryNumber() {
        "NCC-${random.nextInt(1000, 10000)}"
    }

    def randomStardate() {
        41000 + 1000 * random.nextDouble()
    }

    def randomStardateV2() {
        random.nextInt(410000, 420001) / 10
    }

    def pickStarships(starships, numberNeeded) {
        starships.shuffled().take(numberNeeded)
    }

}
