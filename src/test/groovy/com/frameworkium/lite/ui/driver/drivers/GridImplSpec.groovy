package com.frameworkium.lite.ui.driver.drivers

import org.openqa.selenium.chrome.ChromeOptions
import spock.lang.Specification
import spock.util.environment.RestoreSystemProperties

@RestoreSystemProperties
class GridImplSpec extends Specification {

    def "the requested browser version is sent as the W3C browserVersion capability"() {
        given:
            System.setProperty("gridURL", "http://localhost:4444/")
            System.setProperty("browserVersion", "158")
        when:
            def capabilities = new GridImpl(new ChromeOptions()).capabilities
        then:
            capabilities.getCapability("browserVersion") == "158"
            capabilities.getCapability("version") == null
    }
}
