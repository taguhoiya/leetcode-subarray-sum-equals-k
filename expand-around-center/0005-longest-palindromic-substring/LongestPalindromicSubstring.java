/*
 * LeetCode 5 - Longest Palindromic Substring
 * Difficulty: Medium
 * https://leetcode.com/problems/longest-palindromic-substring/
 *
 * Given a string s, return its longest palindromic substring.
 * A substring is a continuous section of the original string.
 * A palindrome reads the same forward and backward.
 * If several longest answers exist, return any one of them.
 *
 * Examples
 *   s = "babad" -> "bab" ("aba" is also valid)
 *   s = "cbbd"  -> "bb"
 *   s = "a"     -> "a"
 *
 * Constraints
 *   1 <= s.length() <= 1,000
 *   s contains only English letters and digits.
 *
 */
public class LongestPalindromicSubstring {

     // Approach
     // Expand outward from each possible center while the two characters match.
     // Keep the start and length of the longest match, then copy that substring once.
     // O(n^2) time and O(1) extra space, excluding the returned string.
    public static String longestPalindrome(String s) {
        int bestStart = 0;
        int bestLength = 0;

        for (int i = 0; i < s.length(); i++) {
            // Odd palindromes center on i. Even palindromes center between i and i + 1.
            // expand returns 0 if the even pair is out of bounds or its characters differ.
            int oddLength = expand(s, i, i);
            int evenLength = expand(s, i, i + 1);
            int length = Math.max(oddLength, evenLength);

            if (length > bestLength) {
                // Integer division gives the number of matching characters left of i.
                bestStart = i - (length - 1) / 2;
                bestLength = length;
            }
        }

        return s.substring(bestStart, bestStart + bestLength);
    }

    // babad
    private static int expand(String s, int left, int right) {
        while (left >= 0 && right < s.length()
                && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }

        // Both pointers stop outside the match, which spans left + 1 through right - 1.
        // n   times: s.charAt(left) = s.charAt(right)
        // n+1 times: s.charAt(left - 1) = s.charAt(right + 1)
        return right - left - 1;
    }

    public static void main(String[] args) {
        String result = longestPalindrome("babad");
        check(result.equals("bab") || result.equals("aba"), "babad -> bab or aba");
        check(longestPalindrome("cbbd").equals("bb"), "cbbd -> bb");
        check(longestPalindrome("a").equals("a"), "one character");
        check(longestPalindrome("aaaa").equals("aaaa"), "all equal");
        System.out.println("All example checks passed.");
    }

    private static void check(boolean passed, String example) {
        if (!passed) {
            throw new AssertionError(example);
        }
    }
}
