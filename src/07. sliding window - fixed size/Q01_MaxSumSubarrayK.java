package dsa.slidingwindowfixed;

/**
 * Problem: Given an array of integers and a window size k, find the
 * maximum sum of any contiguous subarray of length exactly k.
 *
 * This is the canonical fixed-window template — the same scaffolding
 * powers problems like LeetCode 643 - Maximum Average Subarray I.
 *
 * Approach: Build the first window's sum, then slide. For each new index,
 * add the entering element and subtract the leaving one. Avoiding a full
 * recomputation is what makes this O(n) instead of O(n*k).
 *
 * Time: O(n). Space: O(1).
 */
public class Q01_MaxSumSubarrayK {

    public static int maxSum(int[] nums, int k) {
        // Compute the sum of the first k elements — that's our seed window.
        int sum = 0;
        for (int i = 0; i < k; i++) sum += nums[i];

        int max = sum;

        // Slide the window one step at a time. Adding nums[i] (entering)
        // and subtracting nums[i - k] (leaving) keeps the sum O(1).
        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - nums[i - k];
            if (sum > max) max = sum;
        }

        return max;
    }

    public static void main(String[] args) {
        System.out.println(maxSum(new int[]{2, 1, 5, 1, 3, 2}, 3));         // 9
        System.out.println(maxSum(new int[]{1, 9, -1, -2, 7, 3, -1, 2}, 4)); // 9
    }
}
