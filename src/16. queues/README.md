# 16. Queues

## Key Concepts

- FIFO — First In, First Out
- O(1) enqueue, dequeue
- Java: `Deque<Integer> queue = new ArrayDeque<>()` or `Queue<Integer>`

## Java Snippets

```java
Queue<Integer> queue = new ArrayDeque<>();
queue.offer(x);      // enqueue
queue.poll();        // dequeue
queue.peek();        // front element
queue.isEmpty();

// Priority Queue (min-heap by default)
PriorityQueue<Integer> pq = new PriorityQueue<>();
PriorityQueue<Integer> maxPq = new PriorityQueue<>(Collections.reverseOrder());
```

## When to Use

- BFS traversal (graphs, trees, grids)
- Level-order traversal
- Scheduling / task processing
- Sliding window maximum → **Monotonic Deque**

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Implement Queue using Stacks | LC 232 | Easy | [Q01_QueueUsingStacks.java](Q01_QueueUsingStacks.java) |
| 2 | Sliding Window Maximum | LC 239 | Hard | [Q02_SlidingWindowMaximum.java](Q02_SlidingWindowMaximum.java) |

## Reference

[DSA-Java-Revision-Guide.md § 5. Queue Data Structure](../../DSA-Java-Revision-Guide.md#5-queue-data-structure)
