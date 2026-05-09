package dsa.slidingwindowfixed;

import java.util.Arrays;

/**
 * Problem: Return the average of every contiguous subarray of size k.
 *
 * Related to LeetCode 643 - Maximum Average Subarray I, which asks for
 * the single maximum average instead of every average.
 *
 * Approach: Same fixed-window slide as max-sum-subarray-of-size-K. Maintain
 * a running window sum; emit sum / k each step. Each transition costs O(1).
 *
 * Time: O(n). Space: O(n - k + 1) for the output.
 */
public class Q02_AverageOfSubarrays {

    public static double[] averages(int[] nums, int k) {
        double[] res = new double[nums.length - k + 1];

        // Seed the first window's sum.
        double sum = 0;
        for (int i = 0; i < k; i++) sum += nums[i];
        res[0] = sum / k;

        // Slide. Each step: add the entering element, drop the leaving one.
        for (int i = k; i < nums.length; i++) {
            sum += nums[i] - nums[i - k];
            res[i - k + 1] = sum / k;
        }

        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(averages(new int[]{1, 3, 2, 6, -1, 4, 1, 8, 2}, 5)));
        // [2.2, 2.8, 2.4, 3.6, 2.8]
    }
}
