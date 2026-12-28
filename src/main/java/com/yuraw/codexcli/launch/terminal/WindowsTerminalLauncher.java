package com.yuraw.codexcli.launch.terminal;

import com.intellij.openapi.project.Project;
import com.yuraw.codexcli.CodexCliBundle;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

// The outer cmd.exe runs `start`, which opens a new window with an inner
// cmd.exe that runs the command. The window inherits the working directory of
// the process, so the path never has to be parsed by cmd.exe.
final class WindowsTerminalLauncher implements TerminalLauncher {

    // Must contain a space: ProcessBuilder then quotes it, and `start` takes
    // an unquoted first argument for the program to run.
    private static final String WINDOW_TITLE = "Codex CLI";

    private static final String UNC_PREFIX = "\\\\";

    private static final String CMD_SPECIAL_CHARS = "&|<>()^";

    private final ProcessStarter processStarter;

    WindowsTerminalLauncher() {
        this(WindowsTerminalLauncher::startProcess);
    }

    WindowsTerminalLauncher(ProcessStarter processStarter) {
        this.processStarter = processStarter;
    }

    @Override
    public void launch(Project project, Path projectDir, String command, boolean maximized) throws IOException {
        // cmd.exe can't use a network path as its working directory: it silently
        // falls back to the Windows folder, and Codex CLI would work there.
        if (projectDir.toString().startsWith(UNC_PREFIX)) {
            throw new IOException(CodexCliBundle.message("launch.error.windows.networkPath", projectDir));
        }

        List<String> commandLine = new ArrayList<>(List.of("cmd.exe", "/c", "start", WINDOW_TITLE));
        if (maximized) {
            commandLine.add("/max");
        }
        commandLine.addAll(List.of("cmd.exe", "/k", quoteForOuterCmd(command)));
        processStarter.start(commandLine, projectDir);
    }

    // Wraps the command in quotes, so the outer cmd.exe always starts it in the
    // quoted state. Each quote in the command toggles that state; special
    // characters that end up outside quotes get a '^', which the outer cmd.exe
    // removes, so the inner one receives the command as typed.
    static String quoteForOuterCmd(String command) {
        StringBuilder result = new StringBuilder(command.length() + 2).append('"');
        boolean inQuotes = true;
        for (char ch : command.toCharArray()) {
            if (ch == '"') {
                inQuotes = !inQuotes;
            } else if (!inQuotes && CMD_SPECIAL_CHARS.indexOf(ch) >= 0) {
                result.append('^');
            }
            result.append(ch);
        }
        return result.append('"').toString();
    }

    private static Process startProcess(List<String> commandLine, Path directory) throws IOException {
        return new ProcessBuilder(commandLine).directory(directory.toFile()).start();
    }
}
