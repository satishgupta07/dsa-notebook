package dsa.knapsack;

/**
 * LeetCode 416 - Partition Equal Subset Sum.
 *
 * Problem: Given a non-empty array of positive integers, return true if
 * the array can be split into two subsets with equal sum.
 *
 * Approach: Reduce to a subset-sum (0/1 knapsack) problem.
 *   - If total sum is odd, no equal split is possible.
 *   - Otherwise the question becomes "is there a subset with sum =
 *     total / 2?" — that's classic subset-sum DP, equivalent to 0/1
 *     knapsack with weight == value.
 *
 * 1D space-optimised DP: dp[s] = true if some subset sums to s. Iterate
 * sums in REVERSE so each item is used at most once (the 0/1 constraint).
 *
 * Time: O(n * sum / 2). Space: O(sum / 2).
 */
public class Q02_PartitionEqualSubsetSum {

    public static boolean canPartition(int[] nums) {
        int total = 0;
        for (int n : nums) total += n;

        // Odd total can't split into two equal halves.
        if (total % 2 != 0) return false;
        int target = total / 2;

        // dp[s] = "is sum s reachable using some subset?". Empty subset
        // sums to 0, so dp[0] = true to seed the table.
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int num : nums) {
            // Reverse iteration is what enforces "use each item at most
            // once". Forward iteration would let the same num contribute
            // multiple times (the unbounded-knapsack flavour).
            for (int s = target; s >= num; s--) {
                dp[s] = dp[s] || dp[s - num];
            }
        }

        return dp[target];
    }

    public static void main(String[] args) {
        System.out.println(canPartition(new int[]{1, 5, 11, 5}));  // true   ([1,5,5] vs [11])
        System.out.println(canPartition(new int[]{1, 2, 3, 5}));   // false
    }
}
