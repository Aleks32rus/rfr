package io.student.rangiffler.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Представляет действия и состояние отношений в строке пользователя.
 */
public final class PeopleRow {
    private final Locator row;

    PeopleRow(Locator row) {
        this.row = row;
    }

    void sendInvitation() {
        button("Add").click();
    }

    void acceptInvitation() {
        button("Accept").click();
    }

    void shouldHaveOutgoingInvitation() {
        assertThat(button("Cancel")).isVisible();
    }

    void shouldHaveFriend() {
        assertThat(button("Remove")).isVisible();
    }

    void shouldHaveActions(String... actions) {
        assertThat(row.getByRole(AriaRole.BUTTON)).hasText(actions);
    }

    void shouldHaveWaitingInvitation() {
        assertThat(row.getByText("Waiting...", new Locator.GetByTextOptions().setExact(true))).isVisible();
    }

    private Locator button(String action) {
        return row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName(action).setExact(true));
    }
}
