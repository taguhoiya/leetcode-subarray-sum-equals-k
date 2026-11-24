/*
 * LeetCode 564 - Find the Closest Palindrome
 * Difficulty: Hard
 * https://leetcode.com/problems/find-the-closest-palindrome/
 *
 * Given a positive integer represented by string n, return the nearest
 * palindromic integer as a string. Do not return the input itself.
 * Nearest means the smallest absolute numerical difference.
 * If two candidates are equally close, return the smaller one.
 * A palindrome reads the same forward and backward.
 *
 * Examples
 *   n = "123"  -> "121"
 *   n = "808"  -> "818"
 *   n = "121"  -> "111" (111 and 131 are equally close)
 *   n = "1000" -> "999"
 *   n = "99"   -> "101"
 *   n = "1"    -> "0"
 *
 * Constraints
 *   1 <= n.length() <= 18
 *   n contains only digits, with no leading zeros.
 *   1 <= the input value <= 10^18 - 1
 */
public class ClosestPalindrome {
    public static String nearestPalindromic(String n) {
        // TODO: Implement your solution here.
        throw new UnsupportedOperationException("Your turn: implement this method");
    }

    public static void main(String[] args) {
        check(nearestPalindromic("123").equals("121"), "123 -> 121");
        check(nearestPalindromic("808").equals("818"), "808 -> 818");
        check(nearestPalindromic("121").equals("111"), "tie chooses smaller");
        check(nearestPalindromic("1").equals("0"), "1 -> 0");
        check(nearestPalindromic("1000").equals("999"), "fewer digits");
        check(nearestPalindromic("99").equals("101"), "more digits");
        check(nearestPalindromic("999999999999999999").equals("1000000000000000001"), "18 digits");
        System.out.println("All example checks passed.");
    }

    private static void check(boolean passed, String example) {
        if (!passed) {
            throw new AssertionError(example);
        }
    }
}
