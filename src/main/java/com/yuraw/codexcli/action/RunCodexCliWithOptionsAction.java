package com.yuraw.codexcli.action;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import com.yuraw.codexcli.launch.CodexCliLauncher;
import com.yuraw.codexcli.ui.RunCodexCliWithOptionsDialog;
import org.jetbrains.annotations.NotNull;

// Opens a dialog with the saved command line (e.g. "codex resume --last");
// pressing Run saves it and launches Codex CLI with it.
public final class RunCodexCliWithOptionsAction extends AnAction {

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Project project = e.getProject();
        if (project == null) {
            return;
        }

        RunCodexCliWithOptionsDialog dialog = new RunCodexCliWithOptionsDialog(project);
        if (dialog.showAndGet()) {
            CodexCliLauncher.launch(project, dialog.getCommand());
        }
    }
}
