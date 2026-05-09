package dsa.linkedlistreversal;

/**
 * LeetCode 206 - Reverse Linked List.
 *
 * Problem: Given the head of a singly linked list, reverse the list and
 * return the new head.
 *
 * Approach: Three-pointer in-place rewire.
 *   prev — the previous node (initially null because the new tail
 *          should point to nothing).
 *   curr — the node currently being processed.
 *   next — temporary save of curr.next before we overwrite it.
 * Each iteration redirects curr.next to prev, then advances all three
 * pointers one step. When curr falls off the end, prev is the new head.
 *
 * Time: O(n). Space: O(1).
 */
public class Q01_ReverseLinkedList {

    public static ListNode reverse(ListNode head) {
        ListNode prev = null;   // becomes the tail of the new list
        ListNode curr = head;   // currently being rewired

        while (curr != null) {
            // Save next BEFORE we overwrite curr.next, otherwise we'd lose
            // the rest of the list.
            ListNode next = curr.next;

            // Flip the pointer.
            curr.next = prev;

            // Step everyone forward.
            prev = curr;
            curr = next;
        }

        // curr fell off the end; prev is the new head.
        return prev;
    }

    public static void main(String[] args) {
        ListNode head = ListNode.fromArray(1, 2, 3, 4, 5);
        System.out.println(ListNode.toString(reverse(head)));  // [5, 4, 3, 2, 1]
    }
}
