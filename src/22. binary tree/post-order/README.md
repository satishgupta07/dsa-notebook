# 22. Binary Tree → Post-order Traversal (DFS, Left → Right → Root)

Visit the **root last** — only after both subtrees have been fully
processed. The defining trait: information bubbles UP from the leaves.
Use it whenever a node's answer depends on the answers at its children.

## Template

```java
ResultType postorder(TreeNode node) {
    if (node == null) return BASE;
    ResultType left = postorder(node.left);
    ResultType right = postorder(node.right);
    return combine(node, left, right);   // <- root last
}
```

## When to use

- Tree height / max depth
- Diameter (longest path through some node)
- Subtree sums, "balanced tree" check
- Bottom-up deletion (must free children before the node)
- Lowest Common Ancestor

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| — | TreeNode (shared) | — | — | [TreeNode.java](TreeNode.java) |
| 1 | Binary Tree Postorder Traversal | LC 145 | Easy | [Q01_PostorderTraversal.java](Q01_PostorderTraversal.java) |
| 2 | Maximum Depth of Binary Tree | LC 104 | Easy | [Q02_MaxDepth.java](Q02_MaxDepth.java) |
| 3 | Diameter of Binary Tree | LC 543 | Easy | [Q03_Diameter.java](Q03_Diameter.java) |
