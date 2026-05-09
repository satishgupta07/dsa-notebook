package dsa.binarysearch;

import java.util.Arrays;

/**
 * LeetCode 34 - Find First and Last Position of Element in Sorted Array.
 *
 * Problem: Given a sorted array (with duplicates) and a target, return the
 * starting and ending indices of the target. Return [-1, -1] if not found.
 * Required time: O(log n).
 *
 * Approach: Two binary searches — one biased LEFT (find leftmost target),
 * one biased RIGHT (find rightmost target). When a match is found, don't
 * stop: keep searching the corresponding direction until the range
 * collapses, then return the last recorded match.
 *
 * Time: O(log n). Space: O(1).
 */
public class Q02_FindFirstAndLastPosition {

    public static int[] searchRange(int[] nums, int target) {
        int first = findBound(nums, target, true);
        if (first == -1) return new int[]{-1, -1};
        int last = findBound(nums, target, false);
        return new int[]{first, last};
    }

    /**
     * If `leftBias` is true, returns the leftmost index of `target` (or
     * -1). If false, returns the rightmost index.
     */
    private static int findBound(int[] nums, int target, boolean leftBias) {
        int lo = 0;
        int hi = nums.length - 1;
        int found = -1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] == target) {
                // Record as a candidate, then keep searching the chosen side.
                found = mid;
                if (leftBias) {
                    hi = mid - 1;   // pull toward the left edge
                } else {
                    lo = mid + 1;   // pull toward the right edge
                }
            } else if (nums[mid] < target) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }

        return found;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(searchRange(new int[]{5, 7, 7, 8, 8, 10}, 8)));  // [3, 4]
        System.out.println(Arrays.toString(searchRange(new int[]{5, 7, 7, 8, 8, 10}, 6)));  // [-1, -1]
    }
}
