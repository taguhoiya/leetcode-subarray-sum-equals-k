/*
 * LeetCode 9 - Palindrome Number
 * Difficulty: Easy
 * https://leetcode.com/problems/palindrome-number/
 *
 * Given an integer x, return true if its decimal digits read the same
 * from left to right and right to left. Otherwise, return false.
 * Negative numbers are not palindromes because of the minus sign.
 *
 * Examples
 *   x = 1221 -> true
 *   x = 123  -> false
 *   x = -121 -> false
 *   x = 10   -> false
 *   x = 0    -> true
 *
 * Constraints
 *   -2^31 <= x <= 2^31 - 1
 *
 * Follow-up: Can you solve it without converting x to a string?
 */
public class PalindromeNumber {

    public static boolean isPalindrome(int x) {
        if (x == 0) {
            return true;
        } else if (x < 0) {
            return false;
        }

        // A. USE STRING
        String xStr = Integer.toString(x);
        // split by half
        int half = (xStr.length() + 1) / 2;
        String head = xStr.substring(0, half);
        String tail = xStr.substring(half, xStr.length());
        String reversed = new StringBuilder(tail).reverse().toString();
        // map head and tail -> T/F
        return head.equals(reversed);


        // B. NOT USE STRING
        // two pointers?
        int len = 0;
        for (int temp = x; temp > 0; temp /= 10) {
            len++;
        }
        int[] xArr = new int[len];
        for (int i = len - 1; i >= 0; i--) {
            xArr[i] = x % 10;
            x /= 10;
        }

        int l = 0, r = xArr.length - 1;
        // 1221. 12321
        while (l < r) {
            if (xArr[l] != xArr[r]) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

    public static void main(String[] args) {
        check(isPalindrome(1221), "1221 -> true");
        check(isPalindrome(0), "0 -> true");
        check(!isPalindrome(-121), "negative -> false");
        check(!isPalindrome(10), "10 -> false");
        check(!isPalindrome(123), "123 -> false");
        System.out.println("All example checks passed.");
    }

    private static void check(boolean passed, String example) {
        if (!passed) {
            throw new AssertionError(example);
        }
    }
}
