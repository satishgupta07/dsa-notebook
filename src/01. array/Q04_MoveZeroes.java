package dsa.arrays;

import java.util.Arrays;

/**
 * LeetCode 283 - Move Zeroes.
 *
 * Problem: Move all zeroes in the array to the end while preserving the
 * relative order of non-zero elements. Modify the array in place.
 *
 * Approach: Two-pointer write index. First pass copies every non-zero into
 * the next "write" slot, packing them at the front. Second pass fills the
 * tail with zeros.
 *
 * Time: O(n) — at most two passes. Space: O(1).
 */
public class Q04_MoveZeroes {

    public static void moveZeroes(int[] nums) {
        // Slot where the next non-zero value should land.
        int write = 0;

        // Pass 1 — pack non-zeros at the front.
        for (int n : nums) {
            if (n != 0) {
                nums[write++] = n;
            }
        }

        // Pass 2 — anything from `write` onwards must be zero. Note that we
        // can't just assume the trailing values are still the originals;
        // pass 1 may have overwritten them with non-zeros.
        while (write < nums.length) {
            nums[write++] = 0;
        }
    }

    public static void main(String[] args) {
        int[] arr = {1, 9, 8, 4, 0, 0, 2, 7, 0, 6, 0, 9};
        moveZeroes(arr);
        System.out.println(Arrays.toString(arr));  // [1, 9, 8, 4, 2, 7, 6, 9, 0, 0, 0, 0]
    }
}
