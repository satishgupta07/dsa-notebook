# 30. Dynamic Programming

Solve a problem by composing answers to smaller overlapping subproblems
that you cache (memoise) so each is computed once.

A problem is a DP candidate when it has BOTH:
1. **Optimal substructure** — the optimal answer breaks into optimal
   answers of smaller pieces.
2. **Overlapping subproblems** — the same smaller pieces are needed many
   times by the recursion.

## Two flavours

- **Top-down (memoised recursion)** — write the recurrence; cache results
  as you go. Natural to derive, sometimes wastes stack frames.
- **Bottom-up (tabulation)** — fill a `dp[]` (or `dp[][]`) array in an
  order that ensures every cell's dependencies are already computed.
  Usually faster constants, easier to space-optimise.

## DP Cookbook

| Shape | Examples |
|---|---|
| 1D linear (dp[i] depends on a few prior cells) | Climbing Stairs (LC 70), House Robber (LC 198), Min Cost Climbing Stairs (LC 746) |
| 1D w/ binary search | Longest Increasing Subsequence (LC 300) |
| 2D grid (dp[i][j] from neighbours) | Unique Paths (LC 62), Min Path Sum (LC 64) |
| 2D two-string | Longest Common Subsequence (LC 1143), Edit Distance (LC 72), Distinct Subsequences (LC 115) |
| Knapsack family | See [`29. knapsack patterns`](../29.%20knapsack%20patterns/) |
| Range / interval DP | Burst Balloons (LC 312), Matrix Chain Multiplication |
| Bitmask DP | Travelling Salesman, Partition to K Equal Sum Subsets (LC 698) |

## Steps to design a DP

1. Define `dp[...]` precisely in plain English.
2. Write the base cases.
3. Write the recurrence (transition).
4. Decide iteration order (so dependencies are computed first).
5. Optionally, reduce dimensions via rolling arrays.

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Climbing Stairs (Fibonacci-shape) | LC 70 | Easy | [Q01_ClimbingStairs.java](Q01_ClimbingStairs.java) |
| 2 | House Robber (linear DP) | LC 198 | Medium | [Q02_HouseRobber.java](Q02_HouseRobber.java) |
| 3 | Longest Increasing Subsequence (n log n) | LC 300 | Medium | [Q03_LongestIncreasingSubsequence.java](Q03_LongestIncreasingSubsequence.java) |
| 4 | Longest Common Subsequence (2D DP) | LC 1143 | Medium | [Q04_LongestCommonSubsequence.java](Q04_LongestCommonSubsequence.java) |

## See Also

- [`29. knapsack patterns`](../29.%20knapsack%20patterns/) — DP family for
  capacity-constrained selection problems.
- Memoised Fibonacci lives in
  [`17. recursion/Q02_Fibonacci.java`](../17.%20recursion/Q02_Fibonacci.java).
- Kadane's (DP for max subarray) lives in
  [`09. kadane's algorithm`](../09.%20kadane's%20algorithm/).

## Reference

[DSA-Java-Revision-Guide.md § 17. Dynamic Programming](../../DSA-Java-Revision-Guide.md#17-dynamic-programming)
