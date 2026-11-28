package com.frameworkium.lite.ui.listeners

import com.frameworkium.lite.ui.tests.BaseUITest
import org.openqa.selenium.TakesScreenshot
import org.openqa.selenium.WebDriverException
import org.testng.ITestResult
import spock.lang.Ignore
import spock.lang.Specification

import java.nio.file.Files
import java.nio.file.Paths

class ScreenshotListenerSpec extends Specification {

    def testName = "testName"
    def defaultScreenshotFolder = Paths.get("screenshots")

    def setup() {
        Files.createDirectories(defaultScreenshotFolder)
    }

    def cleanup() {
        listAllTestScreenshots()
                .map({ it.toFile() })
                .forEach({ it.delete() })
    }

    def sut = new ScreenshotListener()

    @Ignore
    def "takeScreenshotAndSaveLocally takes a screenshot and saves file"() {
        given:
            TakesScreenshot mockDriver = Mock()
            def screenshotCount = listAllTestScreenshots().count()
        when:
            sut.takeScreenshotAndSaveLocally(testName, mockDriver)
        then:
            1 * mockDriver.getScreenshotAs(_) >> { [1, 2, 3] as byte[] }
            listAllTestScreenshots().count() == screenshotCount + 1
    }

    def "a UI test that never got a browser does not make the listener throw"() {
        given:
            ITestResult result = Stub {
                getInstance() >> Stub(BaseUITest)
                getName() >> testName
            }
        when:
            sut.onTestFailure(result)
            sut.onTestSkipped(result)
        then:
            noExceptionThrown()
            listAllTestScreenshots().count() == 0
    }

    def "a screenshot which cannot be taken leaves no file behind"() {
        given:
            TakesScreenshot driver = Stub {
                getScreenshotAs(_) >> { throw new WebDriverException("browser has gone") }
            }
        when:
            sut.takeScreenshotAndSaveLocally(testName, driver)
        then:
            listAllTestScreenshots().count() == 0
    }

    def listAllTestScreenshots() {
        Files.walk(defaultScreenshotFolder)
                .filter({ it.toString().endsWith(testName + ".png") })
    }

}
