package io.student.rangiffler.junit.extension;

import com.microsoft.playwright.BrowserContext;
import org.junit.jupiter.api.BeforeEach;

import java.time.Duration;

/**
 * Задаёт таймауты Playwright для контекста каждого UI-теста.
 */
public interface BrowserTimeouts {

    @BeforeEach
    default void configureBrowserTimeouts(BrowserContext context) {
        context.setDefaultTimeout(Duration.ofSeconds(5).toMillis());
        context.setDefaultNavigationTimeout(Duration.ofSeconds(30).toMillis());
    }
}
