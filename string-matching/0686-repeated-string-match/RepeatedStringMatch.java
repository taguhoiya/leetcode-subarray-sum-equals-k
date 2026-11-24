/*
 * LeetCode 686 - Repeated String Match
 * Difficulty: Medium
 * https://leetcode.com/problems/repeated-string-match/
 *
 * Given strings a and b, return the minimum number of copies of a
 * that must be concatenated so that b occurs as a continuous substring.
 * Return -1 if no number of copies can contain b.
 * A match may start or end in the middle of a copy of a.
 *
 * Examples
 *   a = "abcd", b = "cdabcdab" -> 3
 *     Three copies produce "abcdabcdabcd", which contains b.
 *   a = "a", b = "aa"         -> 2
 *   a = "abc", b = "bc"       -> 1
 *   a = "abc", b = "ac"       -> -1
 *
 * Constraints
 *   1 <= a.length(), b.length() <= 10,000
 *   Both strings contain only lowercase English letters.
 */
public class RepeatedStringMatch {
    public static int repeatedStringMatch(String a, String b) {
        // TODO: Implement your solution here.
        throw new UnsupportedOperationException("Your turn: implement this method");
    }

    public static void main(String[] args) {
        check(repeatedStringMatch("abcd", "cdabcdab") == 3, "crosses boundaries");
        check(repeatedStringMatch("a", "aa") == 2, "two copies");
        check(repeatedStringMatch("abc", "bc") == 1, "one copy");
        check(repeatedStringMatch("abc", "ac") == -1, "impossible");
        System.out.println("All example checks passed.");
    }

    private static void check(boolean passed, String example) {
        if (!passed) {
            throw new AssertionError(example);
        }
    }
}
