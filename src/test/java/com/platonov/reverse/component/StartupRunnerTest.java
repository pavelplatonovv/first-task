
package com.platonov.reverse.component;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StartupRunnerTest {

    private final StartupRunner runner = new StartupRunner();

    // 1. Проверяем обычную строку с буквами и символами
    @Test
    void shouldReverseLettersInNormalString() {
        assertEquals(
                "t@eb eht av$J!123",
                runner.reverseLetters("J@va the be$t!123")
        );
    }

    // 2. Проверяем пустую строку
    @Test
    void shouldReturnEmptyString() {
        assertEquals("", runner.reverseLetters(""));
    }

    // 3. Проверяем одну букву
    @Test
    void shouldKeepSingleLetterUnchanged() {
        assertEquals("a", runner.reverseLetters("a"));
    }

    // 4. Проверяем строку без букв
    @Test
    void shouldKeepStringWithoutLettersUnchanged() {
        assertEquals("123 !@#", runner.reverseLetters("123 !@#"));
    }

    // 5. Проверяем разворот строки только из букв
    @Test
    void shouldReverseOnlyLetters() {
        assertEquals("dcba", runner.reverseLetters("abcd"));
    }

    // 6. Проверяем сохранение позиций специальных символов
    @Test
    void shouldKeepNonLettersInTheirPositions() {
        assertEquals("!b@a#", runner.reverseLetters("!a@b#"));
    }

    // 7. Проверяем сохранение регистра букв
    @Test
    void shouldPreserveLetterCase() {
        assertEquals("C-bA!", runner.reverseLetters("A-bC!"));
    }
}
