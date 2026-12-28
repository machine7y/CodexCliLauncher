# Tasks

## 1. Build and messages

- [x] 1.1 Add `settings.gradle.kts` and `build.gradle.kts` (IC 2023.3.6, `sinceBuild` 233, no `untilBuild`, Java 17, JUnit, AssertJ); verify that `./gradlew test` compiles and runs the tests
- [x] 1.2 Add `CodexCliBundle` with its properties file, and a test that messages with an ampersand and with a parameter resolve; verify with `./gradlew test`

## 2. Command

- [x] 2.1 Add `Whitespace`, `ShellSyntax` and `CyrillicHomoglyphNormalizer` with tests for quoting and escaping in both shell syntaxes; verify with `./gradlew test`
- [x] 2.2 Add `CodexCommand` (default `codex`, normalization) with tests for look-alikes, no-break spaces and blank input; verify with `./gradlew test`

## 3. Terminal launchers

- [x] 3.1 Add `TerminalLauncher`, `ProcessStarter` and `WindowsTerminalLauncher` with tests for the argument list (maximized on and off), the directory and the escaping; verify with `./gradlew test`
- [x] 3.2 Check the Windows escaping against the real `cmd.exe` without opening a window (temporary harness with `start /b` and a stub `codex.cmd`): special characters in the directory and in quoted and unquoted arguments, and a trailing backslash; verify that the stub gets the arguments as typed
- [x] 3.3 Add `MacTerminalLauncher` with tests for the script, full screen and failure reports; verify with `./gradlew test`
- [x] 3.4 Add `LinuxTerminal` and `LinuxTerminalLauncher` with tests for terminal choice, shell choice and argument lists; verify with `./gradlew test`

- [x] 3.5 Refuse a network path as the launch directory in `WindowsTerminalLauncher`, with a test that no process is started; verify with `./gradlew test`

## 4. Settings and launch

- [x] 4.1 Add the IDE-wide and per-project settings components; verify that they compile and are registered in `plugin.xml`
- [x] 4.2 Add `LaunchDirectoryResolver` with tests for flag off, flag on, unnormalized path and filesystem root; verify with `./gradlew test`
- [x] 4.3 Add `CodexCliLauncher` and `CodexCliErrorDialog`, which join the settings, directory, command and terminal and report failures; verify that they compile

## 5. Menu

- [x] 5.1 Add the five actions and the options dialog; verify that they compile
- [x] 5.2 Add `plugin.xml` with the description, services and the action group in the specified order; verify that `./gradlew buildPlugin` produces `build/distributions/codex-cli-launcher-1.0.0.zip` and that every class named in `plugin.xml` is in its jar
