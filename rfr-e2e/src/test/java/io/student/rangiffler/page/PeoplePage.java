package io.student.rangiffler.page;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;

import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Управляет вкладками пользователей, поиском и действиями со связями.
 */
public final class PeoplePage implements PeopleScreen {
    private final Page page;
    private final PeopleTable table;
    private final Locator tabs;
    private final String query;

    public PeoplePage(Page page) {
        this(page, "GetFriends");
    }

    public PeoplePage(Page page, String query) {
        this.page = page;
        this.table = new PeopleTable(page, page.getByRole(AriaRole.MAIN).getByRole(AriaRole.TABPANEL));
        this.tabs = page.getByRole(AriaRole.MAIN)
                .getByRole(AriaRole.TABLIST, new Locator.GetByRoleOptions().setName("People tabs").setExact(true));
        this.query = query;
    }

    @Override
    @Step("Открыть страницу пользователей через меню")
    public PeoplePage open() {
        page.waitForResponse(response -> operation(response, "GetFriends"),
                () -> page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("People").setExact(true))
                        .click()).finished();
        return new PeoplePage(page);
    }

    @Override
    @Step("Открыть вкладку друзей")
    public PeoplePage friends() {
        return selectTab("Friends", "GetFriends");
    }

    @Override
    @Step("Открыть вкладку всех пользователей")
    public PeoplePage allPeople() {
        return selectTab("All People", "GetPeople");
    }

    @Override
    @Step("Открыть вкладку входящих приглашений")
    public PeoplePage incomeInvitations() {
        return selectTab("Income invitations", "GetInvitations");
    }

    @Override
    @Step("Открыть вкладку исходящих приглашений")
    public PeoplePage outcomeInvitations() {
        return selectTab("Outcome invitations", "GetOutcomeInvitations");
    }

    @Override
    @Step("Заполнить поиск пользователя: {username}")
    public PeoplePage fillSearch(String username) {
        table.fillSearch(username);
        return this;
    }

    @Override
    @Step("Выполнить поиск пользователей")
    public PeoplePage submitSearch() {
        page.waitForResponse(response -> operation(response, query), table::submitSearch).finished();
        return this;
    }

    @Override
    @Step("Отправить приглашение пользователю: {username}")
    public PeoplePage sendInvitation(String username) {
        page.waitForResponse(response -> operation(response, "FriendshipAction"),
                table.row(username)::sendInvitation).finished();
        return this;
    }

    @Override
    @Step("Принять приглашение пользователя: {username}")
    public PeoplePage acceptInvitation(String username) {
        page.waitForResponse(response -> operation(response, "FriendshipAction"),
                table.row(username)::acceptInvitation).finished();
        return this;
    }

    @Override
    @Step("Выйти из аккаунта")
    public LandingPage logout() {
        page.getByRole(AriaRole.BANNER).getByRole(AriaRole.BUTTON,
                new Locator.GetByRoleOptions().setName("Logout").setExact(true)).click();
        return new LandingPage(page);
    }

    @Override
    @Step("Проверить количество друзей: {count}")
    public PeoplePage shouldHaveFriends(int count) {
        table.shouldHaveFriends(count);
        return this;
    }

    @Override
    @Step("Проверить количество входящих приглашений: {count}")
    public PeoplePage shouldHaveIncomeInvitations(int count) {
        table.shouldHaveIncomeInvitations(count);
        return this;
    }

    @Override
    @Step("Проверить исходящее приглашение пользователю: {username}")
    public PeoplePage shouldHaveOutgoingInvitation(String username) {
        table.row(username).shouldHaveOutgoingInvitation();
        return this;
    }

    @Override
    @Step("Проверить дружбу с пользователем: {username}")
    public PeoplePage shouldHaveFriend(String username) {
        table.row(username).shouldHaveFriend();
        return this;
    }

    @Override
    @Step("Проверить точный состав пользователей вкладки: {usernames}")
    public PeoplePage shouldHavePeople(String... usernames) {
        table.shouldHavePeople(usernames);
        return this;
    }

    @Override
    @Step("Проверить кнопки строки пользователя {username}: {actions}")
    public PeoplePage shouldHaveActions(String username, String... actions) {
        table.row(username).shouldHaveActions(actions);
        return this;
    }

    @Override
    @Step("Проверить ожидание принятия приглашения пользователем: {username}")
    public PeoplePage shouldHaveWaitingInvitation(String username) {
        table.row(username).shouldHaveWaitingInvitation();
        return this;
    }

    @Override
    @Step("Проверить пустое состояние вкладки пользователей")
    public PeoplePage shouldBeEmpty() {
        table.shouldBeEmpty();
        return this;
    }

    private PeoplePage selectTab(String name, String operation) {
        Locator tab = tabs.getByRole(AriaRole.TAB, new Locator.GetByRoleOptions().setName(name).setExact(true));
        if (!"true".equals(tab.getAttribute("aria-selected"))) {
            page.waitForResponse(response -> operation(response, operation), tab::click).finished();
        }
        return new PeoplePage(page, operation);
    }

    private boolean operation(Response response, String operation) {
        return response.request().method().equals("POST") && response.url().endsWith("/graphql")
                && Pattern.compile("\"operationName\"\\s*:\\s*\"" + Pattern.quote(operation) + "\"")
                .matcher(Optional.ofNullable(response.request().postData()).orElse("")).find();
    }
}
