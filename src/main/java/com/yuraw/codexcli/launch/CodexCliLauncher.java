package com.yuraw.codexcli.launch;

import com.intellij.openapi.diagnostic.Logger;
import com.intellij.openapi.project.Project;
import com.yuraw.codexcli.CodexCliBundle;
import com.yuraw.codexcli.command.CodexCommand;
import com.yuraw.codexcli.launch.terminal.TerminalLauncher;
import com.yuraw.codexcli.settings.CodexCliAppSettingsState;
import com.yuraw.codexcli.settings.CodexCliSettingsState;
import com.yuraw.codexcli.ui.CodexCliErrorDialog;
import java.nio.file.Path;
import java.util.Optional;
import org.jetbrains.annotations.NotNull;

public final class CodexCliLauncher {

    private static final Logger LOG = Logger.getInstance(CodexCliLauncher.class);

    private CodexCliLauncher() {
    }

    public static void launch(@NotNull Project project, @NotNull String command) {
        String basePath = project.getBasePath();
        if (basePath == null) {
            return;
        }

        try {
            boolean runInParentFolder = CodexCliSettingsState.getInstance(project).isRunInParentFolder();
            Optional<Path> launchDirOptional = LaunchDirectoryResolver.resolve(Path.of(basePath), runInParentFolder);
            if (launchDirOptional.isEmpty()) {
                CodexCliErrorDialog.showLater(project, CodexCliBundle.message("launch.error.noParentFolder", basePath));
                return;
            }

            boolean maximized = CodexCliAppSettingsState.getInstance().isMaximizeTerminal();
            TerminalLauncher.forCurrentOs()
                    .launch(project, launchDirOptional.get(), CodexCommand.normalize(command), maximized);
        } catch (Exception e) {
            // Top-level boundary of a user action: any failure is shown to the user.
            LOG.warn("Failed to launch Codex CLI", e);
            CodexCliErrorDialog.showLater(project, CodexCliBundle.message("launch.error", e.getMessage()));
        }
    }
}
