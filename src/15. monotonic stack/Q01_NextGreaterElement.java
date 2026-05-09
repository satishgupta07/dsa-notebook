package dsa.monotonicstack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Problem: For each index i, find the next element to its RIGHT that is
 * strictly greater than nums[i]. If none exists, output -1.
 *
 * This is the canonical "next greater element" template. LeetCode 496
 * wraps it in a query-array API, and LeetCode 503 extends it with a
 * circular wrap.
 *
 * Approach: Right-to-left sweep with a decreasing monotonic stack of
 * VALUES. At each step:
 *   1. Pop everything on the stack that is ≤ nums[i] — those values can
 *      never be the "next greater" for any earlier index, because nums[i]
 *      sits between them and any future earlier index and is at least as
 *      large.
 *   2. The stack's top (if any) is the answer for i — it's the closest
 *      value to the right that's strictly greater than nums[i].
 *   3. Push nums[i] for use by indices to its left.
 *
 * Time: O(n) — every element is pushed and popped at most once.
 * Space: O(n) for the stack and result.
 */
public class Q01_NextGreaterElement {

    public static int[] nextGreater(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = n - 1; i >= 0; i--) {
            // Pop values that aren't strictly greater than nums[i].
            // They're shadowed by nums[i] for everyone to the left.
            while (!stack.isEmpty() && stack.peek() <= nums[i]) {
                stack.pop();
            }

            // Stack top, if present, is the next greater for i.
            res[i] = stack.isEmpty() ? -1 : stack.peek();

            // nums[i] is now a candidate next-greater for indices left of i.
            stack.push(nums[i]);
        }

        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(nextGreater(new int[]{2, 1, 2, 4, 3})));
        // [4, 2, 4, -1, -1]
    }
}
