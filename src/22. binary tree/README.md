# 22. Binary Tree

A node-based hierarchical structure where each node has at most two
children. The single biggest source of interview questions after arrays —
LC has ~150 binary-tree problems.

## ListNode … TreeNode

```java
public class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
}
```

## Traversals — the four canonical orders

Organised into four subfolders, one per traversal order. Each subfolder
contains its own README explaining the order, when to reach for it, and a
local `TreeNode.java` so the folder compiles standalone.

| Order | Sequence | When to use | Folder |
|---|---|---|---|
| Level-order (BFS) | row by row, top-down | Per-level grouping, shortest path | [level-order/](level-order/) |
| Pre-order (DFS) | Root → Left → Right | Info passes DOWN (build/serialise/clone) | [pre-order/](pre-order/) |
| In-order (DFS) | Left → Root → Right | BST → ascending sequence | [in-order/](in-order/) |
| Post-order (DFS) | Left → Right → Root | Info bubbles UP (height, diameter, sums) | [post-order/](post-order/) |

## Problem map

| Subfolder | Problems |
|---|---|
| [level-order/](level-order/) | LC 102 Level Order Traversal · LC 104 Max Depth (BFS) |
| [pre-order/](pre-order/) | LC 144 Preorder Traversal · LC 226 Invert Binary Tree |
| [in-order/](in-order/) | LC 94 Inorder Traversal · LC 230 Kth Smallest in BST |
| [post-order/](post-order/) | LC 145 Postorder Traversal · LC 104 Max Depth (DFS) · LC 543 Diameter |

Each subfolder ships its own local `TreeNode.java` under a subpackage so
the folder compiles standalone with `javac`.

## Reference

[DSA-Java-Revision-Guide.md § 7. Tree Data Structure](../../DSA-Java-Revision-Guide.md#7-tree-data-structure) — see the Tree Traversal Techniques subsection.
