package dsa.arrays;

import java.util.Arrays;

/**
 * LeetCode 189 - Rotate Array.
 *
 * Problem: Rotate the array to the right by k steps in place. Example:
 * [1,2,3,4,5,6,7] with k=3 → [5,6,7,1,2,3,4].
 *
 * Approach: Triple-reverse trick.
 *   1. Reverse the entire array.       [7,6,5,4,3,2,1]
 *   2. Reverse the first k elements.   [5,6,7,4,3,2,1]
 *   3. Reverse the rest.               [5,6,7,1,2,3,4]
 * This works because the rotated array is the suffix of length k followed
 * by the prefix; reversing flips both segments into place.
 *
 * Time: O(n). Space: O(1) — no extra array allocated.
 */
public class Q06_RotateArray {

    public static void rotate(int[] nums, int k) {
        int n = nums.length;
        // Empty array → nothing to rotate. Without this guard, k % 0 below
        // would throw ArithmeticException.
        if (n == 0) return;

        // Normalise k to within [0, n). Rotating by n is a no-op, by n+1
        // is equivalent to rotating by 1, etc.
        k %= n;

        reverse(nums, 0, n - 1);      // step 1: reverse all
        reverse(nums, 0, k - 1);      // step 2: reverse the new prefix of size k
        reverse(nums, k, n - 1);      // step 3: reverse the new suffix
    }

    private static void reverse(int[] arr, int i, int j) {
        // Standard two-pointer in-place reverse on the sub-range [i, j].
        while (i < j) {
            int t = arr[i];
            arr[i++] = arr[j];
            arr[j--] = t;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        rotate(arr, 3);
        System.out.println(Arrays.toString(arr));  // [5, 6, 7, 1, 2, 3, 4]
    }
}
