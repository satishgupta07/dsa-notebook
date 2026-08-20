# 08. Sliding Window - Dynamic Size

## Key Concepts

- Window expands and shrinks based on a **condition**
- Use when the window size is not fixed (find min/max length subarray)
- Two pointers: `left` shrinks, `right` expands

## Template

```java
int left = 0;
int result = 0; // or Integer.MAX_VALUE for min

for (int right = 0; right < n; right++) {
    // Expand: add nums[right] to window state

    while (/* window violates condition */) {
        // Shrink: remove nums[left] from window state
        left++;
    }

    // Window [left, right] is valid — update result
    result = Math.max(result, right - left + 1);
}
```

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Longest Substring Without Repeating Characters | LC 3 | Medium | [Q01_LongestSubstringWithoutRepeating.java](Q01_LongestSubstringWithoutRepeating.java) |
| 2 | Subarray With Given Sum (non-negative) | ~LC 209 | Easy | [Q02_SubarrayWithGivenSum.java](Q02_SubarrayWithGivenSum.java) |

## Reference

[DSA-Java-Revision-Guide.md § 1. Arrays](../../DSA-Java-Revision-Guide.md#1-arrays-in-data-structures-and-algorithms) — see the Sliding Window subsection.
