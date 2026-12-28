package io.student.rangiffler.ui.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import io.student.rangiffler.config.TestConfig;
import io.student.rangiffler.ui.component.PhotoCard;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Представляет режимы, фильтр страны и карточки ленты путешествий.
 */
public final class MyTravelsPage implements MyTravelsScreen {
    public static String URL = TestConfig.FRONT_URL + "/my-travels";

    private final Page page;
    private final Locator main;
    private final Locator cards;

    public MyTravelsPage(Page page) {
        this.page = page;
        this.main = page.getByRole(AriaRole.MAIN);
        this.cards = main.getByRole(AriaRole.ARTICLE);
    }

    @Override
    @Step("Показать только мои путешествия")
    public MyTravelsPage clickOnlyMyTravels() {
        button(main, "Only my travels").click();
        return this;
    }

    @Override
    @Step("Показать путешествия с друзьями")
    public MyTravelsPage clickWithFriends() {
        button(main, "With friends").click();
        return this;
    }

    @Override
    @Step("Выбрать страну {country} в списке посещённых стран")
    public MyTravelsPage filterByCountry(String country) {
        main.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions()
                .setName(Pattern.compile("^\\d+ (?:country|countries) visited$"))).click();
        page.getByRole(AriaRole.TOOLTIP)
                .getByText(country, new Locator.GetByTextOptions().setExact(true)).click();
        return this;
    }

    @Override
    @Step("Сбросить фильтр страны {country}")
    public MyTravelsPage clickResetCountryFilter(String country) {
        button(countryFilter(country), "Reset country filter").click();
        return this;
    }

    @Override
    @Step("Найти карточку фотографии с описанием {description}")
    public PhotoCard card(String description) {
        return new PhotoCard(cards.filter(new Locator.FilterOptions().setHas(
                page.getByText(description, new Page.GetByTextOptions().setExact(true))
                        .and(page.locator(".photo-card__content"))
        )), description);
    }

    @Override
    @Step("Проверить число карточек фотографий: {count}")
    public MyTravelsPage checkThatCardCount(int count) {
        assertThat(cards).hasCount(count);
        return this;
    }

    @Override
    @Step("Проверить описания фотографий в ленте: {descriptions}")
    public MyTravelsPage checkThatDescriptions(String... descriptions) {
        assertThat(cards.locator(".photo-card__content")).hasText(descriptions);
        return this;
    }

    @Override
    @Step("Проверить счётчик посещённых стран: {text}")
    public MyTravelsPage checkThatVisitedCountries(String text) {
        assertThat(button(main, text)).hasText(text);
        return this;
    }

    @Override
    @Step("Проверить, что отображается фильтр страны {country}")
    public MyTravelsPage checkThatCountryFilter(String country) {
        assertThat(countryFilter(country)).isVisible();
        return this;
    }

    @Override
    @Step("Проверить, что фильтр страны {country} отсутствует")
    public MyTravelsPage checkThatNoCountryFilter(String country) {
        assertThat(countryFilter(country)).hasCount(0);
        return this;
    }

    private Locator countryFilter(String country) {
        return button(main, "Country filter: " + country);
    }

    private Locator button(Locator root, String name) {
        return root.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(name).setExact(true));
    }
}
