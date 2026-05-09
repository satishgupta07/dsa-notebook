# 22. Binary Tree → Level-Order Traversal (BFS)

Walk the tree row by row, top-to-bottom and left-to-right.

## Template

```java
Queue<TreeNode> q = new LinkedList<>();
q.offer(root);

while (!q.isEmpty()) {
    int size = q.size();        // freeze the level boundary
    for (int i = 0; i < size; i++) {
        TreeNode node = q.poll();
        // process node
        if (node.left != null)  q.offer(node.left);
        if (node.right != null) q.offer(node.right);
    }
}
```

The "snapshot the queue size" trick is what makes per-level grouping work
even though we keep enqueuing children of the current level.

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| — | TreeNode (shared) | — | — | [TreeNode.java](TreeNode.java) |
| 1 | Binary Tree Level Order Traversal | LC 102 | Medium | [Q01_LevelOrderTraversal.java](Q01_LevelOrderTraversal.java) |
| 2 | Maximum Depth of Binary Tree (BFS) | LC 104 | Easy | [Q02_MaxDepth.java](Q02_MaxDepth.java) |
