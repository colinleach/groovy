// Aiming to solve this early concept exercise without regex knowledge

class LogLevels {

    def splitLine(logLine) {
        logLine.split(': ', 2)
    }

    def message(logLine) {
        splitLine(logLine)[1].trim()
    }

    def logLevel(logLine) {
        splitLine(logLine)[0][1..-2].toLowerCase()
    }

    def reformat(logLine) {
        "${message(logLine)} (${logLevel(logLine)})"
    }

}
