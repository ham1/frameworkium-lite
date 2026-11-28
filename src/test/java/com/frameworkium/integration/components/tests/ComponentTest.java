package com.frameworkium.integration.components.tests;

import static org.assertj.core.api.Assertions.assertThat;

import com.frameworkium.integration.components.pages.HomePage;
import com.frameworkium.lite.ui.tests.BaseUITest;

import org.testng.annotations.Test;

public class ComponentTest extends BaseUITest {

    @Test
    public void component_example_test() {
        var latestVersion = HomePage.open().getHeader().clickDownloadLink().getLatestVersion();

        assertThat(latestVersion).matches("\\d\\.\\d+\\.\\d+.*");
    }
}
