package com.yuraw.codexcli;

import com.intellij.DynamicBundle;
import org.jetbrains.annotations.Nls;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.PropertyKey;

public final class CodexCliBundle {

    @NonNls
    private static final String BUNDLE = "messages.CodexCliBundle";

    private static final DynamicBundle INSTANCE = new DynamicBundle(CodexCliBundle.class, BUNDLE);

    private CodexCliBundle() {
    }

    public static @NotNull @Nls String message(
            @NotNull @PropertyKey(resourceBundle = BUNDLE) String key,
            Object @NotNull ... params) {
        return INSTANCE.getMessage(key, params);
    }
}
