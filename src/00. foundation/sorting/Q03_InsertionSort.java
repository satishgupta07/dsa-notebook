package dsa.foundation.sorting;

import java.util.Arrays;

/**
 * Insertion Sort: maintain a sorted prefix arr[0..i-1]. For each new element
 * arr[i], shift larger elements one slot to the right and drop arr[i] into
 * the resulting gap. Used as a sub-routine in many production sorts when
 * n is small.
 *
 * Time: O(n^2) worst, O(n) best (already sorted — inner loop never enters).
 * Space: O(1) — sorts in place. Stable.
 */
public class Q03_InsertionSort {

    public static void sort(int[] arr) {
        // i tracks the boundary: arr[0..i-1] is sorted, arr[i..n-1] still
        // needs to be inserted.
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];   // value we're trying to place
            int j = i - 1;      // pointer walking backwards through the sorted prefix

            // Shift each element greater than key one slot to the right,
            // opening a gap at the correct insertion point.
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }

            // j now points to the slot just left of the gap (or -1 if key
            // belongs at the start). Drop key into j+1.
            arr[j + 1] = key;
        }
    }

    public static void main(String[] args) {
        int[] arr = {7, 2, 5, 1, 9, 8, 3};
        sort(arr);
        System.out.println(Arrays.toString(arr));  // [1, 2, 3, 5, 7, 8, 9]
    }
}
