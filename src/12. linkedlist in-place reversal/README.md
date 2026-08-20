# 12. LinkedList In-place Reversal

## Key Concepts

- Reverse a linked list (or a sublist) without extra space
- Uses 3 pointers: `prev`, `curr`, `next`

## Template — Full Reversal

```java
ListNode prev = null;
ListNode curr = head;

while (curr != null) {
    ListNode next = curr.next;
    curr.next = prev;
    prev = curr;
    curr = next;
}
return prev; // new head
```

## Template — Partial Reversal (positions left to right)

```java
ListNode dummy = new ListNode(0);
dummy.next = head;
ListNode pre = dummy;

for (int i = 1; i < left; i++) pre = pre.next;

ListNode curr = pre.next;
for (int i = 0; i < right - left; i++) {
    ListNode next = curr.next;
    curr.next = next.next;
    next.next = pre.next;
    pre.next = next;
}
return dummy.next;
```

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| — | ListNode (shared) | — | — | [ListNode.java](ListNode.java) |
| 1 | Reverse Linked List | LC 206 | Easy | [Q01_ReverseLinkedList.java](Q01_ReverseLinkedList.java) |
| 2 | Reverse Linked List II | LC 92 | Medium | [Q02_ReverseBetween.java](Q02_ReverseBetween.java) |

## Reference

[DSA-Java-Revision-Guide.md § 3. Linked List Data Structure](../../DSA-Java-Revision-Guide.md#3-linked-list-data-structure)
