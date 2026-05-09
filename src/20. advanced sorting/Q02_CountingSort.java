package dsa.advancedsorting;

import java.util.Arrays;

/**
 * Counting Sort (sourced from CPP-Programs/21.Sorting/countSort.cpp,
 * ported to Java).
 *
 * Problem: Sort an integer array whose values are bounded in a small
 * range [0, k].
 *
 * Approach: Tally occurrences of each value into a count[] array, then
 * convert the tallies into prefix counts (count[v] becomes "number of
 * values ≤ v"). Walking the input array right-to-left and using the
 * prefix counts as output positions yields a stable sort.
 *
 * Time: O(n + k). Space: O(n + k). Stable.
 *
 * When to prefer counting sort over comparison sorts: small known range,
 * non-negative integer keys, and when k is O(n). Used as a building block
 * inside Radix Sort.
 */
public class Q02_CountingSort {

    public static void sort(int[] arr) {
        if (arr.length == 0) return;

        // Find the value range so the count array can be sized exactly.
        int max = arr[0];
        for (int v : arr) if (v > max) max = v;

        int[] count = new int[max + 1];

        // Tally: count[v] = number of occurrences of v in arr.
        for (int v : arr) count[v]++;

        // Prefix sums: count[v] becomes the number of elements ≤ v. This
        // is the position-just-past-the-last-v in the output.
        for (int i = 1; i <= max; i++) count[i] += count[i - 1];

        int[] output = new int[arr.length];

        // Build output right-to-left to keep the sort stable: we decrement
        // count[v] before placing, so equal elements preserve their input
        // order.
        for (int i = arr.length - 1; i >= 0; i--) {
            int v = arr[i];
            output[--count[v]] = v;
        }

        // Copy back into the input array.
        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 3, 4, 1, 6, 4, 3};
        sort(arr);
        System.out.println(Arrays.toString(arr));  // [1, 1, 2, 3, 3, 3, 4, 4, 6]
    }
}
