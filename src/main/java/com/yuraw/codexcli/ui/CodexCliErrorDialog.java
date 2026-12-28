package com.yuraw.codexcli.ui;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.project.Project;
import com.intellij.openapi.ui.Messages;
import com.yuraw.codexcli.CodexCliBundle;
import org.jetbrains.annotations.Nls;

public final class CodexCliErrorDialog {

    private CodexCliErrorDialog() {
    }

    // Safe to call from any thread: the dialog is shown on the EDT.
    public static void showLater(Project project, @Nls String message) {
        ApplicationManager.getApplication().invokeLater(() -> {
            if (!project.isDisposed()) {
                Messages.showErrorDialog(project, message, CodexCliBundle.message("dialog.title"));
            }
        });
    }
}
