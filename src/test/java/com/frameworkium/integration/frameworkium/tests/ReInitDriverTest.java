package com.frameworkium.integration.frameworkium.tests;

import static org.assertj.core.api.Assertions.assertThat;

import com.frameworkium.integration.frameworkium.ReInitBrowserRetry;
import com.frameworkium.integration.interactions.pages.WelcomePage;
import com.frameworkium.lite.ui.UITestLifecycle;
import com.frameworkium.lite.ui.tests.BaseUITest;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class ReInitDriverTest extends BaseUITest {

    private WebDriver quitDriver;

    @Test(retryAnalyzer = ReInitBrowserRetry.class)
    public void browser_is_re_initialised_if_test_is_restarted() {
        var driver = UITestLifecycle.get().getWebDriver();
        // On the retry this also shows that the new browser works
        WelcomePage.open();

        if (quitDriver == null) {
            quitDriver = driver;
            driver.quit();
            driver.getTitle(); // throws as the session has gone
        }

        assertThat(driver).isNotSameAs(quitDriver);
    }
}
