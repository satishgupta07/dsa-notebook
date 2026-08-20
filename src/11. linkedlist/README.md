# 11. LinkedList

## Key Concepts

- Nodes connected by pointers — no random access
- O(1) insert/delete at known node, O(n) search
- Java: `LinkedList<>` (doubly linked) or implement custom `ListNode`

## ListNode Template

```java
class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}
```

## Common Operations

```java
// Traverse
ListNode curr = head;
while (curr != null) {
    curr = curr.next;
}

// Insert after node
ListNode newNode = new ListNode(val);
newNode.next = node.next;
node.next = newNode;

// Delete next node
node.next = node.next.next;

// Dummy head (simplifies edge cases)
ListNode dummy = new ListNode(0);
dummy.next = head;
```

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| — | ListNode (shared) | — | — | [ListNode.java](ListNode.java) |
| 1 | Merge Two Sorted Lists | LC 21 | Easy | [Q01_MergeTwoSortedLists.java](Q01_MergeTwoSortedLists.java) |
| 2 | Remove Nth Node From End of List | LC 19 | Medium | [Q02_RemoveNthFromEnd.java](Q02_RemoveNthFromEnd.java) |

## Reference

[DSA-Java-Revision-Guide.md § 3. Linked List Data Structure](../../DSA-Java-Revision-Guide.md#3-linked-list-data-structure)
