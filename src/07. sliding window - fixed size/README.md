# 07. Sliding Window - Fixed Size

## Key Concepts

- Maintain a window of exactly **k** elements
- Slide by removing the leftmost and adding the rightmost
- Avoids recomputing the entire window each step → O(n)

## Template

```java
int windowSum = 0;

// Build the first window
for (int i = 0; i < k; i++) {
    windowSum += nums[i];
}

int result = windowSum;

// Slide the window
for (int i = k; i < n; i++) {
    windowSum += nums[i] - nums[i - k];
    result = Math.max(result, windowSum);
}
```

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Max Sum Subarray of Size K | — | Easy | [Q01_MaxSumSubarrayK.java](Q01_MaxSumSubarrayK.java) |
| 2 | Averages of Subarrays of Size K | ~LC 643 | Easy | [Q02_AverageOfSubarrays.java](Q02_AverageOfSubarrays.java) |

## Reference

[DSA-Java-Revision-Guide.md § 1. Arrays](../../DSA-Java-Revision-Guide.md#1-arrays-in-data-structures-and-algorithms) — see the Sliding Window subsection.
