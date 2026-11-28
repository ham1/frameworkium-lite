package com.frameworkium.integration.seleniumhq.pages;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

import com.frameworkium.integration.seleniumhq.components.HeaderComponent;
import com.frameworkium.integration.site.LocalSite;
import com.frameworkium.lite.htmlelements.element.Link;
import com.frameworkium.lite.ui.annotations.Visible;
import com.frameworkium.lite.ui.pages.BasePage;

import org.openqa.selenium.support.FindBy;

public class SeleniumDownloadPage extends BasePage<SeleniumDownloadPage> {

    @Visible
    private HeaderComponent header;

    @Visible
    @FindBy(css = "a.card-link")
    private Link latestDownloadLink;

    public static SeleniumDownloadPage open() {
        return new SeleniumDownloadPage().get(LocalSite.url("/downloads.html"));
    }

    public String getLatestVersion() {
        return latestDownloadLink.getText();
    }

    public void waitForContent() {
        wait.until(visibilityOf(latestDownloadLink));
    }

    public void log() {
        logger.trace("Using the BasePage logger");
        logger.info("Using the BasePage logger");
    }
}
