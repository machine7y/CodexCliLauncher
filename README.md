# Codex CLI Launcher

A plugin for IntelliJ IDEA and Android Studio that adds a Codex CLI button
to the Project view toolbar. It launches [Codex CLI](https://github.com/openai/codex)
for the current project in a separate terminal window.

This is an unofficial plugin. It is not affiliated with or endorsed by OpenAI.

## Features

Clicking the button opens a dropdown:

- **Run Codex CLI** runs plain `codex` in the project root.
- **Run with Options...** opens a dialog with an editable command line, such
  as `codex resume` (choose an earlier session), `codex resume --last`
  (continue the latest session) or `codex --search`. **Run** saves the command
  for this project and launches it. **Cancel** closes the dialog without
  saving.
- **Create .codex** creates a `.codex` folder in the project root. It holds
  project-level Codex settings, such as `.codex/config.toml`. Codex loads them
  only for projects you have marked as trusted.
- **Open Terminal Maximized** is a check box, on by default. When it is off,
  the terminal opens at its normal size instead of maximized (full screen on
  macOS). The choice applies to all projects.
- **Run in Parent Folder** is a check box, off by default. When it is on,
  **Run Codex CLI** and **Run with Options...** start in the folder one level
  above the project folder. That folder becomes the working directory of
  Codex CLI, so the project's own `AGENTS.md` and `.codex` settings may not be
  picked up at startup. **Create .codex** still uses the project folder. The
  choice is saved per project.

The saved command is stored per project in `.idea/codexCliLauncher.xml`.
Outside quotes, Cyrillic letters that look like Latin ones (for example, `с`
typed instead of `c` on a Russian keyboard layout) are replaced automatically,
so `-с` still works as `-c`. In Codex CLI, `-c` overrides a configuration
value; to continue a session, use `codex resume`.

## Requirements

- IntelliJ IDEA or Android Studio based on platform 2023.3 (build 233) or newer.
- The `codex` CLI installed and available on `PATH`. If you installed it on
  Windows while the IDE was open, restart the IDE so that it sees the new
  `PATH`.
- Terminal used for the launch:
  - Windows: `cmd.exe`, maximized (unless **Open Terminal Maximized** is off).
    A project opened from a network path (`\\server\share`) can't be launched;
    map the share to a drive letter.
  - macOS: Terminal.app, full screen. On the first launch macOS asks whether
    the IDE may control Terminal; allow it (you can change this later in
    **System Settings → Privacy & Security → Automation**). Full screen also
    needs the IDE to be allowed under **Accessibility**; without it the
    window opens at its normal size.
  - Linux: the first terminal found from this list, with the one matching
    your desktop (GNOME, KDE, Xfce) tried first: `gnome-terminal`, `konsole`,
    `xfce4-terminal`, `x-terminal-emulator`, `tilix`, `kitty`, `alacritty`,
    `xterm`. The window is maximized where the terminal supports it. The
    command runs in your `$SHELL` as an interactive shell, so `PATH` entries
    from `~/.bashrc` or `~/.zshrc` apply.

So far the plugin has been tested on Windows only. macOS and Linux are
supported but not tested.

## Installation

The same zip works in both IntelliJ IDEA and Android Studio. The plugin is
built against IntelliJ IDEA Community, which is the platform Android Studio
runs on.

### Option 1: Install the prebuilt zip

1. Open the [Releases](https://github.com/machine7y/CodexCliLauncher/releases)
   page and download `codex-cli-launcher-<version>.zip` from the latest release.
   Don't unpack it.
2. In the IDE, open **Settings → Plugins** (on macOS, **Settings** is under the
   **IntelliJ IDEA** or **Android Studio** menu).
3. Click the gear icon at the top and choose **Install Plugin from Disk...**.
4. Select the downloaded zip and click **OK**.
5. Restart the IDE if it asks you to.

### Option 2: Build from source

You need JDK 17 or newer, with `JAVA_HOME` pointing to it, and Git.
You don't need to install Gradle: the wrapper in the repository downloads the
right version.

1. Clone the repository:

   ```sh
   git clone https://github.com/machine7y/CodexCliLauncher.git
   cd CodexCliLauncher
   ```

2. Build the plugin:

   ```sh
   bash ./gradlew buildPlugin   # macOS / Linux
   gradlew.bat buildPlugin      # Windows
   ```

   The first build downloads Gradle and the IntelliJ Platform SDK, which is
   several hundred MB, so it can take a few minutes. Later builds are fast.

3. The build writes the zip to
   `build/distributions/codex-cli-launcher-<version>.zip`.
4. Install that zip as in steps 2–5 of [Option 1](#option-1-install-the-prebuilt-zip).

### Updating

To update, install a newer zip the same way. The IDE replaces the old
version.

To remove the plugin, open **Settings → Plugins → Installed**, select
**Codex CLI Launcher** and choose **Uninstall**.

## Releasing

1. Bump `version` in `build.gradle.kts`, for example to `1.0.1`, and add the
   new version to `<change-notes>` in `src/main/resources/META-INF/plugin.xml`.
   Skip this step for the first release, `1.0.0`.
2. Commit and push to `master`.
3. On GitHub, open **Actions → Release → Run workflow** and run it on `master`.
   To also publish the version to JetBrains Marketplace, turn on
   **Publish to JetBrains Marketplace** before you run it.

The workflow runs the tests, builds the plugin and publishes a release tagged
and titled `v<version>` with the zip attached. It fails without publishing
anything if the tests fail or if that tag already exists.

With **Publish to JetBrains Marketplace** on, the workflow then uploads the zip
from that release to Marketplace. This works only for updates and needs a
one-time setup:

1. Upload the first version by hand on the
   [Marketplace website](https://plugins.jetbrains.com/plugin/add), with the
   option off for that release.
2. Set `MARKETPLACE_PLUGIN_ID` in `.github/workflows/release.yml` to the number
   from the plugin's Marketplace URL.
3. Add a repository secret named `PUBLISH_TOKEN` with a token from **My Tokens**
   in your Marketplace profile.

If the option is on and the ID or the token is missing, the workflow fails
before publishing anything. A successful run means the update was uploaded;
users see it after JetBrains approves it.

If only the upload fails, the GitHub release stays published. Check the
plugin's versions page on Marketplace first, in case the update did arrive.
If it didn't, fix the cause and choose **Re-run failed jobs** on that run. A
re-run uses the workflow file of the original commit, so if the plugin ID was
wrong, correct it for the next version and upload this zip by hand.

## License

Licensed under the [MIT License](LICENSE).
