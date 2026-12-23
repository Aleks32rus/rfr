package io.student.rangiffler.test.people;

import com.microsoft.playwright.Page;
import io.student.rangiffler.data.TestUser;
import io.student.rangiffler.junit.annotation.User;
import io.student.rangiffler.junit.annotation.UiTest;
import io.student.rangiffler.junit.extension.BrowserTimeouts;
import io.student.rangiffler.page.LandingPage;
import io.student.rangiffler.page.PeoplePage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Проверяет состав, доступные кнопки и пустое состояние вкладки People.
 */
@UiTest
@DisplayName("Вкладка друзей")
final class FriendsTabTest implements BrowserTimeouts {
    @Test
    @DisplayName("Вкладка содержит только связанную запись текущего пользователя")
    void tabCannotIncludeAnotherUsersRelationships(Page page, @User(friends = 1) TestUser user,
                                                   @User(friends = 1) TestUser stranger) {
        new LandingPage(page).open().login().fillLoginForm(user.username(), user.password()).signIn();
        new PeoplePage(page).open().friends().shouldHavePeople(user.friends().getFirst().username());
    }

    @Test
    @DisplayName("Строка пользователя содержит предусмотренные кнопки")
    void rowCannotOmitExpectedActions(Page page, @User(friends = 1) TestUser user) {
        new LandingPage(page).open().login().fillLoginForm(user.username(), user.password()).signIn();
        new PeoplePage(page).open().friends()
                .shouldHaveActions(user.friends().getFirst().username(), "Remove");
    }

    @Test
    @DisplayName("Без связей отображается пустое состояние")
    void emptyTabCannotDisplayPeople(Page page, @User TestUser user) {
        new LandingPage(page).open().login().fillLoginForm(user.username(), user.password()).signIn();
        new PeoplePage(page).open().friends().shouldBeEmpty();
    }
}
