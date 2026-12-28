package com.yuraw.codexcli.action;

import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.project.Project;
import com.yuraw.codexcli.command.CodexCommand;
import com.yuraw.codexcli.launch.CodexCliLauncher;
import org.jetbrains.annotations.NotNull;

// Launches plain `codex` with no extra arguments.
public final class RunCodexCliAction extends AnAction {

    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        Project project = e.getProject();
        if (project != null) {
            CodexCliLauncher.launch(project, CodexCommand.DEFAULT_COMMAND);
        }
    }
}
