package dsa.foundation.searching;

/**
 * LeetCode 704 - Binary Search.
 *
 * Problem: Given a sorted array of distinct integers and a target, return
 * the target's index, or -1 if not present.
 *
 * Approach: Maintain a search range [lo, hi]. Inspect the middle element;
 * if it equals the target we're done. If the middle is too small, the
 * target (if present) must be in the right half — discard the left half.
 * Otherwise discard the right half. Each step halves the range.
 *
 * Time: O(log n). Space: O(1).
 */
public class Q01_BinarySearch {

    public static int search(int[] arr, int target) {
        int lo = 0;
        int hi = arr.length - 1;

        // Continue while the search range is non-empty.
        while (lo <= hi) {
            // Equivalent to (lo + hi) / 2 but immune to overflow when both
            // lo and hi are large (sum could exceed Integer.MAX_VALUE).
            int mid = lo + (hi - lo) / 2;

            if (arr[mid] == target) {
                return mid;  // exact hit
            } else if (arr[mid] < target) {
                // Target must be greater than mid → search the right half.
                lo = mid + 1;
            } else {
                // Target must be less than mid → search the left half.
                hi = mid - 1;
            }
        }

        // Range collapsed without finding the target.
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 6, 7, 9, 12, 15, 17, 18};
        System.out.println(search(arr, 9));   // 5
        System.out.println(search(arr, 10));  // -1
    }
}
