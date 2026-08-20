# 20. Advanced Sorting

Beyond the basic O(n²) and O(n log n) comparison sorts that live in
[`00. foundation/sorting/`](../00.%20foundation/sorting/), this folder covers:
- non-comparison sorts (Counting, Radix, Bucket) that beat the n log n lower
  bound by exploiting key structure
- specialised sorts (Heap Sort) with stronger worst-case guarantees
- LeetCode-style "in-place reorder" problems that share the sorting toolkit
  (Wiggle / Wave Sort, Dutch National Flag — see also LC 75 in `01. array`)

## Comparison Cheat Sheet

| Algorithm | Best | Avg | Worst | Space | Stable | When to reach for it |
|---|---|---|---|---|---|---|
| Heap Sort | O(n log n) | O(n log n) | O(n log n) | O(1) | No | Hard worst-case bound matters more than constants |
| Counting Sort | O(n + k) | O(n + k) | O(n + k) | O(n + k) | Yes | Small known integer range |
| Radix Sort | O(d(n + k)) | — | — | O(n + k) | Yes | Fixed-width keys (ints, fixed strings) |
| Bucket Sort | O(n + k) avg | — | O(n²) worst | O(n + k) | Yes | Uniform float distribution |

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Heap Sort | LC 912 | Medium | [Q01_HeapSort.java](Q01_HeapSort.java) |
| 2 | Counting Sort | — | Medium | [Q02_CountingSort.java](Q02_CountingSort.java) |
| 3 | Wiggle Sort | LC 280 | Medium | [Q03_WiggleSort.java](Q03_WiggleSort.java) |

## Reference

[DSA-Java-Revision-Guide.md § 13. Sorting Algorithms](../../DSA-Java-Revision-Guide.md#13-sorting-algorithms)
