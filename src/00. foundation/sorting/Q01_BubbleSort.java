package dsa.foundation.sorting;

import java.util.Arrays;

/**
 * Bubble Sort: compare each adjacent pair and swap if out of order. After
 * one full pass the largest element has "bubbled" to the rightmost slot.
 * Repeat with one fewer trailing element each pass.
 *
 * Time: O(n^2) average and worst, O(n) best (already sorted, exits early).
 * Space: O(1) — sorts in place.
 */
public class Q01_BubbleSort {

    public static void sort(int[] arr) {
        int n = arr.length;

        // Outer loop runs up to n-1 passes. After pass i, the i+1 largest
        // values are guaranteed to be in their final positions at the right
        // end, so the inner loop can stop n-i-1 elements before the end.
        for (int i = 0; i < n - 1; i++) {
            // Track whether anything got swapped this pass. If nothing did,
            // the array is already sorted and we can bail out — this is what
            // makes the best case O(n) instead of O(n^2).
            boolean swapped = false;

            // Compare each adjacent pair within the unsorted prefix.
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Out of order → swap to push the larger value rightward.
                    int t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                    swapped = true;
                }
            }

            // No swaps in this pass → array is sorted, short-circuit.
            if (!swapped) break;
        }
    }

    public static void main(String[] args) {
        int[] arr = {8, 2, 5, 3, 7, 1, 9, 6};
        sort(arr);
        System.out.println(Arrays.toString(arr));  // [1, 2, 3, 5, 6, 7, 8, 9]
    }
}
