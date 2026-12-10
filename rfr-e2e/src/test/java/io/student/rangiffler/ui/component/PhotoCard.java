package io.student.rangiffler.ui.component;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Представляет действия и счётчик лайков одной карточки фотографии.
 */
public final class PhotoCard implements PhotoCardChecks {
    private final Locator card;
    private final String description;

    public PhotoCard(Locator card, String description) {
        this.card = card;
        this.description = description;
    }

    @Override
    @Step("Проверить меню владельца карточки «{this}»")
    public PhotoCard checkThatOwnerMenuVisible() {
        assertThat(button("Photo actions")).isVisible();
        return this;
    }

    @Override
    @Step("Проверить, что меню владельца карточки «{this}» отсутствует")
    public PhotoCard checkThatOwnerMenuAbsent() {
        assertThat(card).isVisible();
        assertThat(button("Photo actions")).hasCount(0);
        return this;
    }

    @Override
    @Step("Проверить счётчик лайков карточки «{this}»: {likes}")
    public PhotoCard checkThatLikes(String likes) {
        assertThat(card.getByText(likes, new Locator.GetByTextOptions().setExact(true))
                .and(card.locator(":not(.photo-card__content)"))).isVisible();
        return this;
    }

    @Override
    public String toString() {
        return description;
    }

    private Locator button(String name) {
        return card.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(name).setExact(true));
    }
}
