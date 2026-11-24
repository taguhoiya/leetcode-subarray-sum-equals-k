
import java.util.HashMap;
import java.util.Map;

/*
 * LeetCode 322 — Coin Change
 * Priority: High
 * Topic: Dynamic Programming
 * Difficulty: Medium
 * https://leetcode.com/problems/coin-change/
 *
 * Given an integer array coins containing coin denominations and an
 * integer amount representing a total value, find the minimum number
 * of coins whose values sum to amount. Return -1 if no combination
 * can produce that value. Each denomination is available in unlimited
 * quantities.
 *
 * Examples
 *   coins = [1, 2, 5], amount = 11 -> 3
 *     11 = 5 + 5 + 1
 *   coins = [1, 2, 5], amount = 3 -> 2
 *   coins = [2], amount = 3 -> -1
 *   coins = [1], amount = 0 -> 0
 *
 * Constraints
 *   1 <= coins.length <= 12
 *   1 <= coins[i] <= 2^31 - 1
 *   0 <= amount <= 10,000
 */
public class CoinChange {

    public static void main(String[] args) {
        int result = new CoinChange().coinChange(new int[]{3, 5, 7}, 8);
        System.out.println("Expected 2, got " + result);
    }

    public int coinChange(int[] coins, int amount) {
        Map<Integer, Integer> numbers = new HashMap<>();

        for (int i = 0; i <= amount; i++) {
            numbers.put(i, -1);
        }
        // 金額0に必要なコインは0枚。remainingが0のとき、ここに1枚足して
        // 「コイン1枚で作れる」と計算できる。amountが0の場合の答えにもなる。
        numbers.put(0, 0);
        System.out.println(numbers);
        for (int i = 1; i <= amount; i++) {
            int min = Integer.MAX_VALUE;
            for (int coin : coins) {
                int remaining = i - coin;
                // 残りが0なら、このコイン1枚で作れる。
                // 残りが負、または作れない金額(-1)なら候補に含めない。
                if (remaining >= 0 && numbers.get(remaining) != -1) {
                    // 残りの金額の最少枚数に、今使うコイン1枚を足して比較する。
                    min = Math.min(numbers.get(remaining) + 1, min);
                }
            }
            // 候補がなければ-1を保存する。MAX_VALUEを保存すると、
            // 後の計算で+1した際に整数があふれてしまう。
            numbers.put(i, min == Integer.MAX_VALUE ? -1 : min);
        }

        // 固定値ではなく、目標金額について計算した最少枚数を返す。
        return numbers.get(amount);
    }
}
