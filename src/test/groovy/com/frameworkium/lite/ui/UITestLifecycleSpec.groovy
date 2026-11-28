package com.frameworkium.lite.ui

import com.frameworkium.lite.ui.driver.lifecycle.DriverLifecycle
import org.openqa.selenium.WebDriver
import org.openqa.selenium.WrapsDriver
import org.openqa.selenium.remote.RemoteWebDriver
import org.openqa.selenium.remote.SessionId
import spock.lang.Specification

class UITestLifecycleSpec extends Specification {

    def originalLifecycle = UITestLifecycle.driverLifecycle

    def cleanup() {
        UITestLifecycle.driverLifecycle = originalLifecycle
    }

    def "the remote session ID is read through every decorator"() {
        given:
            def remote = Stub(RemoteWebDriver) { getSessionId() >> new SessionId("abc") }
            def decorated = decorate(decorate(remote))
            UITestLifecycle.driverLifecycle = Stub(DriverLifecycle) { getWebDriver() >> decorated }
        expect:
            UITestLifecycle.get().getRemoteSessionId() == "abc"
    }

    def decorate(WebDriver driver) {
        Stub(WebDriver, additionalInterfaces: [WrapsDriver]) { getWrappedDriver() >> driver }
    }
}
