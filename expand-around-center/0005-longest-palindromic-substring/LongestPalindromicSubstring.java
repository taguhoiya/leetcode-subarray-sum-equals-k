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
 */
public class LongestPalindromicSubstring {
    public static String longestPalindrome(String s) {
        // two pointers?
        // add + 1 b4 `/ 2`?
        if (s.length() == 1) {
            return s;
        }
        char[] charArray = s.toCharArray();

        int half = (s.length() + 1) / 2;
        int left = half - 1, right = half;
        StringBuilder pelArr = new StringBuilder();
        // babad
        // b, a
        while (left >= 0 && right <= s.length() - 1) {
            pelArr.insert(0, charArray[left]);
            pelArr.insert(pelArr.length() - 1, charArray[right]);

            System.out.println(pelArr.toString());

            // int half2 = (pelArr.length() + 1) / 2;
            // String head = pelArr.substring(0, half2);
            // String tail = pelArr.substring(half, pelArr.length());
            // String reversed = new StringBuilder(tail).reverse().toString();

            left--;
        }
        System.out.println(pelArr.toString());
        return pelArr.toString();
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
