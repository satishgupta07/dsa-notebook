package dsa.queues;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * LeetCode 239 - Sliding Window Maximum.
 *
 * Problem: For each window of size k slid across nums, return the maximum
 * inside that window.
 *
 * Approach: Monotonic deque of INDICES, decreasing in nums-value from
 * front to back. Invariants maintained at every step:
 *   1. The deque only contains indices inside the current window.
 *   2. The values at those indices are decreasing front → back.
 *
 * For each new index i:
 *   - Drop the front if it has fallen out of the window (front <= i - k).
 *     This is what keeps invariant (1).
 *   - Pop indices off the BACK whose values are ≤ nums[i]. Those values
 *     can never be the window's max while nums[i] is in scope, so they're
 *     useless. This keeps invariant (2).
 *   - Append i. The front of the deque is now the index of the current
 *     window's maximum.
 *
 * Time: O(n) — each index is enqueued and dequeued at most once.
 * Space: O(k) for the deque.
 */
public class Q02_SlidingWindowMaximum {

    public static int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int[] res = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            // Invariant 1: remove indices that have slid out of the window.
            // The window is [i - k + 1, i], so anything ≤ i - k is stale.
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) {
                dq.pollFirst();
            }

            // Invariant 2: drop tail indices whose values are dominated by
            // nums[i] — they will never be the max again while nums[i] is
            // alive in this or any later window that still contains them.
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast();
            }

            // Append i. Both invariants now hold for the window ending at i.
            dq.offerLast(i);

            // Once we've consumed k elements, the front is the window's max.
            if (i >= k - 1) {
                res[i - k + 1] = nums[dq.peekFirst()];
            }
        }

        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3)));
        // [3, 3, 5, 5, 6, 7]
    }
}
