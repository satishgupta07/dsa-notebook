package dsa.foundation.sorting;

import java.util.Arrays;

/**
 * Selection Sort: in each pass, scan the unsorted suffix for the minimum
 * element and swap it into the next sorted slot at the front.
 *
 * Time: O(n^2) all cases — even on a sorted array, every pass still scans
 * the suffix to confirm the minimum.
 * Space: O(1) — sorts in place. Performs O(n) swaps which beats Bubble Sort
 * on write-cost-sensitive memory.
 */
public class Q02_SelectionSort {

    public static void sort(int[] arr) {
        int n = arr.length;

        // After pass i, indices 0..i-1 contain the i smallest values in
        // sorted order. We need n-1 passes total — when only one element
        // is left in the unsorted suffix it's already the largest.
        for (int i = 0; i < n - 1; i++) {
            // Assume the first unsorted slot holds the minimum, then look
            // for anything smaller in the rest of the suffix.
            int min = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[min]) {
                    min = j;  // remember the index of the new minimum
                }
            }

            // Swap the discovered minimum into position i. If min == i the
            // swap is a no-op but still cheap (one branch + three writes).
            int t = arr[i];
            arr[i] = arr[min];
            arr[min] = t;
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 5, 10, 2, 15, 9, 7, 18};
        sort(arr);
        System.out.println(Arrays.toString(arr));  // [2, 4, 5, 7, 9, 10, 15, 18]
    }
}
