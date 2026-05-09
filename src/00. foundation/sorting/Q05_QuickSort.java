package dsa.foundation.sorting;

import java.util.Arrays;

/**
 * Quick Sort: pick a pivot, partition the array so values smaller than the
 * pivot land on the left and larger on the right, then recurse on each side.
 *
 * Tested by LeetCode 912 - Sort an Array. Average performance is excellent
 * but a poorly-chosen pivot can degrade to O(n^2). Production implementations
 * randomise the pivot or use median-of-three; we use the rightmost element
 * here (Lomuto partitioning) for clarity.
 *
 * Time: O(n log n) average, O(n^2) worst (already-sorted with this pivot).
 * Space: O(log n) average recursion depth, O(n) worst.
 */
public class Q05_QuickSort {

    public static void sort(int[] arr, int lo, int hi) {
        // Base case: empty or single-element subarray is already sorted.
        if (lo >= hi) return;

        // Partition returns the final index of the pivot — to its left
        // everything is < pivot, to its right everything is >= pivot.
        int p = partition(arr, lo, hi);

        // Recurse on the two sides. The pivot itself is in place, so we
        // skip it (lo..p-1 and p+1..hi).
        sort(arr, lo, p - 1);
        sort(arr, p + 1, hi);
    }

    private static int partition(int[] arr, int lo, int hi) {
        // Lomuto scheme: rightmost element is the pivot.
        int pivot = arr[hi];

        // j marks the boundary between "values < pivot" (left of j) and
        // "values >= pivot" (between j and i). It only advances when we
        // commit a small value to the left side.
        int j = lo;

        for (int i = lo; i < hi; i++) {
            if (arr[i] < pivot) {
                // Swap arr[i] into the "small" region by exchanging with
                // arr[j], then push the boundary one step right.
                int t = arr[i];
                arr[i] = arr[j];
                arr[j++] = t;
            }
        }

        // Place the pivot between the two regions by swapping it with the
        // first element of the "large" region (arr[j]).
        int t = arr[j];
        arr[j] = arr[hi];
        arr[hi] = t;

        return j;  // pivot's final resting index
    }

    public static void main(String[] args) {
        int[] arr = {6, 2, 8, 1, 5, 3};
        sort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));  // [1, 2, 3, 5, 6, 8]
    }
}
