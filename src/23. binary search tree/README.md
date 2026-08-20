# 23. Binary Search Tree

A binary tree with the **BST property**: for every node, all values in the
left subtree are strictly less, and all values in the right subtree are
strictly greater (no duplicates in classic form).

## Why BSTs matter

- O(h) search / insert / delete (O(log n) when balanced)
- Inorder traversal yields values in ascending order — see
  [`22. binary tree/in-order/`](../22.%20binary%20tree/in-order/)
- Foundation for self-balancing trees (AVL, Red-Black) and
  `TreeMap` / `TreeSet` in Java

## Common pitfalls

- **Validation must use bounds**, not local checks. A node 6 in a left
  subtree of root 5 is invalid even if 6's children are fine — that's
  why [ValidateBST](ValidateBST.java) propagates `(min, max)` downward.
- After insertion, BSTs can degenerate into linked lists. Production
  code uses balanced variants (red-black via `TreeMap`).

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| — | TreeNode (shared) | — | — | [TreeNode.java](TreeNode.java) |
| 1 | Validate Binary Search Tree | LC 98 | Medium | [Q01_ValidateBST.java](Q01_ValidateBST.java) |
| 2 | Insert into a Binary Search Tree | LC 701 | Medium | [Q02_InsertIntoBST.java](Q02_InsertIntoBST.java) |
| 3 | Lowest Common Ancestor of a BST | LC 235 | Medium | [Q03_LowestCommonAncestorBST.java](Q03_LowestCommonAncestorBST.java) |

## See Also

- Inorder traversal & Kth smallest in BST →
  [`22. binary tree/in-order/`](../22.%20binary%20tree/in-order/)

## Reference

[DSA-Java-Revision-Guide.md § 7. Tree Data Structure](../../DSA-Java-Revision-Guide.md#7-tree-data-structure) — the guide covers BSTs as part of the Tree chapter (see Advanced Topics), no dedicated BST chapter.
