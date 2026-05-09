package dsa.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 77 - Combinations.
 *
 * Problem: Given two integers n and k, return all possible combinations
 * of k numbers chosen from the range [1, n].
 *
 * Approach: Standard "choose k items in increasing order" backtracking.
 * Maintain a `start` cursor: at each level, only consider numbers ≥ start
 * to guarantee combinations come out in ascending order (which also
 * eliminates duplicates of the same subset in different orders).
 *
 * Pruning: stop the loop when we couldn't possibly reach size k even by
 * taking everything remaining — i.e. when (n - i + 1) < (k - path.size()).
 *
 * Time: O(C(n, k) * k). Space: O(k) recursion depth.
 */
public class Q02_Combinations {

    public static List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res = new ArrayList<>();
        backtrack(1, n, k, new ArrayList<>(), res);
        return res;
    }

    private static void backtrack(int start, int n, int k, List<Integer> path, List<List<Integer>> res) {
        if (path.size() == k) {
            // Hit the target size — record a snapshot.
            res.add(new ArrayList<>(path));
            return;
        }

        // Pruning bound: largest start value that still leaves enough room
        // to fill the remaining slots is n - (k - path.size()) + 1.
        int limit = n - (k - path.size()) + 1;

        for (int i = start; i <= limit; i++) {
            path.add(i);                       // choose
            backtrack(i + 1, n, k, path, res); // explore (use i + 1 to keep ascending)
            path.remove(path.size() - 1);      // unchoose
        }
    }

    public static void main(String[] args) {
        System.out.println(combine(4, 2));
        // [[1,2],[1,3],[1,4],[2,3],[2,4],[3,4]]
    }
}
