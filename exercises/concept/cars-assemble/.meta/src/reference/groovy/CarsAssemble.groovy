class CarsAssemble {

    def successRate(speed) {
        if (speed == 0) {
            return 0.0
        }
        if (speed <= 4) {
            return 1.0
        }
        if (speed <= 8) {
            return 0.9
        }
        if (speed == 9) {
            return 0.8
        }
        0.77
    }

    def productionRatePerHour(speed) {
        def carsPerHourAtSpeedOne = 221
        carsPerHourAtSpeedOne * speed * successRate(speed)
    }

    def workingItemsPerMinute(speed) {
        (productionRatePerHour(speed) / 60) as int
    }

}
