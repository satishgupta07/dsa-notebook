package dsa.advancedsorting;

import java.util.Arrays;

/**
 * LeetCode 280 - Wiggle Sort.
 *
 * Problem: Reorder the array so that nums[0] ≤ nums[1] ≥ nums[2] ≤ nums[3]
 * ≥ ... — i.e. up-down-up-down.
 *
 * Approach: One pass with a parity-based local fix-up. Scan left-to-right;
 * at each index i, ensure the relation with the previous element is
 * correct based on whether i is odd (≥) or even (≤). If not, swap with
 * the previous element. This local fix never breaks an earlier-correct
 * relation because we only swap into a position whose "wanted" inequality
 * is already satisfied by the swap itself.
 *
 * (Sourced/inspired by CPP-Programs/21.Sorting/waveSort.cpp.)
 *
 * Time: O(n). Space: O(1).
 */
public class Q03_WiggleSort {

    public static void wiggleSort(int[] nums) {
        for (int i = 1; i < nums.length; i++) {
            // For odd i, want nums[i-1] ≤ nums[i]. If broken, swap.
            // For even i, want nums[i-1] ≥ nums[i]. If broken, swap.
            boolean shouldGoUp = (i % 2 == 1);
            if (shouldGoUp ? nums[i - 1] > nums[i] : nums[i - 1] < nums[i]) {
                int t = nums[i - 1];
                nums[i - 1] = nums[i];
                nums[i] = t;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 2, 1, 6, 4};
        wiggleSort(arr);
        System.out.println(Arrays.toString(arr));  // e.g. [3, 5, 1, 6, 2, 4]
    }
}
