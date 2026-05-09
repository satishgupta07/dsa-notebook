package dsa.queues;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 232 - Implement Queue using Stacks.
 *
 * Problem: Implement a FIFO queue (push, pop, peek, empty) using only two
 * LIFO stacks. Each operation should be O(1) amortized.
 *
 * Approach: Two-stack queue.
 *   in   — pushes go here directly. Top of `in` is the most-recent value.
 *   out  — pops/peeks read from here. Top of `out` is the OLDEST value
 *          (the queue's front), because draining `in` into `out` reverses
 *          order — what was on top of `in` ends up at the bottom of `out`.
 *
 * Lazy refill: only drain `in` into `out` when `out` is empty. This keeps
 * the average cost O(1): every element gets pushed onto `in` once and
 * onto `out` once over its lifetime — two operations total before it's
 * popped, regardless of interleaving.
 *
 * Time: amortized O(1) per operation. Space: O(n).
 */
public class Q01_QueueUsingStacks {

    private final Deque<Integer> in = new ArrayDeque<>();
    private final Deque<Integer> out = new ArrayDeque<>();

    /** Enqueue. Always cheap because `in` is a plain stack push. */
    public void push(int x) {
        in.push(x);
    }

    /** Dequeue from the front of the queue. */
    public int pop() {
        shiftIfNeeded();
        return out.pop();
    }

    /** Front of the queue (oldest enqueued element still present). */
    public int peek() {
        shiftIfNeeded();
        return out.peek();
    }

    public boolean empty() {
        return in.isEmpty() && out.isEmpty();
    }

    /**
     * Move everything from `in` to `out`, but only if `out` is empty.
     * Draining reverses order — the oldest element on `in` ends up on
     * top of `out`, ready to be peeked or popped.
     */
    private void shiftIfNeeded() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) out.push(in.pop());
        }
    }

    public static void main(String[] args) {
        Q01_QueueUsingStacks q = new Q01_QueueUsingStacks();
        q.push(1);
        q.push(2);
        System.out.println(q.peek());  // 1
        System.out.println(q.pop());   // 1
        System.out.println(q.empty()); // false
    }
}
