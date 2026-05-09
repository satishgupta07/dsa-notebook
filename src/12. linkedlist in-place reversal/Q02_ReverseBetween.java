package dsa.linkedlistreversal;

/**
 * LeetCode 92 - Reverse Linked List II.
 *
 * Problem: Given the head of a singly linked list and integers left, right
 * (1-indexed, with left ≤ right), reverse the nodes between positions
 * left and right (inclusive) and return the modified head.
 *
 * Approach: "Splice forward" — also called the head-insertion trick.
 *   1. Walk to the node `pre` immediately BEFORE position left.
 *   2. Let `curr = pre.next` (the first node of the segment to reverse).
 *      Throughout the rewire, `curr` stays put; we keep moving the node
 *      AFTER curr to the front of the segment.
 *   3. Repeat (right - left) times: take next = curr.next, splice it out,
 *      and re-insert it right after pre. Each iteration the segment grows
 *      by one node at the front and shrinks at the back, ending up
 *      reversed.
 *
 * Why a dummy node: it lets `pre` exist even when left == 1 (no real
 * predecessor) — the dummy plays that role.
 *
 * Time: O(n) worst case (single pass). Space: O(1).
 */
public class Q02_ReverseBetween {

    public static ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode pre = dummy;

        // Walk pre to the node right before position `left`. After this
        // loop pre.next is the first node of the segment to reverse.
        for (int i = 1; i < left; i++) {
            pre = pre.next;
        }

        // curr is the first node of the segment. It stays in its slot the
        // whole time; we keep stealing its next neighbour and inserting
        // that neighbour right after `pre`.
        ListNode curr = pre.next;

        for (int i = 0; i < right - left; i++) {
            ListNode next = curr.next;       // node we're about to relocate
            curr.next = next.next;           // detach `next` from its current spot
            next.next = pre.next;            // splice `next` to the front of the segment
            pre.next = next;
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode head = ListNode.fromArray(1, 2, 3, 4, 5);
        System.out.println(ListNode.toString(reverseBetween(head, 2, 4)));  // [1, 4, 3, 2, 5]
    }
}
