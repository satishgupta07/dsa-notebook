# 14. Stacks

## Key Concepts

- LIFO — Last In, First Out
- O(1) push, pop, peek
- Java: `Deque<Integer> stack = new ArrayDeque<>()` (preferred over `Stack<>`)

## Java Snippets

```java
Deque<Integer> stack = new ArrayDeque<>();
stack.push(x);       // push
stack.pop();         // pop
stack.peek();        // peek top
stack.isEmpty();     // check empty
```

## When to Use

- Matching/balancing brackets
- Undo operations
- DFS (iterative)
- Expression evaluation
- Backtracking

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Valid Parentheses | LC 20 | Easy | [Q01_ValidParentheses.java](Q01_ValidParentheses.java) |
| 2 | Min Stack | LC 155 | Medium | [Q02_MinStack.java](Q02_MinStack.java) |

## Reference

[DSA-Java-Revision-Guide.md § 4. Stack Data Structure](../../DSA-Java-Revision-Guide.md#4-stack-data-structure)
