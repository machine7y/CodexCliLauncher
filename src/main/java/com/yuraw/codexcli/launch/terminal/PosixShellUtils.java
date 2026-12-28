package com.yuraw.codexcli.launch.terminal;

final class PosixShellUtils {

    private PosixShellUtils() {
    }

    // POSIX single-quote quoting: safe for any value, including ones with ' or spaces.
    static String quote(String value) {
        return "'" + value.replace("'", "'\\''") + "'";
    }
}
