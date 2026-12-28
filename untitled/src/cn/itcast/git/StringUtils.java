package cn.itcast.git;

/** Utility methods for working with strings. */
public final class StringUtils {
    private StringUtils() {
        // Utility class; do not instantiate.
    }

    /**
     * Returns whether the string is null, empty, or consists only of
     * characters recognized by {@link Character#isWhitespace(char)}.
     */
    public static boolean isBlank(String s) {
        if (s == null || s.isEmpty()) {
            return true;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isWhitespace(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
