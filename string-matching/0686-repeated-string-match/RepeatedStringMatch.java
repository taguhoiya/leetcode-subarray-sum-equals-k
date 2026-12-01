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

    // The initial guard rejects cross-boundary matches. With a = "abc" and
    // b = "ca", it returns -1 even though two copies contain "ca".
    // The indexOf branch returns a character offset. With a = "abc" and
    // b = "ab", it returns 0, but the required copy count is 1.
    // The loop keeps growing the string for impossible matches such as
    // a = "abc" and b = "abcd", because repeating "abc" never produces a 'd'.
    // Divide b.length() by a.length() and round up for the first check.
    // Try one extra copy for a match that starts partway through a copy.
    // If both checks fail, return -1.
    public static int repeatedStringMatch(String a, String b) {
        // judge if b contains a first (word and order matter)
        if (!b.contains(a) && !a.contains(b)) {
            return -1;
        }

        // b base
        int bIncludingA = b.indexOf(a);
        int count = 1;
        String repeatedA = a;
        if (bIncludingA >= 0) {
            while (!repeatedA.contains(b)) {
                count++;
                repeatedA = a.repeat(count);
            }
            return count;
        }

        // a base
        int aIncludingB = a.indexOf(b);
        if (aIncludingB >= 0) {
            return aIncludingB;
        }
        return -1;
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
