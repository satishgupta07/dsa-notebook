# 18. Backtracking

## Key Concepts

- Build a candidate solution **incrementally**, abandoning ("backtracking") any
  partial solution as soon as it can't possibly succeed.
- Three-step pattern at each level: **choose → explore → unchoose**.
- Use pruning aggressively — backtracking is fast only if invalid branches
  die early.

## Template

```java
void backtrack(state, choices) {
    if (isGoal(state)) {
        record(state);
        return;
    }
    for (choice : choices) {
        if (!isValid(choice, state)) continue;   // prune
        apply(choice, state);                    // choose
        backtrack(state, nextChoices);           // explore
        undo(choice, state);                     // unchoose
    }
}
```

## When to Reach For It

- "Find all subsets / permutations / combinations"
- Constraint satisfaction (N-Queens, Sudoku)
- Path enumeration on a grid (Word Search, Rat in Maze)
- Generate all valid configurations (Generate Parentheses, Restore IP)

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | N-Queens | LC 51 | Hard | [Q01_NQueens.java](Q01_NQueens.java) |
| 2 | Combinations | LC 77 | Medium | [Q02_Combinations.java](Q02_Combinations.java) |
| 3 | Word Search | LC 79 | Medium | [Q03_WordSearch.java](Q03_WordSearch.java) |

## See Also

Subsets and Permutations (the other two canonical backtracking templates) live
in [`17. recursion/`](../17.%20recursion/) since that folder pairs with the
recursion fundamentals.

## Reference

[DSA-Java-Revision-Guide.md § 18. Backtracking Algorithm](../../DSA-Java-Revision-Guide.md#18-backtracking-algorithm)
