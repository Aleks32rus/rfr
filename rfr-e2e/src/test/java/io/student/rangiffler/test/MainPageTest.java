package io.student.rangiffler.test;

import com.microsoft.playwright.Page;
import io.student.rangiffler.data.TestUser;
import io.student.rangiffler.junit.annotation.User;
import io.student.rangiffler.junit.annotation.UiTest;
import io.student.rangiffler.junit.extension.BrowserTimeouts;
import io.student.rangiffler.page.LandingPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@UiTest
@DisplayName("Главная страница")
public class MainPageTest implements BrowserTimeouts {

    @Test
    @DisplayName("После входа отображаются основные элементы главной страницы")
    void mainElementsAreVisible(Page page, @User TestUser user) {
        new LandingPage(page)
                .open()
                .login()
                .fillLoginForm(user.username(), user.password())
                .signIn()
                .shouldHaveHeader()
                .shouldHaveNavigation()
                .shouldHaveTravelsMap()
                .shouldHaveTravelsFilters()
                .shouldHavePhotosSection();
    }
}
