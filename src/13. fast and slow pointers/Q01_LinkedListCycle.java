package dsa.fastslow;

/**
 * LeetCode 141 - Linked List Cycle.
 *
 * Problem: Given the head of a singly linked list, return true if there is
 * a cycle in the list, false otherwise.
 *
 * Approach: Floyd's Tortoise and Hare.
 *   - slow advances one node per step.
 *   - fast advances two nodes per step.
 * If the list is acyclic, fast will eventually walk off the end (hit null).
 * If there is a cycle, fast cannot escape it; meanwhile slow enters the
 * cycle and fast laps slow within at most one cycle length — at which
 * point they reference the same node.
 *
 * The "fast laps slow" claim: once both pointers are inside the cycle, the
 * gap (fast - slow, mod cycle length) decreases by 1 each step, so they
 * collide in at most cycleLength iterations.
 *
 * Time: O(n). Space: O(1).
 */
public class Q01_LinkedListCycle {

    public static boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Loop while fast can still take two steps. If fast or fast.next
        // is null, we've fallen off the end → no cycle.
        while (fast != null && fast.next != null) {
            slow = slow.next;          // 1 step
            fast = fast.next.next;     // 2 steps

            // Reference equality — same node, not just same value.
            if (slow == fast) return true;
        }

        return false;
    }

    public static void main(String[] args) {
        // Build 3 -> 2 -> 0 -> -4 -> (back to node "2"), forming a cycle.
        ListNode head = ListNode.fromArray(3, 2, 0, -4);
        ListNode tail = head;
        while (tail.next != null) tail = tail.next;
        tail.next = head.next;   // cycle back to the second node

        System.out.println(hasCycle(head));                          // true
        System.out.println(hasCycle(ListNode.fromArray(1, 2, 3)));   // false
    }
}
