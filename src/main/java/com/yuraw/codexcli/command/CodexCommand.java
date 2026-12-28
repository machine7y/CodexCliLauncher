package com.yuraw.codexcli.command;

// The Codex CLI command line: the default one and how typed text is
// turned into the command line to run.
public final class CodexCommand {

    public static final String DEFAULT_COMMAND = "codex";

    private CodexCommand() {
    }

    // The single place that turns typed text into the command line to run, so
    // the command the dialog saves and the one launched always match.
    public static String normalize(String command) {
        String normalized = CyrillicHomoglyphNormalizer.normalize(Whitespace.strip(command));
        return normalized.isEmpty() ? DEFAULT_COMMAND : normalized;
    }
}
