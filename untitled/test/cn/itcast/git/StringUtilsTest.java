package cn.itcast.git;

/** Standalone tests for {@link StringUtils}. */
public final class StringUtilsTest {
    private StringUtilsTest() {
    }

    public static void main(String[] args) {
        check(true, StringUtils.isBlank(null), "null");
        check(true, StringUtils.isBlank(""), "empty string");
        check(true, StringUtils.isBlank("\t\n\r"), "tabs and newlines");
        check(true, StringUtils.isBlank("\u2003"), "Unicode em space");
        check(false, StringUtils.isBlank("\u00A0"), "non-breaking space");
        check(false, StringUtils.isBlank("  text\n"), "mixed text");
        check(false, StringUtils.isBlank("text"), "ordinary text");
    }

    private static void check(boolean expected, boolean actual, String label) {
        if (expected != actual) {
            throw new AssertionError(label + ": expected " + expected + " but got " + actual);
        }
    }
}
