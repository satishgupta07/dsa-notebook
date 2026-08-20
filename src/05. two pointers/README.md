# 05. Two Pointers

## Key Concepts

- Use two indices to reduce O(n²) brute force to O(n)
- Works best on **sorted arrays** or when shrinking a range

## Patterns

### Opposite Ends
```
left = 0, right = n - 1
while (left < right) { ... }
```
Use for: pair sum, palindrome check, container with most water

### Same Direction
```
slow = 0
for (fast = 0; fast < n; fast++) { ... }
```
Use for: remove duplicates, move zeros, partition

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Two Sum II - Input Array Is Sorted | LC 167 | Medium | [Q01_PairSumSorted.java](Q01_PairSumSorted.java) |
| 2 | 3Sum | LC 15 | Medium | [Q02_ThreeSum.java](Q02_ThreeSum.java) |
| 3 | Container With Most Water | LC 11 | Medium | [Q03_ContainerWithMostWater.java](Q03_ContainerWithMostWater.java) |

## Reference

[DSA-Java-Revision-Guide.md § 1. Arrays](../../DSA-Java-Revision-Guide.md#1-arrays-in-data-structures-and-algorithms) — see the Two Pointer Technique subsection.
