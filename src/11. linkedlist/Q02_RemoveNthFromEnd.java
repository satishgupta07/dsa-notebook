package dsa.linkedlist;

/**
 * LeetCode 19 - Remove Nth Node From End of List.
 *
 * Problem: Given the head of a linked list, remove the n-th node from the
 * end and return the head. Solve in one pass.
 *
 * Approach: Two pointers spaced n + 1 apart.
 *   - Start both at a dummy node placed before head.
 *   - Advance `lead` n + 1 steps so it leads `trail` by n + 1.
 *   - Walk both until `lead` falls off the list (becomes null). At that
 *     point `trail` sits exactly on the node BEFORE the target — so we
 *     can splice the target out with `trail.next = trail.next.next`.
 *
 * Why a dummy node: it makes "remove the head" (n == length) work without
 * a special case — `trail` ends up on the dummy and we splice as usual.
 *
 * Time: O(L). Space: O(1).
 */
public class Q02_RemoveNthFromEnd {

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0, head);
        ListNode lead = dummy;
        ListNode trail = dummy;

        // Advance `lead` by n + 1 steps. Now lead is n + 1 nodes ahead of
        // trail. (When lead reaches null, trail will be on the
        // node-before-the-target.)
        for (int i = 0; i <= n; i++) {
            lead = lead.next;
        }

        // Walk both until lead runs off the end.
        while (lead != null) {
            lead = lead.next;
            trail = trail.next;
        }

        // Splice out trail.next (the target).
        trail.next = trail.next.next;

        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode head = ListNode.fromArray(1, 2, 3, 4, 5);
        System.out.println(ListNode.toString(removeNthFromEnd(head, 2)));  // [1, 2, 3, 5]

        head = ListNode.fromArray(1);
        System.out.println(ListNode.toString(removeNthFromEnd(head, 1)));  // []
    }
}
