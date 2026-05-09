package dsa.twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 15 - 3Sum.
 *
 * Problem: Find all unique triplets [a, b, c] in nums such that a + b + c
 * equals zero. The solution set must not contain duplicate triplets.
 *
 * Approach: Sort + fix-one + two-pointer for the rest.
 *   1. Sort nums so we can prune duplicates and use two pointers.
 *   2. For each i, fix nums[i] as the first element of the triplet.
 *   3. Use lo / hi pointers on the suffix to find pairs whose sum equals
 *      -nums[i].
 * Skip duplicates at every level (i, lo, hi) so each unique triplet is
 * recorded exactly once.
 *
 * Time: O(n^2) — sort is O(n log n), inner two-pointer is O(n) per i.
 * Space: O(1) extra (output excluded). Sorting is in place if you allow it.
 */
public class Q02_ThreeSum {

    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {
            // Skip duplicates of the fixed first element so we don't emit
            // the same triplet twice.
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            // Optimisation: once nums[i] > 0, any triplet starting with it
            // sums to a positive value (because the array is sorted).
            if (nums[i] > 0) break;

            int lo = i + 1;
            int hi = nums.length - 1;
            int target = -nums[i];   // we need lo + hi to equal this

            while (lo < hi) {
                int sum = nums[lo] + nums[hi];

                if (sum == target) {
                    // Found a triplet — record it.
                    res.add(Arrays.asList(nums[i], nums[lo], nums[hi]));
                    // Walk past duplicates of nums[lo] and nums[hi] to
                    // avoid emitting the same triplet again.
                    while (lo < hi && nums[lo] == nums[lo + 1]) lo++;
                    while (lo < hi && nums[hi] == nums[hi - 1]) hi--;
                    lo++;
                    hi--;
                } else if (sum < target) {
                    lo++;            // need a larger sum → bigger left
                } else {
                    hi--;            // need a smaller sum → smaller right
                }
            }
        }

        return res;
    }

    public static void main(String[] args) {
        System.out.println(threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
        // [[-1, -1, 2], [-1, 0, 1]]
    }
}
