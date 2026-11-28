package com.frameworkium.integration.seleniumhq.pages;

import com.frameworkium.integration.seleniumhq.components.HeaderComponent;
import com.frameworkium.integration.site.LocalSite;
import com.frameworkium.lite.ui.annotations.Visible;
import com.frameworkium.lite.ui.pages.BasePage;

import org.openqa.selenium.support.CacheLookup;

public class HomePage extends BasePage<HomePage> {

    @CacheLookup
    @Visible
    private HeaderComponent header;

    public static HomePage open() {
        return new HomePage().get(LocalSite.url("/home.html"));
    }

    public HeaderComponent getHeader() {
        return header;
    }
}
