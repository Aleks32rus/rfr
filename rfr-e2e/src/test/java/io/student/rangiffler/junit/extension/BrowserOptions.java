package io.student.rangiffler.junit.extension;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.junit.Options;
import com.microsoft.playwright.junit.OptionsFactory;
import io.student.rangiffler.config.PlaywrightOptions;
import io.student.rangiffler.config.TestConfig;

/**
 * Общие настройки браузера для UI-тестов Rangiffler.
 */
public final class BrowserOptions implements OptionsFactory {

    @Override
    public Options getOptions() {
        return new PlaywrightOptions().getOptions()
                .setContextOptions(contextOptions())
                .setTestIdAttribute("data-test-id");
    }

    private Browser.NewContextOptions contextOptions() {
        return new Browser.NewContextOptions()
                .setViewportSize(TestConfig.viewportWidth(), TestConfig.viewportHeight())
                .setScreenSize(1920, 1080);
    }
}
