package dsa.kadane;

/**
 * LeetCode 53 - Maximum Subarray.
 *
 * Problem: Given an integer array, find the contiguous (non-empty) subarray
 * with the largest sum and return that sum.
 *
 * Approach: Kadane's algorithm. Walk left-to-right. At each index i, ask:
 *   "Should I extend the running subarray, or start a new one here?"
 *   curr = max(nums[i], curr + nums[i])
 * If `curr + nums[i]` is worse than nums[i] alone, the previous prefix had
 * a net negative contribution — discard it. Otherwise, extend. Track the
 * best `curr` ever seen.
 *
 * Time: O(n). Space: O(1).
 */
public class Q01_MaximumSubarray {

    public static int maxSubArray(int[] nums) {
        // Best sum of any subarray ENDING at the current index.
        int curr = nums[0];
        // Best sum of any subarray seen so far (anywhere).
        int max = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Either extend the previous best-ending-here, or restart
            // with just nums[i] (whichever is larger).
            curr = Math.max(nums[i], curr + nums[i]);
            // Update the global best.
            if (curr > max) max = curr;
        }

        return max;
    }

    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));  // 6
        System.out.println(maxSubArray(new int[]{10, -20, 35, 40, 10, -10, -50}));  // 85
        System.out.println(maxSubArray(new int[]{-1, -2, -3}));                     // -1
    }
}
