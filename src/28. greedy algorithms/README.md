# 28. Greedy Algorithms

Make the locally optimal choice at every step and hope the local choices
compose into a globally optimal answer. Greedy works when a problem has
both:
- **Greedy choice property**: a global optimum can be reached by making
  locally optimal choices.
- **Optimal substructure**: the optimal solution to the whole problem
  contains optimal solutions to its subproblems.

When greedy fails, the fallback is usually **dynamic programming**.

## How to spot a greedy problem

- Sortable input + "earliest / smallest / largest first" heuristic
- "At each step, choose X" feel
- Intervals (sort by end / start)
- Minimal swaps / moves / cost
- Activity scheduling, Huffman coding, MST (Kruskal/Prim)

## Common Greedy Recipes

| Recipe | Used For |
|---|---|
| Sort by end time, sweep | Non-overlapping intervals (LC 435), meeting rooms |
| Sort by start time, merge | Merge intervals (LC 56), insert interval (LC 57) |
| Track running max-reach | Jump Game (LC 55), Jump Game II (LC 45) |
| Reset on running deficit | Gas Station (LC 134), Maximum Subarray (Kadane) |
| Heap-based selection | Task scheduler, Reorganize string |

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Jump Game | LC 55 | Medium | [Q01_JumpGame.java](Q01_JumpGame.java) |
| 2 | Gas Station | LC 134 | Medium | [Q02_GasStation.java](Q02_GasStation.java) |
| 3 | Non-overlapping Intervals | LC 435 | Medium | [Q03_NonOverlappingIntervals.java](Q03_NonOverlappingIntervals.java) |

## Reference

- [DSA-Java-Revision-Guide.md § 15. Greedy Algorithms](../../DSA-Java-Revision-Guide.md#15-greedy-algorithms)
- [DSA-Java-Revision-Guide.md § 12. Interval Problems and Algorithms](../../DSA-Java-Revision-Guide.md#12-interval-problems-and-algorithms)
