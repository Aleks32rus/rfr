package io.student.rangiffler.test.travels;

import com.microsoft.playwright.Page;
import io.student.rangiffler.data.MockPhoto;
import io.student.rangiffler.data.TestUser;
import io.student.rangiffler.junit.annotation.UiTest;
import io.student.rangiffler.junit.annotation.User;
import io.student.rangiffler.junit.extension.BrowserTimeouts;
import io.student.rangiffler.ui.page.MyTravelsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static io.student.rangiffler.data.MockPhoto.AMSTERDAM;
import static io.student.rangiffler.data.MockPhoto.PARIS;
import static io.student.rangiffler.data.MockPhoto.PRAGUE;

/**
 * Проверяет отображение путешествий на mock-ленте.
 */
@UiTest
@DisplayName("Мои путешествия на mock-ленте")
final class MyTravelsMockTest implements BrowserTimeouts {

    @Test
    @DisplayName("После входа на mock-ленте видны четыре свои фотографии и счётчик своих стран")
    void onlyMyTravelsShowsOwnPhotos(Page page, @User TestUser user) {
        TravelsLogin.open(page, user).checkThatCardCount(4)
                .checkThatDescriptions(Arrays.stream(MockPhoto.values()).filter(MockPhoto::own)
                        .map(MockPhoto::description).toArray(String[]::new))
                .checkThatVisitedCountries("4 countries visited");
    }

    @Test
    @DisplayName("Режим с друзьями показывает семь фотографий и счётчик всех стран на mock-ленте")
    void withFriendsAddsFriendsPhotos(Page page, @User TestUser user) {
        TravelsLogin.open(page, user).clickWithFriends()
                .checkThatCardCount(7)
                .checkThatDescriptions(Arrays.stream(MockPhoto.values()).map(MockPhoto::description).toArray(String[]::new))
                .checkThatVisitedCountries("7 countries visited");
    }

    @Test
    @DisplayName("Возврат к своим путешествиям скрывает фотографии друзей на mock-ленте")
    void onlyMyTravelsHidesFriendsPhotosAgain(Page page, @User TestUser user) {
        MyTravelsPage travels = TravelsLogin.open(page, user).clickWithFriends();
        travels.checkThatCardCount(7);
        travels.clickOnlyMyTravels().checkThatCardCount(4);
    }

    @Test
    @DisplayName("Фильтр страны показывает чип и одну фотографию, а сброс возвращает четыре на mock-ленте")
    void countryFilterNarrowsFeedUntilReset(Page page, @User TestUser user) {
        MyTravelsPage travels = TravelsLogin.open(page, user).filterByCountry(AMSTERDAM.country());
        travels.checkThatCountryFilter(AMSTERDAM.country()).checkThatCardCount(1);
        travels.clickResetCountryFilter(AMSTERDAM.country())
                .checkThatNoCountryFilter(AMSTERDAM.country()).checkThatCardCount(4);
    }

    @Test
    @DisplayName("Меню действий на mock-ленте есть только у своей фотографии")
    void ownerMenuOnlyOnOwnPhotos(Page page, @User TestUser user) {
        MyTravelsPage travels = TravelsLogin.open(page, user).clickWithFriends();
        travels.card(AMSTERDAM.description()).checkThatOwnerMenuVisible();
        travels.card(PRAGUE.description()).checkThatOwnerMenuAbsent();
    }

    @Test
    @DisplayName("Карточка на mock-ленте показывает число лайков из мока")
    void cardShowsMockLikes(Page page, @User TestUser user) {
        TravelsLogin.open(page, user).clickWithFriends()
                .card(PARIS.description()).checkThatLikes(PARIS.likes() + " likes");
    }
}
