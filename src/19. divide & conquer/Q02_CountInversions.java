package dsa.divideconquer;

/**
 * Count Inversions (sourced from CPP-Programs/21.Sorting/countInversion.cpp,
 * ported to Java).
 *
 * Problem: An "inversion" is a pair (i, j) with i < j but arr[i] > arr[j].
 * Count the total number of inversions in the array.
 *
 * Naive: O(n^2) by brute-force pair checking.
 *
 * Approach: Modified merge sort. While merging two sorted halves, every
 * time we pick an element from the RIGHT half before exhausting the left,
 * every remaining element on the left forms an inversion with that right
 * element. Accumulate (mid - i + 1) inversions per such event.
 *
 * Time: O(n log n). Space: O(n) for the merge buffer.
 */
public class Q02_CountInversions {

    public static long countInversions(int[] arr) {
        int[] aux = new int[arr.length];
        return mergeSort(arr, aux, 0, arr.length - 1);
    }

    private static long mergeSort(int[] arr, int[] aux, int lo, int hi) {
        if (lo >= hi) return 0;

        int mid = lo + (hi - lo) / 2;
        long count = 0;

        // Inversions inside the left half + inside the right half...
        count += mergeSort(arr, aux, lo, mid);
        count += mergeSort(arr, aux, mid + 1, hi);
        // ...plus inversions where one element is from each side.
        count += merge(arr, aux, lo, mid, hi);

        return count;
    }

    private static long merge(int[] arr, int[] aux, int lo, int mid, int hi) {
        // Snapshot the range we're merging into the auxiliary buffer.
        for (int k = lo; k <= hi; k++) aux[k] = arr[k];

        int i = lo;          // pointer into the (sorted) left half
        int j = mid + 1;     // pointer into the (sorted) right half
        int k = lo;          // write cursor back into arr
        long count = 0;

        while (i <= mid && j <= hi) {
            if (aux[i] <= aux[j]) {
                arr[k++] = aux[i++];
            } else {
                // aux[j] is smaller — every remaining element of the left
                // half (aux[i..mid]) is greater than aux[j], so each forms
                // an inversion with it.
                arr[k++] = aux[j++];
                count += (mid - i + 1);
            }
        }

        // Drain whichever side still has elements (no further inversions
        // are introduced).
        while (i <= mid) arr[k++] = aux[i++];
        while (j <= hi)  arr[k++] = aux[j++];

        return count;
    }

    public static void main(String[] args) {
        System.out.println(countInversions(new int[]{2, 4, 1, 3, 5}));   // 3
        System.out.println(countInversions(new int[]{5, 4, 3, 2, 1}));   // 10
        System.out.println(countInversions(new int[]{1, 2, 3, 4, 5}));   // 0
    }
}
