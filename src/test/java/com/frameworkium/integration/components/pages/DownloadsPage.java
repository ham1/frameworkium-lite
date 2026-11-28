package com.frameworkium.integration.components.pages;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

import com.frameworkium.integration.components.elements.HeaderComponent;
import com.frameworkium.integration.site.LocalSite;
import com.frameworkium.lite.htmlelements.element.Link;
import com.frameworkium.lite.ui.annotations.Visible;
import com.frameworkium.lite.ui.pages.BasePage;

import org.openqa.selenium.support.FindBy;

public class DownloadsPage extends BasePage<DownloadsPage> {

    @Visible
    private HeaderComponent header;

    @Visible
    @FindBy(css = "a.card-link")
    private Link latestDownloadLink;

    public static DownloadsPage open() {
        return new DownloadsPage().get(LocalSite.url("/downloads.html"));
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
