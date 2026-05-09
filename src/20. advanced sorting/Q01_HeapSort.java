package dsa.advancedsorting;

import java.util.Arrays;

/**
 * Heap Sort: build a max-heap in place, then repeatedly swap the root
 * (largest) with the last unsorted slot and shrink the heap.
 *
 * Tested by LeetCode 912 - Sort an Array. The sort is in place and runs
 * in O(n log n) for every input — Heap Sort's main edge over Quick Sort
 * is its worst-case guarantee.
 *
 * Approach:
 *   1. Heapify: starting from the last non-leaf and walking up, sift each
 *      node down so the array satisfies the max-heap property
 *      (arr[parent] ≥ arr[children]).
 *   2. Sort: swap arr[0] (current max) with arr[end], decrement end, then
 *      sift the new root down to restore the heap property on the
 *      shrunken prefix. After n-1 such swaps the array is fully sorted.
 *
 * Time: O(n log n). Space: O(1) extra. Not stable.
 */
public class Q01_HeapSort {

    public static void sort(int[] arr) {
        int n = arr.length;

        // Step 1 — heapify. Start at the last non-leaf (n/2 - 1) and walk
        // up to the root, sifting each subtree into a valid max-heap.
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(arr, i, n);
        }

        // Step 2 — repeatedly extract the max. arr[0..end] is the active
        // heap; arr[end+1..n-1] is the sorted suffix.
        for (int end = n - 1; end > 0; end--) {
            // Move current max to its final position at the back.
            int t = arr[0];
            arr[0] = arr[end];
            arr[end] = t;

            // Restore the heap property on the (now smaller) prefix.
            siftDown(arr, 0, end);
        }
    }

    /**
     * Push arr[i] downward in the heap arr[0..size-1] until the max-heap
     * property holds. Used both for initial heapify and for restoring the
     * heap after extracting the root.
     */
    private static void siftDown(int[] arr, int i, int size) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int largest = i;

            // Find the largest among the node and its (up to two) children.
            if (left < size && arr[left] > arr[largest])  largest = left;
            if (right < size && arr[right] > arr[largest]) largest = right;

            // If the node is already the largest, the heap property holds.
            if (largest == i) return;

            // Otherwise swap with the larger child and continue sifting.
            int t = arr[i];
            arr[i] = arr[largest];
            arr[largest] = t;
            i = largest;
        }
    }

    public static void main(String[] args) {
        int[] arr = {5, 2, 8, 1, 9, 3, 7, 4, 6};
        sort(arr);
        System.out.println(Arrays.toString(arr));  // [1, 2, 3, 4, 5, 6, 7, 8, 9]
    }
}
