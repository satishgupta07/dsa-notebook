# 00. Foundation

Core concepts to understand before diving into specific data structures and algorithms.

## Topics

- Big-O Notation
- Time & Space Complexity
- Recursion basics
- Java collections overview (`Array`, `ArrayList`, `HashMap`, `LinkedList`, `Stack`, `Queue`, `PriorityQueue`)

## Time & Space Complexity

| Notation | Name | Example |
|---|---|---|
| O(1) | Constant | Array access by index |
| O(log n) | Logarithmic | Binary search |
| O(n) | Linear | Linear search |
| O(n log n) | Linearithmic | Merge sort, quicksort (avg) |
| O(n²) | Quadratic | Bubble sort, nested loops |
| O(2ⁿ) | Exponential | Recursive Fibonacci |
| O(n!) | Factorial | Permutations |

## Data Structure Operations

| Structure | Access | Search | Insert | Delete |
|---|---|---|---|---|
| Array | O(1) | O(n) | O(n) | O(n) |
| Linked List | O(n) | O(n) | O(1) | O(1) |
| Stack | O(n) | O(n) | O(1) | O(1) |
| Queue | O(n) | O(n) | O(1) | O(1) |
| Hash Table | N/A | O(1) avg | O(1) avg | O(1) avg |
| BST | O(log n) avg | O(log n) avg | O(log n) avg | O(log n) avg |
| Heap | N/A | O(n) | O(log n) | O(log n) |

## Sorting Algorithms

| Algorithm | Best | Average | Worst | Space |
|---|---|---|---|---|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) | O(1) |

## Reference Implementations

Organised into four subfolders by purpose.

### [patterns/](patterns/) — print/shape patterns

Loop-control warm-ups: half pyramid, full pyramid, diamond, hollow diamond,
Floyd's triangle, Pascal's triangle, butterfly. Builds nested-loop intuition.

### [basics/](basics/) — number theory & digit manipulation

| # | Algorithm | LeetCode | File |
|---|---|---|---|
| 1 | Prime Check | — | [basics/Q01_PrimeCheck.java](basics/Q01_PrimeCheck.java) |
| 2 | Sieve of Eratosthenes | — | [basics/Q02_SieveOfEratosthenes.java](basics/Q02_SieveOfEratosthenes.java) |
| 3 | GCD (Euclidean) | — | [basics/Q03_GCD.java](basics/Q03_GCD.java) |
| 4 | LCM | — | [basics/Q04_LCM.java](basics/Q04_LCM.java) |
| 5 | Reverse Number | ~LC 7 | [basics/Q05_ReverseNumber.java](basics/Q05_ReverseNumber.java) |
| 6 | Armstrong Number | — | [basics/Q06_ArmstrongNumber.java](basics/Q06_ArmstrongNumber.java) |
| 7 | Sum of Digits | ~LC 258 | [basics/Q07_SumOfDigits.java](basics/Q07_SumOfDigits.java) |

### [sorting/](sorting/) — comparison sorts

| # | Algorithm | LeetCode | File |
|---|---|---|---|
| 1 | Bubble Sort | — | [sorting/Q01_BubbleSort.java](sorting/Q01_BubbleSort.java) |
| 2 | Selection Sort | — | [sorting/Q02_SelectionSort.java](sorting/Q02_SelectionSort.java) |
| 3 | Insertion Sort | — | [sorting/Q03_InsertionSort.java](sorting/Q03_InsertionSort.java) |
| 4 | Merge Sort | LC 912 | [sorting/Q04_MergeSort.java](sorting/Q04_MergeSort.java) |
| 5 | Quick Sort | LC 912 | [sorting/Q05_QuickSort.java](sorting/Q05_QuickSort.java) |

### [searching/](searching/) — search algorithms

| # | Algorithm | LeetCode | File |
|---|---|---|---|
| 1 | Binary Search | LC 704 | [searching/Q01_BinarySearch.java](searching/Q01_BinarySearch.java) |

## Reference

- [DSA-Java-Revision-Guide.md § 13. Sorting Algorithms](../../DSA-Java-Revision-Guide.md#13-sorting-algorithms)
- [DSA-Java-Revision-Guide.md § 14. Binary Search](../../DSA-Java-Revision-Guide.md#14-binary-search)
- [DSA-Java-Revision-Guide.md § 21. Mathematical Algorithms and Concepts](../../DSA-Java-Revision-Guide.md#21-mathematical-algorithms-and-concepts)
