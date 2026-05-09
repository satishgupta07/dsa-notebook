package dsa.hashtables;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 217 - Contains Duplicate.
 *
 * Problem: Return true if any value appears at least twice in the array,
 * false if every element is distinct.
 *
 * Approach: Walk the array once, keeping a HashSet of values seen so far.
 * `set.add(x)` returns false the first time it sees a duplicate, which is
 * our cue to short-circuit and return true.
 *
 * Time: O(n) — at most n constant-time set operations.
 * Space: O(n) — set stores up to n distinct values in the worst case.
 */
public class Q02_ContainsDuplicate {

    public static boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int n : nums) {
            // add() returns false if `n` was already in the set.
            if (!seen.add(n)) return true;
        }

        return false;
    }

    public static void main(String[] args) {
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 1}));  // true
        System.out.println(containsDuplicate(new int[]{1, 2, 3, 4}));  // false
    }
}
