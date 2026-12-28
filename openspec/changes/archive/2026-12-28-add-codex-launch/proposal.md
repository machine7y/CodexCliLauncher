# Proposal

## Why

Starting Codex CLI for the project open in the IDE means navigating to its folder, opening a terminal and typing `codex` by hand. A button in the IDE makes this one action.

## What Changes

- Add an IntelliJ Platform plugin with a "Codex CLI" dropdown button, first in the Project view toolbar.
- "Run Codex CLI" launches `codex` in a separate terminal window on Windows, macOS and Linux.
- "Run with Options..." edits the command line, saves it per project and launches it. Look-alike Cyrillic letters and stray whitespace in the command are corrected.
- "Create .codex" creates the `.codex` folder in the project folder.
- "Open Terminal Maximized" is an IDE-wide check box, on by default.
- "Run in Parent Folder" is a per-project check box, off by default.
- Launch failures are shown in a dialog.

Out of scope: a settings page, bundling or installing Codex CLI, and the IDE's built-in terminal.

## Capabilities

### New Capabilities
- `terminal-launch`: the dropdown, the two run items, command correction, the terminal opened on each OS, the maximized setting and launch errors.
- `launch-directory`: the directory in which Codex CLI is launched and the setting that controls it.
- `codex-folder`: creating the `.codex` folder in the project.

### Modified Capabilities

None.

## Impact

- New Gradle build (`build.gradle.kts`, `settings.gradle.kts`) and all plugin sources, resources and tests under `src/`.
- Build dependencies: IntelliJ Platform 2023.3.6, JUnit, AssertJ. No runtime dependencies are bundled.
- Users need the `codex` CLI installed and on `PATH`.
