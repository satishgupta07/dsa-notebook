# 22. Binary Tree → In-order Traversal (DFS, Left → Root → Right)

Visit the **left subtree, then root, then right subtree**. The signature
property: applied to a BST, inorder yields values in ASCENDING ORDER.
That's why it underlies BST validation, kth-smallest, and "convert BST to
sorted list" problems.

## Template

```java
void inorder(TreeNode node) {
    if (node == null) return;
    inorder(node.left);
    visit(node);             // <- root in the middle
    inorder(node.right);
}
```

Iterative version uses a stack: drill left as far as possible (pushing each
ancestor), then pop-emit-pivot-right.

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| — | TreeNode (shared) | — | — | [TreeNode.java](TreeNode.java) |
| 1 | Binary Tree Inorder Traversal | LC 94 | Easy | [Q01_InorderTraversal.java](Q01_InorderTraversal.java) |
| 2 | Kth Smallest Element in a BST | LC 230 | Medium | [Q02_KthSmallestBST.java](Q02_KthSmallestBST.java) |
