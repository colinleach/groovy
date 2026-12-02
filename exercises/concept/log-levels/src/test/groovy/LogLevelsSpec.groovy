import spock.lang.*

class LogLevelsSpec extends Specification {

    def "1. Get message from a log line"() {
        expect:
        new LogLevels().message(logLine) == expected

        where:
        logLine                                  || expected
        '[ERROR]: Stack overflow'                || 'Stack overflow'
        '[WARNING]: Disk almost full'            || 'Disk almost full'
        '[INFO]: File moved'                     || 'File moved'
        '[WARNING]:   \tTimezone not set  \r\n'  || 'Timezone not set'
    }

    @Ignore
    def "2. Get log level from a log line"() {
        expect:
        new LogLevels().logLevel(logLine) == expected

        where:
        logLine                        || expected
        '[ERROR]: Disk full'           || 'error'
        '[WARNING]: Unsafe password'   || 'warning'
        '[INFO]: Timezone changed'     || 'info'
    }

    @Ignore
    def "3. Reformat a log line"() {
        expect:
        new LogLevels().reformat(logLine) == expected

        where:
        logLine                                  || expected
        '[ERROR]: Segmentation fault'            || 'Segmentation fault (error)'
        '[WARNING]: Decreased performance'       || 'Decreased performance (warning)'
        '[INFO]: Disk defragmented'              || 'Disk defragmented (info)'
        '[ERROR]: \t Corrupt disk\t \t \r\n'     || 'Corrupt disk (error)'
    }

}
