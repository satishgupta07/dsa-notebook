# 17. Recursion

## Key Concepts

- A function that calls itself with a **smaller subproblem**
- Every recursive solution needs:
  1. **Base case** — when to stop
  2. **Recursive case** — break down and call self

## Template

```java
returnType solve(params) {
    // Base case
    if (baseCondition) return baseValue;

    // Recursive case
    return solve(smallerProblem);
}
```

## Backtracking Template

```java
void backtrack(List<List<Integer>> result, List<Integer> current, ...) {
    if (/* goal reached */) {
        result.add(new ArrayList<>(current));
        return;
    }

    for (/* each choice */) {
        current.add(choice);       // choose
        backtrack(result, current, ...); // explore
        current.remove(...);       // unchoose
    }
}
```

## Common Patterns

- Tree/Graph DFS
- Generate all subsets, permutations, combinations
- Divide and conquer (merge sort, quicksort)
- Memoization → leads into Dynamic Programming

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Factorial | — | Easy | [Q01_Factorial.java](Q01_Factorial.java) |
| 2 | Fibonacci Number (memoized) | LC 509 | Easy | [Q02_Fibonacci.java](Q02_Fibonacci.java) |
| 3 | Pow(x, n) | LC 50 | Medium | [Q03_PowerOfNumber.java](Q03_PowerOfNumber.java) |
| 4 | Subsets | LC 78 | Medium | [Q04_Subsets.java](Q04_Subsets.java) |
| 5 | Permutations | LC 46 | Medium | [Q05_Permutations.java](Q05_Permutations.java) |

## Reference

[DSA-Java-Revision-Guide.md § 16. Recursion in Programming](../../DSA-Java-Revision-Guide.md#16-recursion-in-programming)
