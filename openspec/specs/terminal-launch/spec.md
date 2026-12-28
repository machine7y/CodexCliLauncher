# terminal-launch Specification

## Purpose

Defines how the user launches Codex CLI from the IDE: the dropdown button, the command line that is run, the terminal window it runs in on each operating system, and how failures are reported.

## Requirements

### Requirement: Dropdown button
The plugin SHALL add a "Codex CLI" button as the first item of the Project view toolbar. It MUST open a dropdown with, in this order: "Run Codex CLI", "Run with Options...", a separator, "Create .codex", a separator, "Open Terminal Maximized", "Run in Parent Folder".

#### Scenario: Opening the dropdown
- **WHEN** the user clicks the "Codex CLI" button in the Project view toolbar
- **THEN** the dropdown shows the items in the specified order

### Requirement: Run Codex CLI
"Run Codex CLI" SHALL launch `codex` without arguments in a separate terminal window, regardless of the command saved by "Run with Options...".

#### Scenario: Plain run
- **WHEN** the saved command is `codex resume --last` and the user clicks "Run Codex CLI"
- **THEN** a terminal window opens and runs `codex`

### Requirement: Run with Options
"Run with Options..." SHALL show a dialog titled "Run Codex CLI" with an editable command line, initially `codex`. Confirming with "Run" MUST launch that command in a separate terminal window.

#### Scenario: Continuing the latest session
- **WHEN** the user enters `codex resume --last` and presses "Run"
- **THEN** a terminal window opens and runs `codex resume --last`

#### Scenario: Cancelling
- **WHEN** the user changes the command and cancels the dialog
- **THEN** no terminal is opened and the saved command is unchanged

### Requirement: Command is saved per project
The plugin SHALL save the confirmed command separately for each project and MUST preserve it across IDE restarts.

#### Scenario: Reopening the dialog
- **WHEN** the user runs `codex resume` from the dialog and opens the dialog again in the same project
- **THEN** the dialog shows `codex resume`

#### Scenario: Another project
- **WHEN** a command was saved in project A and the user opens the dialog in project B where none was saved
- **THEN** the dialog shows `codex`

### Requirement: Whitespace and blank commands
The plugin SHALL remove leading and trailing whitespace, including no-break spaces, from the command. A blank command MUST be replaced with `codex`.

#### Scenario: Pasted command
- **WHEN** the entered command is surrounded by no-break spaces
- **THEN** the command is saved and run without them

#### Scenario: Blank command
- **WHEN** the entered command has only whitespace
- **THEN** `codex` is saved and run

### Requirement: Look-alike Cyrillic letters
The plugin SHALL replace Cyrillic letters that look like Latin ones in every unquoted word that becomes free of Cyrillic letters by it. Quoted text and all other words MUST be kept as typed. Quotes and escapes are recognized by the rules of the shell that runs the command.

#### Scenario: Flag typed on a Russian layout
- **WHEN** the command is `codex -с model=o3` with a Cyrillic `с`
- **THEN** `codex -c model=o3` with a Latin `c` is saved and run

#### Scenario: Russian prompt in quotes
- **WHEN** the command is `codex "добавь флаг -с в скрипт"`
- **THEN** the command is run exactly as typed

#### Scenario: Unquoted Russian word
- **WHEN** the command has the unquoted word `привет`
- **THEN** the word is kept as typed

### Requirement: Windows terminal
On Windows the plugin SHALL run the command in a new `cmd.exe` window that stays open after the command ends. The command MUST reach that window as typed, and the launch MUST work, whichever special characters the command or the launch directory contains.

#### Scenario: Special characters in the project path
- **WHEN** the project folder is `D:\R&D` and the user clicks "Run Codex CLI"
- **THEN** the window opens in `D:\R&D` and runs `codex`

#### Scenario: Special characters in a quoted prompt
- **WHEN** the user runs `codex "a & b"`
- **THEN** Codex CLI starts with the single prompt `a & b`

#### Scenario: Command ending with a backslash
- **WHEN** the user runs `codex -C D:\work\`
- **THEN** Codex CLI starts with the arguments `-C` and `D:\work\`

### Requirement: macOS terminal
On macOS the plugin SHALL run the command in a new Terminal.app window.

#### Scenario: Launch on macOS
- **WHEN** the user launches Codex CLI on macOS
- **THEN** Terminal.app comes to the front and runs the command in the launch directory

### Requirement: Linux terminal
On Linux the plugin SHALL use the first terminal found on `PATH` among gnome-terminal, konsole, xfce4-terminal, x-terminal-emulator, tilix, kitty, alacritty and xterm, preferring the one that matches the current desktop. The command MUST run in the user's interactive shell, and the window MUST stay open after the command ends.

#### Scenario: Desktop's own terminal
- **WHEN** the desktop is KDE and both gnome-terminal and konsole are installed
- **THEN** konsole is opened

#### Scenario: Shell is not set
- **WHEN** the `SHELL` environment variable is unset or blank
- **THEN** the command runs in `/bin/bash`

### Requirement: Open Terminal Maximized setting
"Open Terminal Maximized" SHALL be a check box, on by default, that applies to all projects and persists across IDE restarts. While it is on, the terminal window MUST open maximized (full screen on macOS) where the terminal supports it and the OS permits it.

#### Scenario: Turned off
- **WHEN** the user turns the setting off and launches Codex CLI
- **THEN** the terminal window opens at its normal size

#### Scenario: Full screen is not permitted on macOS
- **WHEN** the setting is on and the IDE has no Accessibility permission
- **THEN** the terminal still opens and runs the command, not in full screen

### Requirement: Launch errors
When a terminal cannot be started, or cannot be started in the launch directory, the plugin SHALL show an error dialog titled "Codex CLI" that gives the reason.

#### Scenario: No terminal on Linux
- **WHEN** none of the supported terminals is on `PATH`
- **THEN** no process is started and the error lists the supported terminals

#### Scenario: Network folder on Windows
- **WHEN** the launch directory is a network path such as `\\server\share\app` on Windows
- **THEN** no process is started and the error suggests mapping the folder to a drive letter

#### Scenario: Automation permission denied on macOS
- **WHEN** macOS denies the IDE control of Terminal
- **THEN** the error says where in System Settings to allow it
