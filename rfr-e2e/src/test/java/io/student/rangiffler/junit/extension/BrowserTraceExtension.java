package io.student.rangiffler.junit.extension;

import com.microsoft.playwright.Tracing;
import com.microsoft.playwright.impl.junit.BrowserContextExtension;
import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;
import org.junit.jupiter.api.extension.AfterEachCallback;
import org.junit.jupiter.api.extension.BeforeEachCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.opentest4j.TestAbortedException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Записывает трассировку UI-теста и прикладывает её к Allure при падении.
 */
public final class BrowserTraceExtension implements BeforeEachCallback, AfterEachCallback {
    private static final ExtensionContext.Namespace NAMESPACE = ExtensionContext.Namespace.create(BrowserTraceExtension.class);

    @Override
    public void beforeEach(ExtensionContext context) {
        Tracing tracing = BrowserContextExtension.getOrCreateBrowserContext(context).tracing();
        tracing.start(new Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));
        context.getStore(NAMESPACE).put(Tracing.class, tracing);
    }

    @Override
    public void afterEach(ExtensionContext context) throws IOException {
        Tracing tracing = context.getStore(NAMESPACE).remove(Tracing.class, Tracing.class);
        if (tracing == null) {
            return;
        }
        if (context.getExecutionException().filter(error -> !(error instanceof TestAbortedException)).isEmpty()) {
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
}
