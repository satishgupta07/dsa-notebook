package dsa.knapsack;

/**
 * 0/1 Knapsack (sourced from CPP-Programs/19.Recursion_03/0-1-KnapsackProblem.cpp,
 * ported to Java with both naive recursion and bottom-up DP).
 *
 * Problem: Given n items with weights[i] and values[i], and a capacity W,
 * choose a subset (each item used 0 or 1 times) to MAXIMISE total value
 * subject to total weight ≤ W.
 *
 * (Not a direct LeetCode problem — but the underlying DP recurrence
 * powers many LC problems: Partition Equal Subset Sum (LC 416), Target Sum
 * (LC 494), Last Stone Weight II (LC 1049), Ones and Zeroes (LC 474), ...)
 *
 * Recurrence: knap(i, w) = max of
 *   - SKIP item i:   knap(i - 1, w)
 *   - TAKE item i (if it fits): values[i] + knap(i - 1, w - weights[i])
 *
 * Two solutions:
 *   1. Plain recursion — O(2^n) — for understanding.
 *   2. Bottom-up DP — O(n * W) time, O(n * W) space — the practical one.
 *
 * (Space can be reduced to O(W) by reusing a 1D array — see comment below.)
 */
public class Q01_ZeroOneKnapsack {

    /** Naive recursion. Exponential time; here for the recurrence intuition. */
    public static int knapsackRecursive(int[] weights, int[] values, int n, int W) {
        // Base case: no items left or no capacity left.
        if (n == 0 || W == 0) return 0;

        // If item n-1 doesn't fit, we must skip it.
        if (weights[n - 1] > W) {
            return knapsackRecursive(weights, values, n - 1, W);
        }

        // Otherwise pick the better of (take, skip).
        int take = values[n - 1] + knapsackRecursive(weights, values, n - 1, W - weights[n - 1]);
        int skip = knapsackRecursive(weights, values, n - 1, W);
        return Math.max(take, skip);
    }

    /** Bottom-up DP. dp[i][w] = best value using first i items, capacity w. */
    public static int knapsack(int[] weights, int[] values, int W) {
        int n = weights.length;
        int[][] dp = new int[n + 1][W + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                // Default: skip item i (value carried over from i-1).
                dp[i][w] = dp[i - 1][w];

                // If item i fits, consider taking it.
                if (weights[i - 1] <= w) {
                    int take = values[i - 1] + dp[i - 1][w - weights[i - 1]];
                    if (take > dp[i][w]) dp[i][w] = take;
                }
            }
        }

        return dp[n][W];
    }

    /*
     * Space-optimised version (1D array): each row only depends on the
     * previous row, so we can reuse a single array if we iterate w in
     * REVERSE inside the inner loop:
     *
     *   int[] dp = new int[W + 1];
     *   for (int i = 0; i < n; i++) {
     *       for (int w = W; w >= weights[i]; w--) {
     *           dp[w] = Math.max(dp[w], values[i] + dp[w - weights[i]]);
     *       }
     *   }
     *   return dp[W];
     */

    public static void main(String[] args) {
        int[] weights = {10, 20, 30};
        int[] values  = {100, 50, 150};
        int W = 50;
        System.out.println(knapsackRecursive(weights, values, weights.length, W));  // 250
        System.out.println(knapsack(weights, values, W));                            // 250
    }
}
