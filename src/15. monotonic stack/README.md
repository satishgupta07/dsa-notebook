# 15. Monotonic Stack

## Key Concepts

- A stack that maintains elements in **strictly increasing or decreasing order**
- Used to find the **next/previous greater or smaller element** in O(n)

## Template — Next Greater Element

```java
int[] result = new int[n];
Arrays.fill(result, -1);
Deque<Integer> stack = new ArrayDeque<>(); // stores indices

for (int i = 0; i < n; i++) {
    while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
        result[stack.pop()] = nums[i];
    }
    stack.push(i);
}
```

## Variants

| Variant | Stack Order | Pop Condition |
|---|---|---|
| Next Greater | Decreasing | `stack.peek() < nums[i]` |
| Next Smaller | Increasing | `stack.peek() > nums[i]` |
| Previous Greater | Decreasing | Process left to right |
| Previous Smaller | Increasing | Process left to right |

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Next Greater Element (template) | ~LC 496 / 503 | Medium | [Q01_NextGreaterElement.java](Q01_NextGreaterElement.java) |
| 2 | Trapping Rain Water | LC 42 | Hard | [Q02_TrappingRainWater.java](Q02_TrappingRainWater.java) |

## Reference

[DSA-Java-Revision-Guide.md § 4. Stack Data Structure](../../DSA-Java-Revision-Guide.md#4-stack-data-structure) — see the Monotonic Stack Pattern subsection.
