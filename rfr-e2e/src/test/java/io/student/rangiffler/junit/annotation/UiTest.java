package io.student.rangiffler.junit.annotation;

import com.microsoft.playwright.junit.UsePlaywright;
import io.student.rangiffler.junit.extension.BrowserOptions;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Timeout;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Отмечает UI-тесты Rangiffler и подключает настройки Playwright.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Tag("ui")
@Timeout(30)
@UsePlaywright(BrowserOptions.class)
public @interface UiTest {
}
