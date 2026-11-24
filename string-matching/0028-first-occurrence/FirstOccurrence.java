/*
 * LeetCode 28 - Find the Index of the First Occurrence in a String
 * Difficulty: Easy
 * https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
 *
 * Given strings haystack and needle, return the zero-based starting
 * index of the first occurrence of needle inside haystack.
 * Return -1 if needle does not occur. A match must be continuous.
 *
 * Examples
 *   haystack = "sadbutsad", needle = "sad"   -> 0
 *   haystack = "hello", needle = "ll"       -> 2
 *   haystack = "leetcode", needle = "leeto" -> -1
 *   haystack = "ab", needle = "abc"         -> -1
 *
 * Constraints
 *   1 <= haystack.length(), needle.length() <= 10,000
 *   Both strings contain only lowercase English letters.
 */
public class FirstOccurrence {
    public static int strStr(String haystack, String needle) {
        // TODO: Implement your solution here.
        throw new UnsupportedOperationException("Your turn: implement this method");
    }

    public static void main(String[] args) {
        check(strStr("sadbutsad", "sad") == 0, "first match");
        check(strStr("leetcode", "leeto") == -1, "absent");
        check(strStr("hello", "ll") == 2, "middle match");
        check(strStr("abc", "c") == 2, "last position");
        check(strStr("ab", "abc") == -1, "needle too long");
        System.out.println("All example checks passed.");
    }

    private static void check(boolean passed, String example) {
        if (!passed) {
            throw new AssertionError(example);
        }
    }
}
