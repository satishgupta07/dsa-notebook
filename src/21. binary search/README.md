# 21. Binary Search

Plain binary search on a sorted array lives in
[`00. foundation/searching/`](../00.%20foundation/searching/). This folder
covers the modified / advanced variants that show up in interviews.

## The four common variants

| Variant | Trick |
|---|---|
| Search in rotated sorted | At each step, identify which half is sorted and decide which half holds the target. |
| First / last occurrence | When a match is found, don't stop — bias the search left (or right) and keep recording. |
| Binary search on the slope | Compare `nums[mid]` and `nums[mid+1]`; move toward the upward slope to find a peak. |
| Binary search on the answer | The "answer space" itself is sorted — search it (e.g. min capacity, smallest divisor, square root). |

## Templates worth memorising

```java
// Standard
while (lo <= hi) {
    int mid = lo + (hi - lo) / 2;
    if (nums[mid] == target) return mid;
    if (nums[mid] < target) lo = mid + 1; else hi = mid - 1;
}

// "Lower bound" / leftmost
while (lo < hi) {
    int mid = lo + (hi - lo) / 2;
    if (nums[mid] < target) lo = mid + 1;
    else hi = mid;
}
// lo is the smallest index with nums[lo] >= target
```

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Search in Rotated Sorted Array | LC 33 | Medium | [Q01_SearchInRotatedSortedArray.java](Q01_SearchInRotatedSortedArray.java) |
| 2 | Find First and Last Position | LC 34 | Medium | [Q02_FindFirstAndLastPosition.java](Q02_FindFirstAndLastPosition.java) |
| 3 | Find Peak Element | LC 162 | Medium | [Q03_FindPeakElement.java](Q03_FindPeakElement.java) |

## Reference

[DSA-Java-Revision-Guide.md § 14. Binary Search](../../DSA-Java-Revision-Guide.md#14-binary-search)
