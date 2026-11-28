package com.frameworkium.integration.frameworkium;

import org.openqa.selenium.NoSuchSessionException;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class ReInitBrowserRetry implements IRetryAnalyzer {

    private boolean retried;

    @Override
    public boolean retry(ITestResult result) {
        // Only once, so a browser that is never replaced fails the test instead of looping
        if (retried || !(result.getThrowable() instanceof NoSuchSessionException)) {
            return false;
        }
        retried = true;
        return true;
    }
}
