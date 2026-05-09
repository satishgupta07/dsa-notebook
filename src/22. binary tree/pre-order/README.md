# 22. Binary Tree → Pre-order Traversal (DFS, Root → Left → Right)

Visit the **root before** descending into either subtree. Useful when the
operation at a node depends on info passed DOWN from above (constructing
trees, serialising, copying).

## Template

```java
void preorder(TreeNode node) {
    if (node == null) return;
    visit(node);             // <- root first
    preorder(node.left);
    preorder(node.right);
}
```

Iterative version uses an explicit stack and pushes RIGHT before LEFT so
that LEFT pops first (preserving the order).

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| — | TreeNode (shared) | — | — | [TreeNode.java](TreeNode.java) |
| 1 | Binary Tree Preorder Traversal | LC 144 | Easy | [Q01_PreorderTraversal.java](Q01_PreorderTraversal.java) |
| 2 | Invert Binary Tree | LC 226 | Easy | [Q02_InvertTree.java](Q02_InvertTree.java) |
