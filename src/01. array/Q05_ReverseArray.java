package dsa.arrays;

import java.util.Arrays;

/**
 * Reverse an int[] in place (the char[] equivalent is LeetCode 344 - Reverse
 * String, which uses the same two-pointer technique).
 *
 * Approach: Two pointers — one at each end. Swap and converge toward the
 * middle. When they meet (or cross) we're done.
 *
 * Time: O(n/2) → O(n). Space: O(1).
 */
public class Q05_ReverseArray {

    public static void reverse(int[] arr) {
        int i = 0;                  // walks rightward from the start
        int j = arr.length - 1;     // walks leftward from the end

        // Stop when pointers meet (odd length) or cross (even length).
        while (i < j) {
            // Swap arr[i] and arr[j].
            int t = arr[i];
            arr[i++] = arr[j];
            arr[j--] = t;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        reverse(arr);
        System.out.println(Arrays.toString(arr));  // [5, 4, 3, 2, 1]
    }
}
