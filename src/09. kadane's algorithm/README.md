# 09. Kadane's Algorithm

## Key Concepts

- Finds the **maximum sum contiguous subarray** in O(n) time, O(1) space
- At each index: either extend the current subarray or start fresh

## Template

```java
int maxSum = nums[0];
int currentSum = nums[0];

for (int i = 1; i < nums.length; i++) {
    currentSum = Math.max(nums[i], currentSum + nums[i]);
    maxSum = Math.max(maxSum, currentSum);
}
return maxSum;
```

## Variants

- **Max product subarray** — track both max and min (negatives flip sign)
- **Circular subarray** — total sum minus minimum subarray
- **2D max subarray** — compress rows using Kadane's on column sums

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Maximum Subarray | LC 53 | Medium | [Q01_MaximumSubarray.java](Q01_MaximumSubarray.java) |
| 2 | Maximum Sum Circular Subarray | LC 918 | Medium | [Q02_MaximumCircularSubarray.java](Q02_MaximumCircularSubarray.java) |

## Reference

[DSA-Java-Revision-Guide.md § 1. Arrays](../../DSA-Java-Revision-Guide.md#1-arrays-in-data-structures-and-algorithms) — see the Kadane's Algorithm subsection.
