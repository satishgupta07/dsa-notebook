# 29. Knapsack Patterns

The "knapsack family" is a cluster of DP problems where you choose a
subset / multiset of items subject to a capacity constraint. They split
along two axes:

| | Each item used at most once | Each item used unlimited times |
|---|---|---|
| **Maximise / minimise value** | 0/1 Knapsack | Unbounded Knapsack |
| **Count combinations / boolean** | Subset Sum, Partition (LC 416) | Coin Change Count, Coin Change (LC 322) |

## Recurrence Cheat Sheet

```
0/1 Knapsack:
  dp[i][w] = max(dp[i-1][w],
                 values[i-1] + dp[i-1][w - weights[i-1]])    // if it fits

Unbounded:
  dp[w]    = max(dp[w], values[i] + dp[w - weights[i]])      // forward iter
```

## Iteration-Order Rule

When collapsing 2D → 1D:
- **0/1 Knapsack**: iterate `w` in REVERSE so each item is used once.
- **Unbounded Knapsack**: iterate `w` FORWARD so each item can repeat.

That single direction-of-iteration choice is what distinguishes the two
families on the same DP table.

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | 0/1 Knapsack (recursion + DP) | — | Medium | [Q01_ZeroOneKnapsack.java](Q01_ZeroOneKnapsack.java) |
| 2 | Partition Equal Subset Sum | LC 416 | Medium | [Q02_PartitionEqualSubsetSum.java](Q02_PartitionEqualSubsetSum.java) |
| 3 | Coin Change (min coins) | LC 322 | Medium | [Q03_CoinChange.java](Q03_CoinChange.java) |

## Reference

[DSA-Java-Revision-Guide.md § 17. Dynamic Programming](../../DSA-Java-Revision-Guide.md#17-dynamic-programming)
