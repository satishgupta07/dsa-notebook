# 19. Divide & Conquer

## Key Concepts

Three-step recipe:
1. **Divide** the problem into smaller, similar subproblems.
2. **Conquer** the subproblems recursively.
3. **Combine** their answers into the answer for the whole.

The combine step is where the cleverness usually lives — it's what
distinguishes D&C from plain recursion.

## When to Use

- Sorted-input problems where halving makes sense (Merge Sort, Quick Sort,
  Binary Search — note these have their own dedicated folders).
- Problems where an answer over a range can be assembled from answers over
  two halves PLUS a O(n) "crossing" computation (Maximum Subarray, Closest
  Pair of Points).
- Counting problems that piggy-back on merge sort (Count Inversions, Count
  of Smaller Numbers After Self).

## Recurrence Cheat Sheet (Master Theorem)

| Recurrence | Solution |
|---|---|
| T(n) = 2·T(n/2) + O(n) | O(n log n) — Merge Sort |
| T(n) = 2·T(n/2) + O(1) | O(n) — Tree traversal sums |
| T(n) = T(n/2) + O(1)   | O(log n) — Binary Search |

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Maximum Subarray (D&C) | LC 53 | Medium | [Q01_MaximumSubarrayDC.java](Q01_MaximumSubarrayDC.java) |
| 2 | Count Inversions | — | Medium | [Q02_CountInversions.java](Q02_CountInversions.java) |

## Reference

[DSA-Java-Revision-Guide.md § 16. Recursion in Programming](../../DSA-Java-Revision-Guide.md#16-recursion-in-programming) — the guide doesn't have a dedicated Divide & Conquer chapter; this is the closest fit.
