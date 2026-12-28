package com.yuraw.codexcli.settings;

import com.intellij.openapi.components.PersistentStateComponent;
import com.intellij.openapi.components.State;
import com.intellij.openapi.components.Storage;
import com.intellij.openapi.project.Project;
import com.intellij.util.xmlb.XmlSerializerUtil;
import com.yuraw.codexcli.command.CodexCommand;
import org.jetbrains.annotations.NotNull;

// Stored per project in <project>/.idea/codexCliLauncher.xml.
//
// The XML serializer writes the bean properties, so the fields can't be final,
// and the component name, file name and property names must stay as they are,
// or the saved values are lost.
@State(name = "CodexCliSettings", storages = @Storage("codexCliLauncher.xml"))
public final class CodexCliSettingsState implements PersistentStateComponent<CodexCliSettingsState> {

    private String command = CodexCommand.DEFAULT_COMMAND;
    private boolean runInParentFolder;

    public static CodexCliSettingsState getInstance(@NotNull Project project) {
        return project.getService(CodexCliSettingsState.class);
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public boolean isRunInParentFolder() {
        return runInParentFolder;
    }

    public void setRunInParentFolder(boolean runInParentFolder) {
        this.runInParentFolder = runInParentFolder;
    }

    @Override
    public @NotNull CodexCliSettingsState getState() {
        return this;
    }

    @Override
    public void loadState(@NotNull CodexCliSettingsState state) {
        XmlSerializerUtil.copyBean(state, this);
    }
}
