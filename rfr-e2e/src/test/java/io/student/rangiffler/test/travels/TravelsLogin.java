package io.student.rangiffler.test.travels;

import com.microsoft.playwright.Page;
import io.student.rangiffler.data.TestUser;
import io.student.rangiffler.page.LandingPage;
import io.student.rangiffler.ui.page.MyTravelsPage;

/**
 * Открывает страницу путешествий после входа подготовленного пользователя.
 */
final class TravelsLogin {
    private TravelsLogin() {
    }

    static MyTravelsPage open(Page page, TestUser user) {
        return new LandingPage(page).open().login()
                .fillLoginForm(user.username(), user.password()).signIn().clickMyMap();
    }
}
