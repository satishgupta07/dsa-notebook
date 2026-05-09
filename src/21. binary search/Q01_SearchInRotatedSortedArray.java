package dsa.binarysearch;

/**
 * LeetCode 33 - Search in Rotated Sorted Array.
 *
 * Problem: An ascending sorted array was rotated at some unknown pivot,
 * then a target is given. Return the target's index (or -1) in O(log n).
 *
 * Approach: Modified binary search. At every step, at least ONE of the
 * two halves [lo, mid] or [mid, hi] is fully sorted (the rotation pivot
 * can only sit in one half). Use that sorted half:
 *   - If the target lies WITHIN the sorted half's range, narrow the
 *     search to that half.
 *   - Otherwise, narrow to the other half.
 *
 * Time: O(log n). Space: O(1).
 */
public class Q01_SearchInRotatedSortedArray {

    public static int search(int[] nums, int target) {
        int lo = 0;
        int hi = nums.length - 1;

        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] == target) return mid;

            // Determine which half is sorted by comparing endpoints.
            if (nums[lo] <= nums[mid]) {
                // Left half [lo..mid] is sorted.
                if (nums[lo] <= target && target < nums[mid]) {
                    // Target lies within the sorted left half — narrow to it.
                    hi = mid - 1;
                } else {
                    // Otherwise the target (if any) is in the right half.
                    lo = mid + 1;
                }
            } else {
                // Right half [mid..hi] is sorted.
                if (nums[mid] < target && target <= nums[hi]) {
                    // Target is in the sorted right half.
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        System.out.println(search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));   // 4
        System.out.println(search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3));   // -1
        System.out.println(search(new int[]{1}, 0));                     // -1
    }
}
