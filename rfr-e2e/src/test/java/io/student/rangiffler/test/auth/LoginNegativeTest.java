package io.student.rangiffler.test.auth;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.junit.Options;
import com.microsoft.playwright.junit.OptionsFactory;
import com.microsoft.playwright.junit.UsePlaywright;
import io.student.rangiffler.data.TestUser;
import io.student.rangiffler.junit.annotation.UiTest;
import io.student.rangiffler.junit.annotation.User;
import io.student.rangiffler.junit.extension.BrowserTimeouts;
import io.student.rangiffler.junit.extension.BrowserOptions;
import io.student.rangiffler.page.LandingPage;
import io.student.rangiffler.utils.RandomDataUtils;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@UiTest
@DisplayName("Вход с некорректными учётными данными")
@UsePlaywright(LoginNegativeTest.EnglishLocale.class)
public class LoginNegativeTest implements BrowserTimeouts {

    /**
     * Английская локаль для проверки текста ошибок входа.
     */
    public static final class EnglishLocale implements OptionsFactory {
        @Override
        public Options getOptions() {
            Options options = new BrowserOptions().getOptions();
            options.contextOptions.setLocale("en-US");
            return options;
        }
    }

    @Test
    @DisplayName("Неверный пароль существующего пользователя: Bad credentials")
    void wrongPasswordShowsBadCredentials(Page page, @User TestUser user) {
        new LandingPage(page)
                .open()
                .login()
                .fillLoginForm(user.username(), user.password() + "!")
                .signInWithInvalidCredentials()
                .shouldHaveBadCredentialsError();
    }

    @Test
    @DisplayName("Несуществующий пользователь: Bad credentials")
    void unknownUsernameShowsBadCredentials(Page page) {
        new LandingPage(page)
                .open()
                .login()
                .fillLoginForm("missing_" + RandomDataUtils.randomUsername(), RandomDataUtils.randomPassword())
                .signInWithInvalidCredentials()
                .shouldHaveBadCredentialsError();
    }
}
