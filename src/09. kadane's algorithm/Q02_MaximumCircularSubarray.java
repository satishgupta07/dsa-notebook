package dsa.kadane;

/**
 * LeetCode 918 - Maximum Sum Circular Subarray.
 *
 * Problem: Given a circular array, find the maximum possible sum of a
 * non-empty contiguous subarray. The subarray may wrap around from the
 * end back to the beginning.
 *
 * Approach: Two cases.
 *   1. The optimal subarray does NOT wrap → standard Kadane gives the
 *      answer (call it nonWrap).
 *   2. The optimal subarray DOES wrap → the wrapped portion is the
 *      complement of a contiguous "middle" subarray that we exclude. The
 *      best wrap sum is therefore total - minSubarray. Finding the minimum
 *      contiguous subarray is equivalent to running Kadane on the negated
 *      array (max of negated == -min of original). Wrap candidate is then
 *      total + kadane(negated).
 * Final answer is the max of those two candidates.
 *
 * Edge case: if every element is negative, total + kadane(negated) == 0
 * (empty middle), but the problem requires a NON-empty subarray. In that
 * case the wrap candidate is invalid — fall back to the non-wrap answer.
 *
 * Time: O(n). Space: O(1).
 */
public class Q02_MaximumCircularSubarray {

    public static int maxCircularSum(int[] nums) {
        // Case 1: regular max subarray on the original array.
        int nonWrap = kadane(nums);

        // Compute total. To avoid mutating the caller's array, we'll
        // compute the minimum subarray sum directly via a "min-Kadane"
        // walk instead of negating in place.
        int total = 0;
        for (int v : nums) total += v;

        // Case 2: wrap-around candidate = total - minSubarraySum.
        // The wrapped portion is "everything outside the minimum middle".
        int minSub = minKadane(nums);
        int wrap = total - minSub;

        // wrap == 0 means the chosen "middle" was the whole array — i.e.
        // every element is negative. Skip the wrap candidate; the answer
        // must be the largest single negative number from non-wrap.
        return wrap == 0 ? nonWrap : Math.max(nonWrap, wrap);
    }

    /** Standard Kadane: min-sum contiguous subarray. */
    private static int minKadane(int[] arr) {
        int curr = arr[0];
        int min = arr[0];
        for (int i = 1; i < arr.length; i++) {
            curr = Math.min(arr[i], curr + arr[i]);
            if (curr < min) min = curr;
        }
        return min;
    }

    private static int kadane(int[] arr) {
        int curr = arr[0];
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            curr = Math.max(arr[i], curr + arr[i]);
            if (curr > max) max = curr;
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(maxCircularSum(new int[]{1, -2, 3, -2}));     // 3
        System.out.println(maxCircularSum(new int[]{5, -3, 5}));         // 10
        System.out.println(maxCircularSum(new int[]{-3, -2, -3}));       // -2
    }
}
