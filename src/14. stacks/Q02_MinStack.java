package dsa.stacks;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 155 - Min Stack.
 *
 * Problem: Design a stack that supports push, pop, top, and getMin all in
 * O(1) time.
 *
 * Approach: Two stacks running in lockstep.
 *   values — the regular stack of pushed elements.
 *   mins   — at each level, stores the minimum of values seen so far up
 *            to that level.
 * On push, peek mins and store min(x, currentMin) — that way mins.peek()
 * is always the running minimum of values currently on the stack. On pop,
 * pop both stacks together.
 *
 * Why this works: pop only removes the top element, so the minimum of
 * "everything below the top" hasn't changed — it's exactly the previous
 * mins entry, which is still there.
 *
 * Time: O(1) per operation. Space: O(n) — proportional to current size.
 */
public class Q02_MinStack {

    private final Deque<Integer> values = new ArrayDeque<>();
    private final Deque<Integer> mins = new ArrayDeque<>();

    public void push(int x) {
        values.push(x);
        // The new running min is x itself if the stack was empty,
        // otherwise the smaller of x and the previous running min.
        mins.push(mins.isEmpty() ? x : Math.min(x, mins.peek()));
    }

    public void pop() {
        // Pop both in lockstep so mins.peek() still tracks the minimum
        // of whatever values remain.
        values.pop();
        mins.pop();
    }

    public int top() {
        return values.peek();
    }

    public int getMin() {
        return mins.peek();
    }

    public static void main(String[] args) {
        Q02_MinStack s = new Q02_MinStack();
        s.push(-2);
        s.push(0);
        s.push(-3);
        System.out.println(s.getMin());  // -3
        s.pop();
        System.out.println(s.top());     // 0
        System.out.println(s.getMin());  // -2
    }
}
