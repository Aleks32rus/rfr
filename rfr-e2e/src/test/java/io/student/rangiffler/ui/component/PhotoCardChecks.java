package io.student.rangiffler.ui.component;

/**
 * Определяет проверки действий владельца и счётчика лайков фотографии.
 */
interface PhotoCardChecks {
    PhotoCard checkThatOwnerMenuVisible();

    PhotoCard checkThatOwnerMenuAbsent();

    PhotoCard checkThatLikes(String likes);
}
