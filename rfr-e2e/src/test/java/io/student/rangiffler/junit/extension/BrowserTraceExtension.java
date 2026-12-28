package io.student.rangiffler.junit.extension;

import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.impl.junit.BrowserContextExtension;
import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Записывает трассировку UI-теста и прикладывает её к Allure при падении.
 */
public final class BrowserTraceExtension implements BeforeEachCallback, AfterTestExecutionCallback {

    @Override
    public void beforeEach(ExtensionContext context) {
        tracing(context).start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));
    }

    @Override
    public void afterTestExecution(ExtensionContext context) throws IOException {
        Tracing tracing = tracing(context);
        if (context.getExecutionException().isEmpty()) {
            tracing.stop();
            return;
        }
        Path file = Files.createTempFile("playwright-trace-", ".zip");
        try {
            tracing.stop(new Tracing.StopOptions().setPath(file));
            try (InputStream stream = Files.newInputStream(file)) {
                Allure.attachment("Playwright trace", "application/zip", stream, AttachmentOptions.withFileExtension("zip"));
            }
        } finally {
            Files.deleteIfExists(file);
        }
    }

    private Tracing tracing(ExtensionContext context) {
        return BrowserContextExtension.getOrCreateBrowserContext(context).tracing();
    }
}
