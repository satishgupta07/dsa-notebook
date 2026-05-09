package dsa.recursion;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 78 - Subsets.
 *
 * Problem: Given an integer array nums of unique elements, return all
 * possible subsets (the power set). The result must not contain duplicate
 * subsets; subsets may be returned in any order.
 *
 * Approach: Backtracking. Walk the indices 0..n-1; at each level we
 * RECORD the current path (which is a valid subset on its own — including
 * the empty set when nothing has been chosen yet) and then explore every
 * "what if I add nums[j] next?" branch.
 *
 * Pattern: choose → recurse → unchoose.
 *   - Add nums[j] to path.
 *   - Recurse with i = j + 1 (next position to consider).
 *   - Remove nums[j] (backtrack) so the next loop iteration starts clean.
 *
 * Time: O(n * 2^n) — there are 2^n subsets and copying each takes O(n).
 * Space: O(n) recursion depth (the path itself is the only mutable scratch).
 */
public class Q04_Subsets {

    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(nums, 0, new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(int[] nums, int i, List<Integer> path, List<List<Integer>> res) {
        // Every entry into this method represents a valid subset — record it.
        // (Copy `path` since we'll keep mutating it.)
        res.add(new ArrayList<>(path));

        // Try extending with every element at index ≥ i. Constraining to
        // indices ≥ i prevents permutations of the same subset.
        for (int j = i; j < nums.length; j++) {
            path.add(nums[j]);                          // choose
            backtrack(nums, j + 1, path, res);          // explore
            path.remove(path.size() - 1);               // unchoose
        }
    }

    public static void main(String[] args) {
        System.out.println(subsets(new int[]{1, 2, 3}));
        // [[], [1], [1, 2], [1, 2, 3], [1, 3], [2], [2, 3], [3]]
    }
}
