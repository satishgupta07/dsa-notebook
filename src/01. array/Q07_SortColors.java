package dsa.arrays;

import java.util.Arrays;

/**
 * LeetCode 75 - Sort Colors.
 *
 * Problem: Sort an array containing only 0, 1, and 2 in place — without
 * using the library sort. Classic Dutch National Flag problem.
 *
 * Approach: Three pointers.
 *   - low  : everything strictly left of `low` is already 0
 *   - mid  : the current element under inspection
 *   - high : everything strictly right of `high` is already 2
 * Walk `mid` rightward. On 0 → swap with `low` and advance both. On 1 →
 * just advance mid. On 2 → swap with `high` and pull `high` left (mid
 * stays put because the swapped-in value is unprocessed).
 *
 * Time: O(n) — single pass. Space: O(1).
 */
public class Q07_SortColors {

    public static void sortColors(int[] nums) {
        int low = 0;                     // boundary of the 0s region
        int mid = 0;                     // current cursor
        int high = nums.length - 1;      // boundary of the 2s region

        // Process every element exactly once. The loop terminates when
        // mid passes high — by that point everything is partitioned.
        while (mid <= high) {
            if (nums[mid] == 0) {
                // Push the 0 into the 0s region; both pointers advance
                // because nums[low] before the swap was either 0 or 1
                // (already processed, safe to step past).
                swap(nums, low++, mid++);
            } else if (nums[mid] == 1) {
                // 1 belongs in the middle region — leave it where it is.
                mid++;
            } else {
                // nums[mid] == 2. Swap it to the back. Don't advance mid:
                // the value we just pulled from `high` hasn't been seen yet.
                swap(nums, mid, high--);
            }
        }
    }

    private static void swap(int[] arr, int i, int j) {
        int t = arr[i];
        arr[i] = arr[j];
        arr[j] = t;
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 1, 0, 1, 2, 1, 2, 0, 0, 0, 1};
        sortColors(arr);
        System.out.println(Arrays.toString(arr));  // [0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2]
    }
}
