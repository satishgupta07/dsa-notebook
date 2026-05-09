package dsa.linkedlist;

/**
 * Singly linked list node — shared helper across linked list problems.
 *
 * Public fields and constructors mirror the LeetCode-provided ListNode
 * class so problems in this folder compile against the same shape that
 * LC's grader expects.
 */
public class ListNode {

    public int val;
    public ListNode next;

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    /**
     * Build a list from a varargs array. fromArray(1, 2, 3) → 1 -> 2 -> 3.
     * Uses the dummy-head idiom to avoid a special case for the first node.
     */
    public static ListNode fromArray(int... vals) {
        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;
        for (int v : vals) {
            curr.next = new ListNode(v);
            curr = curr.next;
        }
        return dummy.next;   // skip the dummy
    }

    /** Pretty-print a list as "[a, b, c]" for quick debug output. */
    public static String toString(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        for (ListNode n = head; n != null; n = n.next) {
            sb.append(n.val);
            if (n.next != null) sb.append(", ");
        }
        return sb.append(']').toString();
    }
}
