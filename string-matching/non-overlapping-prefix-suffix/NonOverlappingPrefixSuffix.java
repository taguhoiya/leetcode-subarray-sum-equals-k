/*
 * Longest Non-overlapping Prefix and Suffix
 * Custom practice problem
 *
 * Given a string s, return the maximum length of an identical prefix
 * and suffix that do not share any character positions.
 * A prefix starts at index 0; a suffix ends at the final character.
 * The two parts may touch or have a gap between them.
 * Return 0 if no nonempty match exists.
 *
 * Examples
 *   s = "abcabc" -> 3 ("abc" at each end)
 *   s = "aaaaa"  -> 2 (length 3 would overlap)
 *   s = "abxyab" -> 2 ("ab" at each end, with a gap)
 *   s = "abcdef" -> 0
 *   s = "a"      -> 0
 *   s = ""       -> 0
 *
 * Constraints
 *   0 <= s.length() <= 1,000
 *   s contains only lowercase English letters.
 *
 * This version forbids overlap and returns a length. LeetCode 1392
 * allows overlap and returns the matching string instead.
 */
public class NonOverlappingPrefixSuffix {
    public static int longestPrefixSuffixLength(String s) {
        // TODO: Implement your solution here.
        throw new UnsupportedOperationException("Your turn: implement this method");
    }

    public static void main(String[] args) {
        check(longestPrefixSuffixLength("abcabc") == 3, "touching parts");
        check(longestPrefixSuffixLength("aaaaa") == 2, "overlap forbidden");
        check(longestPrefixSuffixLength("abxyab") == 2, "gap allowed");
        check(longestPrefixSuffixLength("abcdef") == 0, "no match");
        check(longestPrefixSuffixLength("a") == 0, "one character");
        check(longestPrefixSuffixLength("") == 0, "empty input");
        System.out.println("All example checks passed.");
    }

    private static void check(boolean passed, String example) {
        if (!passed) {
            throw new AssertionError(example);
        }
    }
}
