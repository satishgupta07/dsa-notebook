package dsa.dp;

/**
 * LeetCode 198 - House Robber.
 *
 * Problem: Houses on a street, nums[i] is the cash in house i. You may
 * not rob two adjacent houses (the alarm system links neighbours). Return
 * the maximum cash you can take.
 *
 * Approach: Linear DP.
 *   dp[i] = max cash robbing from the first i houses
 *         = max(
 *             dp[i - 1],                 // skip house i
 *             dp[i - 2] + nums[i - 1]    // rob house i (skip i-1 forced)
 *           )
 *
 * Space optimisation: rolling variables — only the last two states matter.
 *
 * Time: O(n). Space: O(1).
 */
public class Q02_HouseRobber {

    public static int rob(int[] nums) {
        // prev2 = best ending two houses ago, prev1 = best ending one house ago.
        int prev2 = 0;
        int prev1 = 0;

        for (int n : nums) {
            // For house n, we either skip (carry prev1) or rob it
            // (prev2 + n, since prev2 excludes the last house).
            int curr = Math.max(prev1, prev2 + n);
            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(rob(new int[]{1, 2, 3, 1}));        // 4   (1 + 3)
        System.out.println(rob(new int[]{2, 7, 9, 3, 1}));     // 12  (2 + 9 + 1)
    }
}
