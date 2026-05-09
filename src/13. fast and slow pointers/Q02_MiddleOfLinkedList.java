package dsa.fastslow;

/**
 * LeetCode 876 - Middle of the Linked List.
 *
 * Problem: Given the head of a singly linked list, return the middle node.
 * For even length, return the SECOND of the two middle nodes (LC's spec).
 *
 * Approach: Slow advances one node per step, fast advances two. When fast
 * reaches the end, slow has covered exactly half the distance — i.e. the
 * middle. Because we keep stepping while `fast` AND `fast.next` are
 * non-null, even-length lists land slow on the second middle (matching LC).
 *
 * Time: O(n) — single pass. Space: O(1).
 */
public class Q02_MiddleOfLinkedList {

    public static ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Continue while fast can take two more steps. The asymmetric
        // condition is what makes even-length lists return the SECOND
        // middle node:
        //   - For length 4 (1->2->3->4), slow lands on 3, not 2.
        //   - For length 5 (1->2->3->4->5), slow lands on 3 (only middle).
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }

    public static void main(String[] args) {
        System.out.println(middleNode(ListNode.fromArray(1, 2, 3, 4, 5)).val);     // 3
        System.out.println(middleNode(ListNode.fromArray(1, 2, 3, 4, 5, 6)).val);  // 4
    }
}
