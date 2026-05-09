package dsa.recursion;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 46 - Permutations.
 *
 * Problem: Given an array of distinct integers nums, return all possible
 * permutations in any order.
 *
 * Approach: Backtracking with a `used` flag per index. At each level, try
 * every still-unused element as the next one in the permutation.
 *   - When path.size() == nums.length, the permutation is complete: record it.
 *   - Otherwise, for each index i not yet used: mark used, append nums[i],
 *     recurse, then undo (unmark, pop).
 *
 * Why a `used` array instead of removing/inserting from the source: O(1)
 * marking is faster than O(n) list manipulation, and the source array
 * stays untouched.
 *
 * Time: O(n * n!) — there are n! permutations, each of length n to copy.
 * Space: O(n) for `used` and recursion depth.
 */
public class Q05_Permutations {

    public static List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, new boolean[nums.length], new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(int[] nums, boolean[] used, List<Integer> path, List<List<Integer>> res) {
        // Goal reached — full-length permutation, snapshot it into the result.
        if (path.size() == nums.length) {
            res.add(new ArrayList<>(path));
            return;
        }

        // Try every index that hasn't been placed in the current path.
        for (int i = 0; i < nums.length; i++) {
            if (used[i]) continue;          // already in path — skip

            used[i] = true;                 // choose
            path.add(nums[i]);

            backtrack(nums, used, path, res);  // explore

            // Undo so the next loop iteration sees a clean slate.
            path.remove(path.size() - 1);   // unchoose
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        System.out.println(permute(new int[]{1, 2, 3}));
        // [[1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1]]
    }
}
