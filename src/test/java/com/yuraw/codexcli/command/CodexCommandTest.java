package com.yuraw.codexcli.command;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class CodexCommandTest {

    @Test
    void normalize_stripsAndReplacesLookalikes_whenCommandHasText() {
        String result = CodexCommand.normalize("  сodex -с model=o3 \t");

        assertThat(result).isEqualTo("codex -c model=o3");
    }

    @Test
    void normalize_stripsNoBreakSpaces_whenCommandIsPastedWithThem() {
        String result = CodexCommand.normalize(" codex resume --last ");

        assertThat(result).isEqualTo("codex resume --last");
    }

    @Test
    void normalize_keepsCommand_whenCommandIsOneChar() {
        String result = CodexCommand.normalize("x");

        assertThat(result).isEqualTo("x");
    }

    @ParameterizedTest
    @EmptySource
    @ValueSource(strings = {" \t ", " "})
    void normalize_returnsDefaultCommand_whenCommandIsBlank(String command) {
        String result = CodexCommand.normalize(command);

        assertThat(result).isEqualTo(CodexCommand.DEFAULT_COMMAND);
    }
}
