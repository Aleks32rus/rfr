package io.student.rangiffler.test;

import com.microsoft.playwright.Page;
import io.student.rangiffler.data.TestUser;
import io.student.rangiffler.junit.annotation.UiTest;
import io.student.rangiffler.junit.annotation.User;
import io.student.rangiffler.junit.extension.BrowserTimeouts;
import io.student.rangiffler.page.LandingPage;
import io.student.rangiffler.ui.page.MyTravelsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Проверяет режимы ленты, фильтр страны и действия отдельных карточек.
 */
@UiTest
@DisplayName("Лента путешествий")
final class MyTravelsPageTest implements BrowserTimeouts {

    @Test
    @DisplayName("Режим с друзьями показывает семь карточек")
    void feedCannotOmitFriendsPhotos(Page page, @User TestUser user) {
        travels(page, user).clickWithFriends().checkThatCardCount(7);
    }

    @Test
    @DisplayName("Счётчик показывает четыре посещённые страны")
    void visitedCountriesCannotOmitOwnCountries(Page page, @User TestUser user) {
        travels(page, user).checkThatVisitedCountries("4 countries visited");
    }

    @Test
    @DisplayName("Выбранная в списке страна отображается в фильтре")
    void countrySelectionCannotOmitFilter(Page page, @User TestUser user) {
        travels(page, user).filterByCountry("France").checkThatCountryFilter("France");
    }

    @Test
    @DisplayName("После сброса фильтр страны исчезает")
    void resetCannotKeepCountryFilter(Page page, @User TestUser user) {
        travels(page, user).filterByCountry("France")
                .clickResetCountryFilter("France").checkThatNoCountryFilter("France");
    }

    @Test
    @DisplayName("У своей фотографии есть меню действий владельца")
    void ownCardCannotOmitActions(Page page, @User TestUser user) {
        travels(page, user).card("Париж!").checkThatOwnerMenuVisible();
    }

    @Test
    @DisplayName("У фотографии друга отсутствует меню действий владельца")
    void friendsCardCannotExposeOwnerActions(Page page, @User TestUser user) {
        travels(page, user).clickWithFriends().card("Старая Прага завораживает!").checkThatOwnerMenuAbsent();
    }

    @Test
    @DisplayName("Карточка Парижа показывает два лайка")
    void cardCannotShowAnotherPhotosLikes(Page page, @User TestUser user) {
        travels(page, user).clickWithFriends().card("Париж!").checkThatLikes("2 likes");
    }

    private MyTravelsPage travels(Page page, TestUser user) {
        return new LandingPage(page).open().login()
                .fillLoginForm(user.username(), user.password()).signIn().clickMyMap();
    }
}
