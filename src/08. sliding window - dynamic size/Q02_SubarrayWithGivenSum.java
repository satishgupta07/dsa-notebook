package dsa.slidingwindowdynamic;

import java.util.Arrays;

/**
 * Problem: Given an array of NON-NEGATIVE integers and a target, return
 * [start, end] (inclusive, 0-indexed) of any contiguous subarray summing
 * to target, or [-1, -1] if no such subarray exists.
 *
 * The same expanding/shrinking-window pattern (with a length objective
 * instead of an index pair) solves LeetCode 209 - Minimum Size Subarray Sum.
 *
 * Approach: Expanding/shrinking window. Because every value is ≥ 0:
 *   - Adding a value never decreases the sum,
 *   - Removing a value from the left never increases it.
 * So whenever the running sum overshoots, we can safely shrink from the
 * left until it doesn't, without ever missing a candidate. This monotone
 * structure breaks if negatives are allowed (we'd need a HashMap of prefix
 * sums instead).
 *
 * Time: O(n) — each index is visited by `left` and `right` at most once.
 * Space: O(1).
 */
public class Q02_SubarrayWithGivenSum {

    public static int[] subarraySum(int[] arr, int target) {
        int left = 0;
        int sum = 0;

        for (int right = 0; right < arr.length; right++) {
            // Expand: include the next element in the window.
            sum += arr[right];

            // Shrink while we've overshot. Since all values are
            // non-negative, the sum is monotone in window size — we can
            // safely drop elements from the left until we're back in range.
            while (sum > target && left <= right) {
                sum -= arr[left++];
            }

            // Equality check after shrink: this is the cheapest, since
            // any valid window will be discovered exactly here.
            if (sum == target) {
                return new int[]{left, right};
            }
        }

        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(subarraySum(new int[]{1, 2, 3, 7, 5}, 12)));      // [1, 3]
        System.out.println(Arrays.toString(subarraySum(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, 15)));  // [0, 4]
        System.out.println(Arrays.toString(subarraySum(new int[]{1, 4}, 0)));                // [-1, -1]
    }
}
