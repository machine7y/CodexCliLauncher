# Design

## Context

See proposal.md for motivation. The repository has only the Gradle wrapper, so the build and all code are new. Only Windows can be tried by the maintainer; macOS and Linux behavior has to be covered by unit tests that start no real process.

## Goals / Non-Goals

**Goals:**
- One plugin build for IntelliJ IDEA, Android Studio and other IntelliJ-based IDEs from 2023.3 on.
- Command lines for every OS are unit-tested without starting a process.

**Non-Goals:**
- A settings page: both settings are check boxes in the dropdown.
- Checking that `codex` is installed: the shell's own message in the open window is enough.

## Decisions

- **Compile against IntelliJ IDEA Community 2023.3.6, Java 17, `sinceBuild` 233, no `untilBuild`.** Android Studio is built on the same platform, and the plugin uses only `com.intellij.modules.platform`. Alternative: an upper bound; rejected because every IDE release would then need a plugin release.
- **A separate terminal window, started by an OS-specific `TerminalLauncher`.** The IDE's terminal is a separate plugin with an API that changes between versions.
- **`ProcessStarter` seam in all three launchers.** Tests pass a fake and check the exact argument list and directory.
- **Windows: `cmd.exe /c start "Codex CLI" [/max] cmd.exe /k <arg>`, with the directory inherited from the process.** The line is parsed by the outer `cmd.exe` first, where each `"` toggles the quoted state, so a `&` in a path or a quoted prompt can end up unquoted and split the command. Therefore:
  - There is no `cd /d "<dir>" && ...`. The working directory is set on the process and inherited, so the path is never parsed. Alternative: escaping the path too; rejected as needless.
  - `<arg>` is always wrapped in quotes by the launcher, so the outer parser always starts the command inside quotes. While the command's own quotes put the parser outside, `& | < > ( ) ^` get a `^`, which the outer `cmd.exe` removes. Alternative: leave quoting to `ProcessBuilder`; rejected because it depends on the argument's contents.
  - The window title has a space so that `ProcessBuilder` quotes it; `start` takes an unquoted first argument for the program.
- **macOS: `osascript` driving Terminal.app.** It returns at once, so the plugin waits for it on a pooled thread and reports failures such as a denied Automation permission. Full screen is requested in a `try` block because it needs a separate permission.
- **Linux: a table of terminals, run through `$SHELL -i -c`.** The interactive shell picks up `PATH` entries from `~/.bashrc` or `~/.zshrc`, where `codex` is often made available; `exec $SHELL` keeps the window open.
- **Normalize the command in one place, `CodexCommand`.** The dialog and the launcher both use it, so the saved and launched commands match. The look-alike correction follows the quoting rules of the shell in use (`ShellSyntax`).
- **Resolve the launch directory in a pure class** from the absolute normalized path. A missing parent is an error; falling back to the project folder would contradict the check box.
- **Two settings components:** IDE-wide for the maximized window, which is a user's preference, and per project for the command and the parent-folder flag, which depend on the project. Both use `codexCliLauncher.xml` in their own scope.

## Risks / Trade-offs

- [macOS and Linux launches are not tried on real systems] → Argument lists are unit-tested, and the plugin description says these systems are untested.
- [Windows: `cmd.exe` does not support a UNC path as the current directory and falls back to the Windows folder, so for a project opened from `\\server\share` Codex CLI would work in the wrong folder] → The launcher refuses such a path with an error that suggests mapping the share to a drive letter.
- [Windows: `%NAME%` in a command is expanded by `cmd.exe` when the variable exists] → Same as typing the command in a `cmd.exe` window.
- [A Cyrillic word made only of look-alike letters is turned Latin when unquoted] → Accepted; such words are rare, and quoting keeps them.
- [With "Run in Parent Folder" on, Codex CLI works one level above the project] → Off by default and stated in the plugin description.
