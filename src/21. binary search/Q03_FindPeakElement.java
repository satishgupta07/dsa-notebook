package dsa.binarysearch;

/**
 * LeetCode 162 - Find Peak Element.
 *
 * Problem: A "peak" is an element strictly greater than its neighbours.
 * Given an array where nums[i] != nums[i + 1], return the index of any
 * peak. May assume nums[-1] = nums[n] = -∞. Required: O(log n).
 *
 * Approach: Binary search on the SLOPE.
 *   - At index mid, look at nums[mid] vs nums[mid + 1].
 *   - If nums[mid] < nums[mid + 1], we're on an upward slope — a peak
 *     must exist somewhere to the right (boundary acts as -∞). Move lo.
 *   - Otherwise we're on a downward slope (or peak) — a peak must exist
 *     at or to the left of mid. Move hi.
 *   - When lo == hi, that's the peak.
 *
 * Time: O(log n). Space: O(1).
 */
public class Q03_FindPeakElement {

    public static int findPeakElement(int[] nums) {
        int lo = 0;
        int hi = nums.length - 1;

        // Maintain the invariant: a peak exists somewhere in nums[lo..hi].
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;

            if (nums[mid] < nums[mid + 1]) {
                // Upward slope at mid → a peak must exist to the right.
                // Note: we exclude mid because mid is not a peak (it's
                // less than mid+1).
                lo = mid + 1;
            } else {
                // Downward slope (or already a peak) at mid → a peak
                // exists at or to the left of mid (mid included).
                hi = mid;
            }
        }

        // lo == hi — they've converged on the peak.
        return lo;
    }

    public static void main(String[] args) {
        System.out.println(findPeakElement(new int[]{1, 2, 3, 1}));         // 2
        System.out.println(findPeakElement(new int[]{1, 2, 1, 3, 5, 6, 4})); // 5 (or 1)
    }
}
