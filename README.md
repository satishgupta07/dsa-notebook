# dsa-notebook

A personal notebook for practicing Data Structures and Algorithms in Java.

## Reference

[DSA-Java-Revision-Guide.md](DSA-Java-Revision-Guide.md) is a standalone
21-topic quick-reference guide (theory, pattern-recognition keywords, complexity
tables, Java method cheat sheets, and pseudocode/Java snippets) for last-minute
interview revision. Each topic folder's README links back to the relevant
section under its own `## Reference` heading.

## Structure

Each topic folder contains a `README.md` (concepts, patterns, templates) and `.java` solution files.

```
dsa-notebook/
├── 00. foundation/{patterns,basics,sorting,searching}
├── 01. array
├── 02. string
├── 03. bit manipulation
├── 04. hash tables
├── 05. two pointers
├── 06. prefix sum
├── 07. sliding window - fixed size
├── 08. sliding window - dynamic size
├── 09. kadane's algorithm
├── 10. matrix (2d-array)
├── 11. linkedlist
├── 12. linkedlist in-place reversal
├── 13. fast and slow pointers
├── 14. stacks
├── 15. monotonic stack
├── 16. queues
├── 17. recursion
├── 18. backtracking
├── 19. divide & conquer
├── 20. advanced sorting
├── 21. binary search
├── 22. binary tree/{level-order,pre-order,in-order,post-order}
├── 23. binary search tree
├── 24. heaps
├── 25. tries
├── 26. graph - bfs
├── 27. graph - dfs
├── 28. greedy algorithms
├── 29. knapsack patterns
└── 30. dynamic programming
```

## Progress

Files that map to a LeetCode problem open their javadoc with the LC
reference (e.g. `LeetCode 121 - Best Time to Buy and Sell Stock`).
Files without that header are foundational exercises.

| # | Topic | Total | LeetCode |
|---|---|---|---|
| 00 | Foundation | 21 | LC 7, 50, 258, 704, 912 + 8 print patterns |
| 01 | Array | 8 | LC 1, 75, 121, 189, 268, 283 |
| 02 | String | 5 | LC 14, 125, 151, 242, 443 |
| 03 | Bit Manipulation | 4 | LC 136, 191, 231, 260 |
| 04 | Hash Tables | 3 | LC 49, 169, 217 |
| 05 | Two Pointers | 3 | LC 11, 15, 167 |
| 06 | Prefix Sum | 2 | LC 303, 560 |
| 07 | Sliding Window - Fixed Size | 2 | (~LC 643) |
| 08 | Sliding Window - Dynamic Size | 2 | LC 3 |
| 09 | Kadane's Algorithm | 2 | LC 53, 918 |
| 10 | Matrix (2D Array) | 3 | LC 48, 54, 867 |
| 11 | LinkedList | 2 | LC 19, 21 |
| 12 | LinkedList In-place Reversal | 2 | LC 92, 206 |
| 13 | Fast and Slow Pointers | 3 | LC 141, 287, 876 |
| 14 | Stacks | 2 | LC 20, 155 |
| 15 | Monotonic Stack | 2 | LC 42 |
| 16 | Queues | 2 | LC 232, 239 |
| 17 | Recursion | 5 | LC 46, 50, 78, 509 |
| 18 | Backtracking | 3 | LC 51, 77, 79 |
| 19 | Divide & Conquer | 2 | LC 53 |
| 20 | Advanced Sorting | 3 | LC 280, 912 |
| 21 | Binary Search | 3 | LC 33, 34, 162 |
| 22 | Binary Tree (4 traversal subfolders) | 9 | LC 94, 102, 104, 144, 145, 226, 230, 543 |
| 23 | Binary Search Tree | 3 | LC 98, 235, 701 |
| 24 | Heaps | 3 | LC 215, 347 |
| 25 | Tries | 2 | LC 208, 211 |
| 26 | Graph - BFS | 2 | LC 200, 994 |
| 27 | Graph - DFS | 2 | LC 200, 207 |
| 28 | Greedy Algorithms | 3 | LC 55, 134, 435 |
| 29 | Knapsack Patterns | 3 | LC 322, 416 |
| 30 | Dynamic Programming | 4 | LC 70, 198, 300, 1143 |

## File Naming

Each problem file follows `Q<NN>_<Title>.java`, where `NN` is the problem's
position in the topic's learning sequence. The order is encoded in each
topic's README so files sort the same way on disk.

## How to Run

```bash
# Most topics are flat — single folder, single classpath:
javac "01. array/Q01_TwoSum.java"
java -cp "01. array" Q01_TwoSum

# Foundation is split into patterns/basics/sorting/searching subfolders:
javac "00. foundation/sorting/Q04_MergeSort.java"
java -cp "00. foundation/sorting" Q04_MergeSort
```
