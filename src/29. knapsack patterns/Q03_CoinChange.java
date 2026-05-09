package dsa.knapsack;

import java.util.Arrays;

/**
 * LeetCode 322 - Coin Change.
 *
 * Problem: Given coin denominations and a target amount, return the
 * fewest coins needed to make up that amount, or -1 if impossible. Each
 * coin can be used UNLIMITED times — this is the unbounded-knapsack
 * variant.
 *
 * Approach: 1D DP.
 *   dp[a] = fewest coins to make amount a (Integer.MAX_VALUE if unreachable).
 *   dp[0] = 0.
 *   For every amount a from 1..target, try every coin c. If dp[a - c]
 *   is reachable, dp[a] = min(dp[a], 1 + dp[a - c]).
 *
 * Why forward iteration (vs the reverse iteration used in 0/1 knapsack):
 * we WANT each coin to be reusable, so propagating updates within the
 * same coin's pass is correct.
 *
 * Time: O(target * coins.length). Space: O(target).
 */
public class Q03_CoinChange {

    public static int coinChange(int[] coins, int amount) {
        // Sentinel value to mean "unreachable so far". Use amount + 1
        // (one more than any plausible answer) so we can use Math.min
        // safely without int overflow surprises.
        int unreachable = amount + 1;
        int[] dp = new int[amount + 1];
        Arrays.fill(dp, unreachable);
        dp[0] = 0;

        for (int a = 1; a <= amount; a++) {
            for (int c : coins) {
                if (c <= a) {
                    // Take one coin `c` plus the best for amount (a - c).
                    int candidate = dp[a - c] + 1;
                    if (candidate < dp[a]) dp[a] = candidate;
                }
            }
        }

        return dp[amount] == unreachable ? -1 : dp[amount];
    }

    public static void main(String[] args) {
        System.out.println(coinChange(new int[]{1, 2, 5}, 11));    // 3   (5 + 5 + 1)
        System.out.println(coinChange(new int[]{2}, 3));           // -1
        System.out.println(coinChange(new int[]{1}, 0));           // 0
    }
}
