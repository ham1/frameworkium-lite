package com.frameworkium.integration.documentation.pages;

import com.frameworkium.integration.site.LocalSite;
import com.frameworkium.lite.htmlelements.element.Link;
import com.frameworkium.lite.htmlelements.element.TextInput;
import com.frameworkium.lite.ui.ExtraExpectedConditions;
import com.frameworkium.lite.ui.annotations.Visible;
import com.frameworkium.lite.ui.pages.BasePage;
import com.frameworkium.lite.ui.pages.PageFactory;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DeveloperGuidePage extends BasePage<DeveloperGuidePage> {

    @Visible
    @FindBy(css = "input[name='as_q']")
    private TextInput searchField;

    @FindBy(linkText = "Bootstrap")
    private Link bootstrapSearchItem;

    @FindBy(id = "loading")
    private WebElement loading;

    public static DeveloperGuidePage open() {
        return PageFactory.newInstance(
                DeveloperGuidePage.class, LocalSite.url("/developer_guide.html"));
    }

    public DeveloperGuidePage searchDeveloperGuide(String inputText) {
        searchField.sendKeys(inputText);
        return this;
    }

    public DeveloperGuidePage clickBootstrapSearchItem() {
        bootstrapSearchItem.click();
        wait.until(ExtraExpectedConditions.notPresentOrInvisible(loading));
        return this;
    }

    public String getGuideTitle() {
        return getTitle();
    }
}
