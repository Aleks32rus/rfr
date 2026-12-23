package io.student.rangiffler.config;

import com.microsoft.playwright.junit.Options;
import com.microsoft.playwright.junit.OptionsFactory;

/**
 * Передаёт общие настройки браузера расширению Playwright.
 */
public final class PlaywrightOptions implements OptionsFactory {
    @Override
    public Options getOptions() {
        return new Options().setBrowserName(TestConfig.browser()).setHeadless(TestConfig.headless());
    }
}
