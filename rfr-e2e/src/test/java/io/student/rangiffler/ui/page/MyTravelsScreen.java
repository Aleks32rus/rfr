package io.student.rangiffler.ui.page;

import io.student.rangiffler.ui.component.PhotoCard;

/**
 * Определяет действия и проверки ленты путешествий.
 */
interface MyTravelsScreen {
    MyTravelsPage clickOnlyMyTravels();

    MyTravelsPage clickWithFriends();

    MyTravelsPage filterByCountry(String country);

    MyTravelsPage clickResetCountryFilter(String country);

    PhotoCard card(String description);

    MyTravelsPage checkThatCardCount(int count);

    MyTravelsPage checkThatDescriptions(String... descriptions);

    MyTravelsPage checkThatVisitedCountries(String text);

    MyTravelsPage checkThatCountryFilter(String country);

    MyTravelsPage checkThatNoCountryFilter(String country);
}
