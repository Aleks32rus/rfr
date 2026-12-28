package io.student.rangiffler.test;

import io.student.rangiffler.junit.annotation.ProbeTarget;
import io.student.rangiffler.junit.extension.BrowserTraceExtension;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.platform.engine.TestExecutionResult;
import org.junit.platform.testkit.engine.EngineTestKit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.platform.engine.discovery.DiscoverySelectors.selectClass;

/**
 * Проверяет завершение трассировки при сбое подготовки теста.
 */
@DisplayName("Завершение трассировки браузера")
final class BrowserTraceExtensionTest {
    @Test
    @DisplayName("Сбой до запуска трассировки не вызывает дополнительную ошибку при завершении")
    void failedPreparationCannotCauseAnotherFailure() {
        Throwable failure = EngineTestKit.engine("junit-jupiter").selectors(selectClass(Scenario.class))
                .configurationParameter("rfr.probe.targets.enabled", "true")
                .execute().testEvents().failed().list().getFirst()
                .getRequiredPayload(TestExecutionResult.class).getThrowable().orElseThrow();
        assertThat(failure).as("Завершение не должно добавлять ошибку к сбою подготовки")
                .hasMessage("Сбой подготовки").hasNoSuppressedExceptions();
    }

    /**
     * Прерывает подготовку до вызова расширения трассировки.
     */
    static final class Failure implements BeforeEachCallback {
        @Override
        public void beforeEach(ExtensionContext context) {
            throw new IllegalStateException("Сбой подготовки");
        }
    }

    /**
     * Воспроизводит пропуск запуска трассировки в жизненном цикле JUnit.
     */
    @ProbeTarget
    @ExtendWith({Failure.class, BrowserTraceExtension.class})
    @DisplayName("Ошибка подготовки до запуска трассировки")
    static final class Scenario {
        @Test
        @DisplayName("Тест не доходит до выполнения")
        void preparationFails() {
            throw new AssertionError("Тест не должен был запуститься");
        }
    }
}
