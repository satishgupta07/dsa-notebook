package dsa.foundation.sorting;

import java.util.Arrays;

/**
 * Merge Sort: split the array in half, sort each half recursively, then
 * merge the two sorted halves with a linear two-pointer walk.
 *
 * Tested by LeetCode 912 - Sort an Array. Stable, predictable O(n log n).
 *
 * Time: O(n log n) for every input — log n levels of recursion, each
 * doing O(n) total work across all sub-arrays.
 * Space: O(n) for the auxiliary buffers used during merging plus O(log n)
 * recursion stack.
 */
public class Q04_MergeSort {

    public static int[] mergeSort(int[] arr) {
        // Base case: a 0- or 1-element array is already sorted.
        if (arr.length <= 1) return arr;

        // Split the array into two roughly equal halves.
        int mid = arr.length / 2;
        int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));

        // Combine the two sorted halves into a single sorted array.
        return merge(left, right);
    }

    private static int[] merge(int[] a, int[] b) {
        int[] res = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;

        // Walk both sorted arrays in tandem, copying the smaller head into
        // the output. After this loop, at most one input still has elements.
        while (i < a.length && j < b.length) {
            res[k++] = a[i] <= b[j] ? a[i++] : b[j++];
            // Note: <= preserves stability — equal elements from `a` come
            // out before equal elements from `b`.
        }

        // Drain whichever side still has unprocessed elements. Only one of
        // these two while loops will actually execute.
        while (i < a.length) res[k++] = a[i++];
        while (j < b.length) res[k++] = b[j++];

        return res;
    }

    public static void main(String[] args) {
        int[] arr = {6, 2, 4, 1, 8, 3};
        System.out.println(Arrays.toString(mergeSort(arr)));  // [1, 2, 3, 4, 6, 8]
    }
}
