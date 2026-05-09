package dsa.recursion;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 509 - Fibonacci Number.
 *
 * Problem: fib(0) = 0, fib(1) = 1, fib(n) = fib(n - 1) + fib(n - 2) for
 * n ≥ 2. Compute fib(n).
 *
 * Approach: Top-down recursion with memoization. Plain recursion is O(2^n)
 * and re-computes the same subproblems exponentially many times. Caching
 * each fib(k) the first time we compute it brings the total work down to
 * O(n) — each value is computed exactly once.
 *
 * (LC will time out plain recursion for n above ~40; the memoized version
 * is comfortably accepted. An iterative O(n) time / O(1) space version is
 * also valid and shown below as a comment.)
 *
 * Time: O(n). Space: O(n) for the memo + O(n) recursion depth.
 */
public class Q02_Fibonacci {

    /** Top-down memoized Q02_Fibonacci. */
    public static int fib(int n) {
        return fib(n, new HashMap<>());
    }

    private static int fib(int n, Map<Integer, Integer> memo) {
        // Base cases: fib(0) = 0, fib(1) = 1.
        if (n < 2) return n;

        // Cache lookup — avoids redundant recomputation of fib(n - 2)
        // along both branches of the call tree.
        Integer cached = memo.get(n);
        if (cached != null) return cached;

        // Recursive case + memoise on the way out.
        int result = fib(n - 1, memo) + fib(n - 2, memo);
        memo.put(n, result);
        return result;
    }

    /*
     * Iterative O(1)-space alternative (often preferred in interviews):
     *
     *   public static int fib(int n) {
     *       if (n < 2) return n;
     *       int prev = 0, curr = 1;
     *       for (int i = 2; i <= n; i++) {
     *           int next = prev + curr;
     *           prev = curr;
     *           curr = next;
     *       }
     *       return curr;
     *   }
     */

    public static void main(String[] args) {
        System.out.println(fib(0));   // 0
        System.out.println(fib(10));  // 55
        System.out.println(fib(15));  // 610
        System.out.println(fib(30));  // 832040
    }
}
