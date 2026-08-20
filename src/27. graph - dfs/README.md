# 27. Graph — DFS

Depth-First Search dives into one branch all the way down before backing
up. Implemented either recursively (using the call stack) or iteratively
with an explicit stack.

## Template

```java
void dfs(Node node, Set<Node> visited) {
    if (!visited.add(node)) return;     // already visited
    // process node
    for (Node nei : neighbors(node)) {
        dfs(nei, visited);
    }
}
```

## When to Reach For It

- Connectivity / connected components on grids and graphs
- Cycle detection (3-colour algorithm — see Course Schedule)
- Topological sort (post-order DFS yields a reverse topological order)
- Backtracking (every backtracking algorithm is DFS over the choice tree)
- Path enumeration ("all paths from src to dst")
- Tree traversals (pre/in/post — see [`22. binary tree`](../22.%20binary%20tree/))

## DFS vs BFS Cheat Sheet

| Question | Use |
|---|---|
| Shortest path in unweighted graph | BFS |
| Connectivity / components / cycle detection | Either; DFS often shorter |
| All paths / permutations | DFS (backtracking) |
| Multi-source spreading | BFS |
| Topological sort | DFS (post-order) or BFS (Kahn's) |

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Number of Islands (DFS) | LC 200 | Medium | [Q01_NumberOfIslandsDFS.java](Q01_NumberOfIslandsDFS.java) |
| 2 | Course Schedule (cycle detection) | LC 207 | Medium | [Q02_CourseSchedule.java](Q02_CourseSchedule.java) |

## Reference

[DSA-Java-Revision-Guide.md § 11. Graph Data Structure and Algorithms](../../DSA-Java-Revision-Guide.md#11-graph-data-structure-and-algorithms)
