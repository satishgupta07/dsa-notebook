# 06. Prefix Sum

## Key Concepts

- Precompute cumulative sums to answer range queries in O(1)
- Trade O(n) space for O(1) query time (after O(n) build)

## Template

```java
int[] prefix = new int[n + 1];
for (int i = 0; i < n; i++) {
    prefix[i + 1] = prefix[i] + nums[i];
}

// Sum of subarray [l, r] (inclusive, 0-indexed)
int rangeSum = prefix[r + 1] - prefix[l];
```

## 2D Prefix Sum

```java
// prefix[i][j] = sum of rectangle from (0,0) to (i-1, j-1)
prefix[i][j] = matrix[i-1][j-1] + prefix[i-1][j] + prefix[i][j-1] - prefix[i-1][j-1];
```

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Range Sum Query - Immutable | LC 303 | Easy | [Q01_RangeSumQuery.java](Q01_RangeSumQuery.java) |
| 2 | Subarray Sum Equals K | LC 560 | Medium | [Q02_SubarraySumEqualsK.java](Q02_SubarraySumEqualsK.java) |

## Reference

[DSA-Java-Revision-Guide.md § 1. Arrays](../../DSA-Java-Revision-Guide.md#1-arrays-in-data-structures-and-algorithms) — see the Prefix Sum subsection.
