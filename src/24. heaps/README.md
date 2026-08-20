# 24. Heaps (Priority Queues)

A binary heap is a complete binary tree (filled level-by-level, left-to-
right) that satisfies the heap order — either min-heap (parent ≤ children)
or max-heap (parent ≥ children). Stored implicitly in an array via
parent / child index arithmetic.

| Operation | Cost |
|---|---|
| peek (min/max) | O(1) |
| insert (offer) | O(log n) |
| extract (poll) | O(log n) |
| heapify n items | O(n) |

In Java, use `java.util.PriorityQueue<T>`:

```java
PriorityQueue<Integer> minHeap = new PriorityQueue<>();
PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<int[]>   custom  = new PriorityQueue<>((a, b) -> a[1] - b[1]);
```

## When to Reach For It

- **Top-K problems** — keep a min-heap of size k for top-K largest, or
  max-heap of size k for top-K smallest.
- **Streaming median** — two heaps (max-heap of lower half, min-heap of upper).
- **K-way merge** — heap of head pointers.
- **Dijkstra / Prim** — min-heap keyed by tentative distance / weight.

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | MinHeap (custom implementation) | — | Medium | [Q01_MinHeap.java](Q01_MinHeap.java) |
| 2 | Kth Largest Element in an Array | LC 215 | Medium | [Q02_KthLargestElement.java](Q02_KthLargestElement.java) |
| 3 | Top K Frequent Elements | LC 347 | Medium | [Q03_TopKFrequent.java](Q03_TopKFrequent.java) |

## Reference

[DSA-Java-Revision-Guide.md § 9. Heap and Priority Queue Data Structures](../../DSA-Java-Revision-Guide.md#9-heap-and-priority-queue-data-structures)
