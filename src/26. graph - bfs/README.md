# 26. Graph — BFS

Breadth-First Search explores neighbours level by level using a queue. Its
hallmark: when the graph is unweighted, BFS finds the **shortest path** in
terms of edges from a source.

## Template

```java
Queue<Node> q = new LinkedList<>();
Set<Node> visited = new HashSet<>();
q.offer(source);
visited.add(source);

while (!q.isEmpty()) {
    int size = q.size();          // size-loop = "process one level"
    for (int i = 0; i < size; i++) {
        Node node = q.poll();
        // process node
        for (Node nei : neighbors(node)) {
            if (visited.add(nei)) q.offer(nei);
        }
    }
    // depth/level/minute counter goes here, if needed
}
```

## When to Reach For It

- Shortest path in an unweighted graph or grid
- Multi-source spreading (rotting oranges, walls and gates, 01-matrix distance)
- Connected-component counting on grids (number of islands)
- "Minimum steps" / "minimum moves" problems
- Level-order traversal of a tree (special case of BFS)

## Notes on Marking Visited

Mark nodes visited **on enqueue**, not on dequeue. Otherwise the same node
can be enqueued multiple times by different neighbours, blowing up time
and space.

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Number of Islands (BFS) | LC 200 | Medium | [Q01_NumberOfIslands.java](Q01_NumberOfIslands.java) |
| 2 | Rotting Oranges (multi-source) | LC 994 | Medium | [Q02_RottingOranges.java](Q02_RottingOranges.java) |

## Reference

[DSA-Java-Revision-Guide.md § 11. Graph Data Structure and Algorithms](../../DSA-Java-Revision-Guide.md#11-graph-data-structure-and-algorithms)
