package com.yuraw.codexcli.command;

// Unlike String.strip(), also counts no-break spaces, which often come with a
// command line pasted from a web page.
public final class Whitespace {

    private Whitespace() {
    }

    public static boolean isWhitespace(char ch) {
        return Character.isWhitespace(ch) || Character.isSpaceChar(ch);
    }

    public static String strip(String value) {
        int start = 0;
        int end = value.length();
        while (start < end && isWhitespace(value.charAt(start))) {
            start++;
        }
        while (end > start && isWhitespace(value.charAt(end - 1))) {
            end--;
        }
        return value.substring(start, end);
    }
}
