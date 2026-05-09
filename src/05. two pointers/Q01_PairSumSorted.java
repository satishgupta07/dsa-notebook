package dsa.twopointers;

import java.util.Arrays;

/**
 * LeetCode 167 - Two Sum II - Input Array Is Sorted.
 *
 * Problem: Given a 1-indexed sorted array and a target, return the indices
 * (1-based) of the two numbers that add up to the target. Exactly one
 * solution exists, and the same element may not be used twice.
 *
 * Approach: Two pointers from the ends. Because the array is sorted, the
 * sum of the current pair tells us which side to move:
 *   sum < target → low element is too small, advance lo
 *   sum > target → high element is too large, retreat hi
 *   sum == target → found it
 *
 * Time: O(n). Space: O(1).
 */
public class Q01_PairSumSorted {

    public static int[] twoSum(int[] numbers, int target) {
        int lo = 0;
        int hi = numbers.length - 1;

        while (lo < hi) {
            int sum = numbers[lo] + numbers[hi];

            if (sum == target) {
                // LC 167 expects 1-based indices, so add 1 to each.
                return new int[]{lo + 1, hi + 1};
            } else if (sum < target) {
                // We need a larger sum → bigger left element.
                lo++;
            } else {
                // We need a smaller sum → smaller right element.
                hi--;
            }
        }

        // Problem guarantees a solution; defensive fallback.
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));   // [1, 2]
        System.out.println(Arrays.toString(twoSum(new int[]{2, 3, 4}, 6)));         // [1, 3]
        System.out.println(Arrays.toString(twoSum(new int[]{-1, 0}, -1)));          // [1, 2]
    }
}
