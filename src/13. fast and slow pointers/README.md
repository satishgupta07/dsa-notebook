# 13. Fast and Slow Pointers

## Key Concepts

- Also called the **Floyd's Tortoise and Hare** algorithm
- `slow` moves 1 step, `fast` moves 2 steps
- If they meet → cycle exists

## Template — Cycle Detection

```java
ListNode slow = head;
ListNode fast = head;

while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
    if (slow == fast) return true; // cycle
}
return false;
```

## Template — Find Middle

```java
ListNode slow = head;
ListNode fast = head;

while (fast != null && fast.next != null) {
    slow = slow.next;
    fast = fast.next.next;
}
return slow; // middle node
```

## Use Cases

- Detect cycle in linked list
- Find start of cycle
- Find middle of linked list
- Check if linked list is a palindrome (find middle + reverse)

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| — | ListNode (shared) | — | — | [ListNode.java](ListNode.java) |
| 1 | Linked List Cycle | LC 141 | Easy | [Q01_LinkedListCycle.java](Q01_LinkedListCycle.java) |
| 2 | Middle of the Linked List | LC 876 | Easy | [Q02_MiddleOfLinkedList.java](Q02_MiddleOfLinkedList.java) |
| 3 | Find the Duplicate Number | LC 287 | Medium | [Q03_FindDuplicateNumber.java](Q03_FindDuplicateNumber.java) |

## Reference

[DSA-Java-Revision-Guide.md § 3. Linked List Data Structure](../../DSA-Java-Revision-Guide.md#3-linked-list-data-structure) — see the Fast & Slow Pointers pattern.
