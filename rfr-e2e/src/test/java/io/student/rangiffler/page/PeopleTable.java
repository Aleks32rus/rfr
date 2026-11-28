package io.student.rangiffler.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * Представляет список пользователей активной вкладки и поиск по нему.
 */
public final class PeopleTable {
    private final Page page;
    private final Locator root;
    private final Locator rows;

    PeopleTable(Page page, Locator root) {
        this.page = page;
        this.root = root;
        this.rows = root.getByRole(AriaRole.TABLE).locator("tbody").getByRole(AriaRole.ROW);
    }

    void fillSearch(String username) {
        root.getByRole(AriaRole.TEXTBOX, new Locator.GetByRoleOptions().setName("search people").setExact(true))
                .fill(username);
    }

    void submitSearch() {
        root.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("search").setExact(true))
                .click();
    }

    PeopleRow row(String username) {
        return new PeopleRow(rows.filter(new Locator.FilterOptions().setHas(
                page.getByRole(AriaRole.CELL, new Page.GetByRoleOptions().setName(username).setExact(true))
                        .and(page.locator("td:nth-child(2)"))
        )));
    }

    void shouldHaveFriends(int count) {
        shouldHaveRows("Remove", count);
    }

    void shouldHaveIncomeInvitations(int count) {
        shouldHaveRows("Accept", count);
    }

    void shouldHavePeople(String... usernames) {
        assertThat(rows.locator("td:nth-child(2)")).hasText(usernames);
    }

    void shouldBeEmpty() {
        assertThat(root.getByRole(AriaRole.ALERT).or(root.getByText("There are no users yet",
                new Locator.GetByTextOptions().setExact(true)))).hasText(new String[]{"There are no users yet"});
    }

    private void shouldHaveRows(String action, int count) {
        assertThat(rows.filter(new Locator.FilterOptions().setHas(
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(action).setExact(true))
        ))).hasCount(count);
    }
}
