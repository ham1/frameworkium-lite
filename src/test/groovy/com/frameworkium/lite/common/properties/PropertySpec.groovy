package com.frameworkium.lite.common.properties

import spock.lang.Specification
import spock.util.environment.RestoreSystemProperties

@RestoreSystemProperties
class PropertySpec extends Specification {

    def setupSpec() {
        // a failure while the enum initialises would break it for every later spec
        Property.values()
    }

    def "a config file that does not exist is reported by name"() {
        given:
            System.setProperty("config", "no-such-config.yaml")
        when:
            Property.loadConfigFile()
        then:
            def e = thrown(IllegalArgumentException)
            e.message.contains("no-such-config.yaml")
    }
}
