package com.yuraw.codexcli.launch.terminal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class WindowsTerminalLauncherTest {

    private static final Path PROJECT_DIR = Path.of("R&D (new) 100%");

    private final List<StartedProcess> startedProcesses = new ArrayList<>();
    private final WindowsTerminalLauncher launcher = new WindowsTerminalLauncher((commandLine, directory) -> {
        startedProcesses.add(new StartedProcess(commandLine, directory));
        return FakeProcess.finished(0, "");
    });

    @Test
    void launch_startsMaximizedWindowInProjectDir_whenMaximized() throws IOException {
        launcher.launch(null, PROJECT_DIR, "codex resume --last", true);

        List<String> expectedCommandLine = List.of(
                "cmd.exe", "/c", "start", "Codex CLI", "/max", "cmd.exe", "/k", "\"codex resume --last\"");
        assertThat(startedProcesses).containsExactly(new StartedProcess(expectedCommandLine, PROJECT_DIR));
    }

    @Test
    void launch_omitsMaximizeOption_whenNotMaximized() throws IOException {
        launcher.launch(null, PROJECT_DIR, "codex", false);

        List<String> expectedCommandLine = List.of(
                "cmd.exe", "/c", "start", "Codex CLI", "cmd.exe", "/k", "\"codex\"");
        assertThat(startedProcesses).containsExactly(new StartedProcess(expectedCommandLine, PROJECT_DIR));
    }

    @Test
    void launch_passesEscapedCommand_whenQuotedPromptHasAmpersand() throws IOException {
        launcher.launch(null, PROJECT_DIR, "codex \"a & b\"", false);

        assertThat(startedProcesses)
                .singleElement()
                .extracting(process -> process.commandLine().get(6))
                .isEqualTo("\"codex \"a ^& b\"\"");
    }

    @Test
    void launch_failsWithoutStartingProcess_whenProjectDirIsNetworkPath() {
        Path networkDir = Path.of("\\\\server\\share\\app");

        assertThatThrownBy(() -> launcher.launch(null, networkDir, "codex", true))
                .isInstanceOf(IOException.class)
                .hasMessageContaining(networkDir.toString());
        assertThat(startedProcesses).isEmpty();
    }

    // The wrapping quote opens the quoted state, so the command's own quotes
    // close it: characters inside them need '^', those outside do not.
    @ParameterizedTest
    @CsvSource(delimiter = '|', quoteCharacter = '`', textBlock = """
            codex                       | "codex"
            `codex "&|<>()^"`           | `"codex "^&^|^<^>^(^)^^""`
            codex a&b (c) ^d            | "codex a&b (c) ^d"
            codex "a & b" & "c & d"     | "codex "a ^& b" & "c ^& d""
            codex "100% готово!"        | "codex "100% готово!""
            "C:\\R&D (x)\\codex.exe" -h | ""C:\\R^&D ^(x^)\\codex.exe" -h"
            codex "a & b                | "codex "a ^& b"
            codex -C D:\\work\\         | "codex -C D:\\work\\"
            codex -C "D:\\my work\\"    | "codex -C "D:\\my work\\""
            """)
    void quoteForOuterCmd_escapesOnlyCharsOuterCmdSeesUnquoted(String command, String expected) {
        String result = WindowsTerminalLauncher.quoteForOuterCmd(command);

        assertThat(result).isEqualTo(expected);
    }

    private record StartedProcess(List<String> commandLine, Path directory) {
    }
}
