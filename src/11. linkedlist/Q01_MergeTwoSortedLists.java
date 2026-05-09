package dsa.linkedlist;

/**
 * LeetCode 21 - Merge Two Sorted Lists.
 *
 * Problem: Given the heads of two sorted linked lists, splice their nodes
 * together into one sorted list. Reuse existing nodes — don't allocate new
 * ones.
 *
 * Approach: Dummy head + tail pointer.
 *   - Compare the current heads of both lists.
 *   - Splice the smaller node onto `tail.next` and advance the chosen list.
 *   - When one list runs out, the other is already sorted — splice its
 *     remainder onto the tail in O(1) (no need to walk).
 *
 * Why a dummy head: it removes the special case for "what is the result
 * head?" — we just return dummy.next at the end.
 *
 * Time: O(n + m). Space: O(1) extra (output reuses existing nodes).
 */
public class Q01_MergeTwoSortedLists {

    public static ListNode mergeTwoLists(ListNode a, ListNode b) {
        // Sentinel — its `next` will be the real head of the merged list.
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        // Standard two-list merge. Equal values: take from `a` first to
        // preserve stability (matches LC's expectations).
        while (a != null && b != null) {
            if (a.val <= b.val) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }

        // Whichever list still has nodes is already sorted — append wholesale.
        tail.next = (a != null) ? a : b;

        return dummy.next;
    }

    public static void main(String[] args) {
        ListNode a = ListNode.fromArray(1, 2, 4);
        ListNode b = ListNode.fromArray(1, 3, 4);
        System.out.println(ListNode.toString(mergeTwoLists(a, b)));  // [1, 1, 2, 3, 4, 4]
    }
}
