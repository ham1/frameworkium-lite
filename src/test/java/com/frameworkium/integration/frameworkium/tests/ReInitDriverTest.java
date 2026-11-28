package com.frameworkium.integration.frameworkium.tests;

import static org.assertj.core.api.Assertions.assertThat;

import com.frameworkium.integration.frameworkium.ReInitBrowserRetry;
import com.frameworkium.integration.interactions.pages.WelcomePage;
import com.frameworkium.lite.ui.UITestLifecycle;
import com.frameworkium.lite.ui.tests.BaseUITest;

import org.testng.annotations.Test;

public class ReInitDriverTest extends BaseUITest {

    private String quitSessionId;

    @Test(retryAnalyzer = ReInitBrowserRetry.class)
    public void browser_is_re_initialised_if_test_is_restarted() {
        // On the retry this also shows that the new browser works
        WelcomePage.open();
        var sessionId = UITestLifecycle.get().getRemoteSessionId();

        if (quitSessionId == null) {
            quitSessionId = sessionId;
            var driver = UITestLifecycle.get().getWebDriver();
            driver.quit();
            driver.getTitle(); // throws as the session has gone
        }

        assertThat(sessionId).isNotEqualTo(quitSessionId);
    }
}
