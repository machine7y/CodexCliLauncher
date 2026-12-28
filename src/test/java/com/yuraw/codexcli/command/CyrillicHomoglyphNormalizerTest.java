package com.yuraw.codexcli.command;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EnumSource;

class CyrillicHomoglyphNormalizerTest {

    @ParameterizedTest
    @EnumSource(ShellSyntax.class)
    void normalize_replacesLookalikes_whenWordsTurnFullyLatin(ShellSyntax syntax) {
        String result = CyrillicHomoglyphNormalizer.normalize("сodex --mоdel o3 -с model=o3", syntax);

        assertThat(result).isEqualTo("codex --model o3 -c model=o3");
    }

    @ParameterizedTest
    @EnumSource(ShellSyntax.class)
    void normalize_keepsQuotedText_whenTextIsInDoubleQuotes(ShellSyntax syntax) {
        String result = CyrillicHomoglyphNormalizer.normalize("codex \"добавь флаг -с в скрипт\" -с model=o3", syntax);

        assertThat(result).isEqualTo("codex \"добавь флаг -с в скрипт\" -c model=o3");
    }

    @ParameterizedTest
    @EnumSource(ShellSyntax.class)
    void normalize_keepsQuotedPart_whenQuoteStartsMidWord(ShellSyntax syntax) {
        String result = CyrillicHomoglyphNormalizer.normalize(
                "codex --config=developer_instructions=\"текст -с\" -с model=o3", syntax);

        assertThat(result).isEqualTo("codex --config=developer_instructions=\"текст -с\" -c model=o3");
    }

    @ParameterizedTest
    @EnumSource(ShellSyntax.class)
    void normalize_keepsWord_whenWordHasCyrillicWithoutLatinTwin(ShellSyntax syntax) {
        String result = CyrillicHomoglyphNormalizer.normalize("codex привет -с model=o3", syntax);

        assertThat(result).isEqualTo("codex привет -c model=o3");
    }

    @ParameterizedTest
    @EnumSource(ShellSyntax.class)
    void normalize_keepsRestOfLine_whenQuoteIsUnclosed(ShellSyntax syntax) {
        String result = CyrillicHomoglyphNormalizer.normalize("codex exec \"не закрыта -с model=o3", syntax);

        assertThat(result).isEqualTo("codex exec \"не закрыта -с model=o3");
    }

    // Known and accepted limitation: a real Cyrillic word made only of look-alikes.
    @ParameterizedTest
    @EnumSource(ShellSyntax.class)
    void normalize_turnsWordLatin_whenWordIsOnlyLookalikes(ShellSyntax syntax) {
        String result = CyrillicHomoglyphNormalizer.normalize("codex оса", syntax);

        assertThat(result).isEqualTo("codex oca");
    }

    @ParameterizedTest
    @EnumSource(ShellSyntax.class)
    void normalize_splitsWords_whenSeparatorIsNoBreakSpace(ShellSyntax syntax) {
        String result = CyrillicHomoglyphNormalizer.normalize("привет -с", syntax);

        assertThat(result).isEqualTo("привет -c");
    }

    @Test
    void normalize_keepsSingleQuotedText_whenSyntaxIsPosix() {
        String result = CyrillicHomoglyphNormalizer.normalize("codex 'сухое' -с model=o3", ShellSyntax.POSIX);

        assertThat(result).isEqualTo("codex 'сухое' -c model=o3");
    }

    // In cmd "'" is an ordinary character, so the word is 'сухое' with apostrophes.
    @Test
    void normalize_treatsSingleQuoteAsWordChar_whenSyntaxIsCmd() {
        String result = CyrillicHomoglyphNormalizer.normalize("codex 'сухое' -с model=o3", ShellSyntax.CMD);

        assertThat(result).isEqualTo("codex 'cyxoe' -c model=o3");
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', quoteCharacter = '`', textBlock = """
            POSIX | codex \\"x -с model=o3 | codex \\"x -c model=o3
            CMD   | codex ^"x -с model=o3  | codex ^"x -c model=o3
            """)
    void normalize_doesNotOpenQuote_whenQuoteIsEscapedOutsideQuotes(
            ShellSyntax syntax, String input, String expected) {
        String result = CyrillicHomoglyphNormalizer.normalize(input, syntax);

        assertThat(result).isEqualTo(expected);
    }

    @Test
    void normalize_doesNotCloseQuote_whenPosixQuoteIsEscapedInDoubleQuotes() {
        String result = CyrillicHomoglyphNormalizer.normalize("codex \"a \\\" -с\" -с model=o3", ShellSyntax.POSIX);

        assertThat(result).isEqualTo("codex \"a \\\" -с\" -c model=o3");
    }

    @Test
    void normalize_closesQuote_whenPosixBackslashIsInSingleQuotes() {
        String result = CyrillicHomoglyphNormalizer.normalize("codex 'a\\' -с model=o3", ShellSyntax.POSIX);

        assertThat(result).isEqualTo("codex 'a\\' -c model=o3");
    }

    @Test
    void normalize_closesQuote_whenCmdCaretIsInDoubleQuotes() {
        String result = CyrillicHomoglyphNormalizer.normalize("codex \"a^\" -с model=o3", ShellSyntax.CMD);

        assertThat(result).isEqualTo("codex \"a^\" -c model=o3");
    }

    @Test
    void normalize_closesQuote_whenBackslashIsInCmdDoubleQuotes() {
        String result = CyrillicHomoglyphNormalizer.normalize("codex \"a\\\" -с model=o3", ShellSyntax.CMD);

        assertThat(result).isEqualTo("codex \"a\\\" -c model=o3");
    }

    @ParameterizedTest
    @CsvSource(delimiter = '|', quoteCharacter = '`', textBlock = """
            POSIX | -с\\ | -c\\
            CMD   | -с^  | -c^
            """)
    void normalize_keepsEscapeAsPlainChar_whenEscapeIsLastChar(ShellSyntax syntax, String input, String expected) {
        String result = CyrillicHomoglyphNormalizer.normalize(input, syntax);

        assertThat(result).isEqualTo(expected);
    }

    @ParameterizedTest
    @EnumSource(ShellSyntax.class)
    void normalize_returnsSameText_whenTextIsAlreadyNormalized(ShellSyntax syntax) {
        String once = CyrillicHomoglyphNormalizer.normalize("сodex \"привет -с\" привет --mоdel оса 'x -с", syntax);

        String twice = CyrillicHomoglyphNormalizer.normalize(once, syntax);

        assertThat(twice).isEqualTo(once);
    }
}
