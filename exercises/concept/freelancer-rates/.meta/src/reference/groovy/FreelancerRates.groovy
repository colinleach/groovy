class FreelancerRates {

    def dayRate(ratePerHour) {
        ratePerHour * 8
    }

    def daysInBudget(budget, ratePerHour) {
        Math.floor(budget / dayRate(ratePerHour))
    }

    def priceWithMonthlyDiscount(ratePerHour, numDays, discount) {
        def billableDaysPerMonth = 22
        def numMonths = numDays.intdiv(billableDaysPerMonth)
        def monthlyRate = billableDaysPerMonth * dayRate(ratePerHour)
        def monthlyDiscountedRate = (1 - discount) * monthlyRate

        def numExtraDays = numDays % billableDaysPerMonth
        def priceExtraDays = numExtraDays * dayRate(ratePerHour)

        Math.ceil(numMonths * monthlyDiscountedRate + priceExtraDays)
    }

}
