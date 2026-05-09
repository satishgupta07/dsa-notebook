package dsa.arrays;

import java.util.HashMap;
import java.util.Arrays;

/**
 * LeetCode 1 - Two Sum.
 *
 * Problem: Given an array of integers and a target, return indices of two
 * numbers that add up to the target. Each input has exactly one solution
 * and you may not use the same element twice.
 *
 * Approach: Walk the array once. For each element x at index i, the partner
 * we're looking for is target - x. Keep a HashMap<value, index> of elements
 * we've already seen — if the partner is in the map, we have our answer.
 *
 * Time: O(n) — single pass with O(1) average HashMap operations.
 * Space: O(n) — at most n entries in the map.
 */
public class Q01_TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        // value -> earliest index at which it was seen
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            // The number that, paired with nums[i], hits the target.
            int complement = target - nums[i];

            // If the complement was seen earlier, we've found the pair.
            // The earlier index is the partner; i is the current index.
            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i};
            }

            // Otherwise record nums[i] so a future iteration can pair with it.
            map.put(nums[i], i);
        }

        // Problem guarantees a solution; this is just a defensive fallback.
        return new int[]{};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));  // [0, 1]
        System.out.println(Arrays.toString(twoSum(new int[]{3, 2, 4}, 6)));       // [1, 2]
    }
}
