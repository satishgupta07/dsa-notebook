# DSA Handbook

*Java Quick Reference — Print Edition*

Theory and Java implementations for core data structures and algorithms, organized for quick last-minute revision before coding interviews. Pseudocode precedes each implementation; only Java code is included.

## Table of Contents

**Fundamental Data Structures**

- [1. Arrays in Data Structures and Algorithms](#1-arrays-in-data-structures-and-algorithms)
- [2. String Algorithms and Techniques](#2-string-algorithms-and-techniques)
- [3. Linked List Data Structure](#3-linked-list-data-structure)
- [4. Stack Data Structure](#4-stack-data-structure)
- [5. Queue Data Structure](#5-queue-data-structure)
- [6. Hashing and Hash Tables](#6-hashing-and-hash-tables)

**Tree-Based Structures**

- [7. Tree Data Structure](#7-tree-data-structure)
- [8. Trie (Prefix Tree) Data Structure](#8-trie-prefix-tree-data-structure)
- [9. Heap and Priority Queue Data Structures](#9-heap-and-priority-queue-data-structures)

**Advanced Data Structures**

- [10. Matrix Data Structure and Algorithms](#10-matrix-data-structure-and-algorithms)
- [11. Graph Data Structure and Algorithms](#11-graph-data-structure-and-algorithms)
- [12. Interval Problems and Algorithms](#12-interval-problems-and-algorithms)

**Algorithmic Techniques**

- [13. Sorting Algorithms](#13-sorting-algorithms)
- [14. Binary Search](#14-binary-search)
- [15. Greedy Algorithms](#15-greedy-algorithms)
- [16. Recursion in Programming](#16-recursion-in-programming)
- [17. Dynamic Programming](#17-dynamic-programming)
- [18. Backtracking Algorithm](#18-backtracking-algorithm)
- [19. Cyclic Sort Algorithm](#19-cyclic-sort-algorithm)
- [20. Bit Manipulation Techniques](#20-bit-manipulation-techniques)
- [21. Mathematical Algorithms and Concepts](#21-mathematical-algorithms-and-concepts)

---

## 1. Arrays in Data Structures and Algorithms

*Fundamental Data Structures*

### Introduction

Arrays are fundamental data structures that store elements in contiguous memory locations. They are the building blocks for many other data structures and algorithms.

#### Basics

- An array is an **ordered set of similar data items**.
- All elements of an array are stored in **consecutive memory locations**.
- Elements share the **same data type** and are accessed using the same array name.
- Any element can be **accessed by index in O(1)** time. Indexing starts from 0, so `a[2]` is the third element.

### Prerequisites & Related Topics

#### Prerequisites

- Basic programming concepts (variables, loops, functions)
- Understanding of memory and indexing

#### Related Topics

- **Builds on**: Basic programming fundamentals
- **Used in**: Hashing, Sorting, Binary Search, Matrix, Heap, Stack, Queue
- **Techniques often combined**: Two Pointers, Sliding Window, Prefix Sum, Binary Search

### Pattern Recognition Guide

#### When to Use Arrays

**Keywords in problem**: "contiguous", "subarray", "consecutive", "in-place", "rotate", "reverse"

**Use Arrays when you see**:

- Need O(1) random access by index
- Working with fixed-size collections
- Problems involving subarrays or subsequences
- Sliding window problems (fixed or variable size)
- Two pointer problems on sorted data
- Prefix/suffix computations

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Two Pointers | "sorted array", "pair with sum", "remove duplicates" | Two Sum II, Container With Most Water |
| Sliding Window | "subarray of size k", "longest/shortest substring", "maximum sum" | Max Sum Subarray, Minimum Window |
| Prefix Sum | "range sum", "cumulative", "sum between indices" | Range Sum Query, Subarray Sum Equals K |
| Kadane's | "maximum subarray", "contiguous sum" | Maximum Subarray |
| In-place | "O(1) space", "modify in place", "without extra space" | Rotate Array, Move Zeroes |

#### When NOT to Use

- Frequent insertions/deletions in middle → use Linked List
- Need fast lookups by value → use Hashing
- Data is hierarchical → use Tree
- Need sorted order with dynamic insertions → use Heap

### Core Concepts

#### Important Terminologies

- **Array**: A collection of elements stored at contiguous memory locations
- **Subarray**: Contiguous elements within an array (e.g., [1,2,3] in [1,2,3,4])
- **Subset**: Some elements of the array in any order (e.g., {A[2], A[5], A[0]})
- **Subsequence**: Non-contiguous elements maintaining relative order (e.g., [1,3,4] in [1,2,3,4]). Every subsequence is also a subset, but not every subset is a subsequence.
- **Bitonic Array**: Array which first increases then decreases (e.g., [1,3,5,4,2])
- **Circular Array**: Array where we consider the first element as next to the last element
- **Matrix / 2D Array**: An array of arrays arranged in rows and columns, accessed as `A[row][col]`

#### Time Complexity Analysis

| Operation | Average Case | Worst Case |
| --- | --- | --- |
| Access | O(1) | O(1) |
| Search | O(n) | O(n) |
| Insertion | O(n) | O(n) |
| Deletion | O(n) | O(n) |
| Sort | O(n log n) | O(n²) |

#### Space Complexity

- **Linear Arrays**: O(n) where n is the size of array
- **2D Arrays**: O(m×n) where m and n are dimensions

### Common Java Methods

| Method | What it does |
| --- | --- |
| `arr.length` | Number of elements — a field, not a method call (no parentheses) |
| `Arrays.sort(arr)` | Sort ascending in place |
| `Arrays.sort(arr, from, to)` | Sort only a sub-range in place |
| `Arrays.fill(arr, val)` | Set every element to the same value |
| `Arrays.copyOf(arr, newLength)` | Copy into a new array, padding with 0 or truncating |
| `Arrays.copyOfRange(arr, from, to)` | Copy just a sub-range into a new array |
| `Arrays.asList(1, 2, 3)` | Fixed-size `List` view over boxed elements — can't add/remove, only set |
| `Arrays.equals(a, b)` | Element-wise equality (arrays don't override `.equals()`) |
| `Arrays.binarySearch(arr, key)` | Index of key in an already-sorted array |
| `Arrays.toString(arr)` | Printable form for debugging |

### Common Techniques

#### 1. Two Pointer Technique

Used when dealing with sorted arrays or pairs in array.

**Pseudocode:**

```
1. Initialize two pointers: left at start (index 0), right at end (last index)
2. While left pointer is less than right pointer:
   a. Calculate current sum = element at left + element at right
   b. If current sum equals target, return the indices [left, right]
   c. If current sum is less than target, move left pointer right (left++)
   d. If current sum is greater than target, move right pointer left (right--)
3. If no pair found, return empty result
```

```java
public int[] twoSum(int[] nums, int target) {
    int left = 0, right = nums.length - 1;
    while (left < right) {
        int sum = nums[left] + nums[right];
        if (sum == target) return new int[]{left, right};
        else if (sum < target) left++;
        else right--;
    }
    return new int[]{};
}
```

#### 2. Sliding Window

Useful for problems involving contiguous subarrays.

Fixed Size Sliding Window

Used when the window size `k` is constant.

**Pseudocode:**

```
1. Calculate the sum of first k elements (initial window)
2. Set max_sum = initial window sum
3. Slide the window from left to right:
   a. For each position i from k to end of array:
      - Subtract the element leaving the window (leftmost element)
      - Add the element entering the window (rightmost element)
      - Update max_sum if current window sum is greater
4. Return max_sum
```

```java
public int maxSumSubarray(int[] nums, int k) {
    int windowSum = 0;
    for (int i = 0; i < k; i++) windowSum += nums[i];
    int maxSum = windowSum;
    for (int i = k; i < nums.length; i++) {
        windowSum += nums[i] - nums[i - k];
        maxSum = Math.max(maxSum, windowSum);
    }
    return maxSum;
}
```

Variable Size Sliding Window

Used when the window size is dynamic and depends on a condition.

**Core Idea:**

Expand the window using the right pointer. If the window violates the condition, shrink it using the left pointer. We shrink the window whenever a duplicate character is found, and continue shrinking until the window becomes valid again. Continue until the window becomes valid again. Update the result during valid states.

**Pseudocode:**

1. Initialize left = 0
2. For each right from 0 to n-1: a. Add element at right to the window b. While window violates condition: c. Update answer
  - Remove element at left from window
  - Increment left
3. Return result

**Time Complexity:** O(n) Each element is added to the window once and removed at most once.

**Space Complexity:** O(n) In worst case, the set stores all unique characters.

```java
public int lengthOfLongestSubstring(String s) {
    HashSet<Character> set = new HashSet<>();
    int left = 0;
    int maxLength = 0;

    for (int right = 0; right < s.length(); right++) {
        while (set.contains(s.charAt(right))) {
            set.remove(s.charAt(left));
            left++;
        }

        set.add(s.charAt(right));
        maxLength = Math.max(maxLength, right - left + 1);
    }

    return maxLength;
}
```

##### Fixed vs Variable Sliding Window

| Feature | Fixed Size | Variable Size |
| --- | --- | --- |
| Window size | Constant (k) | Dynamic |
| Trigger | Size based | Condition based |
| Example | Max sum of size k | Longest substring without repeating characters |

#### 3. Prefix Sum

Optimal for range queries and cumulative computations.

**Pseudocode:**

```
1. Create a prefix array of size (n + 1), initialized with zeros
2. For each index i from 0 to n-1:
   a. prefix[i + 1] = prefix[i] + nums[i]
   (Each position stores sum of all elements from start up to that index)
3. Return the prefix array
   (To get sum of range [i, j]: prefix[j+1] - prefix[i])
```

```java
public int[] buildPrefixSum(int[] nums) {
    int[] prefix = new int[nums.length + 1];
    for (int i = 0; i < nums.length; i++) {
        prefix[i + 1] = prefix[i] + nums[i];
    }
    return prefix;
}
```

**Range Sum Query:** Once built, the sum of elements from index L to R is `prefixSum[R] - prefixSum[L - 1]` (or simply `prefixSum[R]` when L = 0) — an O(1) query after O(n) preprocessing.

**Bonus:** The same idea extends to a **prefix-XOR** array, which answers "XOR of values in range [L, R]" queries in O(1) as well.

#### 4. Kadane's Algorithm

For maximum subarray problems.

**Pseudocode:**

```
1. Initialize max_sum and current_sum with first element
2. For each element from index 1 to end:
   a. current_sum = maximum of (current element, current_sum + current element)
      (Decide: start fresh from current element OR extend previous subarray)
   b. max_sum = maximum of (max_sum, current_sum)
      (Track the best sum seen so far)
3. Return max_sum
```

```java
public int kadane(int[] nums) {
    int maxSum = nums[0], currentSum = nums[0];
    for (int i = 1; i < nums.length; i++) {
        currentSum = Math.max(nums[i], currentSum + nums[i]);
        maxSum = Math.max(maxSum, currentSum);
    }
    return maxSum;
}
```

#### 5. Carry Forward

Carry forward reuses a value computed during traversal **without storing it** — the running calculation itself becomes part of the answer, saving space.

**Example:** Count index pairs (i, j) with i < j, where A[i] is odd and A[j] is even. While scanning left to right, track a running count of odd elements seen so far; whenever an even element is found, add that running count to the answer.

```
countOdd = 0, answer = 0
for i from 0 to n - 1:
    if A[i] is odd: countOdd += 1
    else: answer += countOdd
return answer
```

**Time Complexity:** O(n) **Space Complexity:** O(1) — no extra array is stored.

#### 6. Contribution Technique

Used when the answer can be built by **summing the contribution of each element** individually via a formula, instead of recomputing overlapping work.

**Example:** Sum of all subarray sums = sum of (A[i] × number of subarrays containing A[i]). Element at index i appears in `(i + 1) * (n - i)` subarrays, so this avoids enumerating every subarray explicitly.

**Time Complexity:** O(n) instead of O(n&sup2;) or O(n&sup3;) brute force **Space Complexity:** O(1)

#### 7. Prefix Sum for 2D Arrays (Submatrix Sum Queries)

Extends the 1D prefix sum idea to matrices, answering the **sum of any submatrix** in O(1) after O(n·m) preprocessing.

**Brute Force:** For each query, iterate every cell in the submatrix and sum it directly.

```
function eachQuery(mat, x, y, u, v):
    sum = 0
    for i from x to u:
        for j from y to v:
            sum += mat[i][j]
    return sum
```

**Time Complexity:** O(N × M) per query **Space Complexity:** O(1)

**Optimized (2D Prefix Sum):** Precompute a prefix matrix where each cell holds the sum of everything above and to the left of it (inclusive), then answer each query in O(1) using inclusion-exclusion.

```
function buildPrefixMatrix(mat):
    prefix = new matrix of same size, all zeros
    for i from 0 to N - 1:
        for j from 0 to M - 1:
            above = (i > 0) ? prefix[i-1][j] : 0
            left  = (j > 0) ? prefix[i][j-1] : 0
            diag  = (i > 0 and j > 0) ? prefix[i-1][j-1] : 0
            prefix[i][j] = above + left - diag + mat[i][j]
    return prefix

function query(prefix, x, y, u, v):
    // sum of submatrix with top-left (x, y) and bottom-right (u, v)
    total = prefix[u][v]
    if (x > 0) total -= prefix[x-1][v]
    if (y > 0) total -= prefix[u][y-1]
    if (x > 0 and y > 0) total += prefix[x-1][y-1]
    return total
```

**Time Complexity:** O(1) per query, O(N × M) preprocessing **Space Complexity:** O(N × M)

### Edge Cases to Consider

- Empty array
- Array with single element
- Array with all negative values
- Array with duplicates
- Array with overflow potential
- Sorted vs unsorted arrays
- Circular array scenarios

### Common Pitfalls

1. Off-by-one errors in array indexing
2. Not handling array bounds properly
3. Assuming array is sorted when it's not
4. Ignoring integer overflow
5. Not considering memory constraints for large arrays

### Practice Problems by Difficulty

#### Easy

1. Two Sum (LC #1)
2. Best Time to Buy and Sell Stock (LC #121)
3. Contains Duplicate (LC #217)

#### Medium

1. Maximum Subarray (LC #53)
2. Find All Anagrams in a String (LC #438)
3. Container With Most Water (LC #11)
4. Subarray Sum Equals K (LC #560)

#### Hard

1. First Missing Positive (LC #41)
2. Median of Two Sorted Arrays (LC #4)
3. Maximum Rectangle (LC #85)

### Worked Example: First Missing Positive

Given an integer array with no duplicates, find the first missing positive integer (Hard problem #1 above, LC #41).

**Example:** A = [10, 15, 3, 2, 8] → 1 is missing. A = [10, 3, 1, 2, 5, -8, -3, 4] → 6 is the first missing positive.

**Approach 1 (Brute Force):** Search for each number from 1 to N in the array; if all are present, the answer is N + 1.

**Time Complexity:** O(N&sup2;) **Space Complexity:** O(1)

**Approach 2 (Sort First):** Sort the array, then scan from the first positive integer, checking for the first break in the consecutive sequence starting from 1.

**Time Complexity:** O(N log N) **Space Complexity:** O(1)

**Approach 3 (Visited Array):** Use an auxiliary boolean array to mark which values from 1 to N are present, then scan it for the first missing value.

**Time Complexity:** O(N) **Space Complexity:** O(N)

**Approach 4 (In-place Index Swapping, Optimal):** Since there are no duplicates, every value in range [1, N] belongs at index (value - 1). Swap each such value into its correct position; afterward, the first index i where `A[i] != i + 1` gives the answer.

```java
public int firstMissingPositive(ArrayList<Integer> A) {
    int n = A.size();
    for (int i = 0; i < n; i++) {
        if (A.get(i) > 0 && A.get(i) <= n) {
            int pos = A.get(i) - 1;
            if (A.get(pos) != A.get(i)) {
                Collections.swap(A, pos, i);
                i--;
            }
        }
    }
    for (int i = 0; i < n; i++) {
        if (A.get(i) != i + 1)
            return (i + 1);
    }
    return n + 1;
}
```

**Time Complexity:** O(N) **Space Complexity:** O(1)

### Real-World Applications

1. **Image Processing**: Pixels in images are stored as 2D arrays
2. **Database Systems**: Array-based indices for faster lookups
3. **Memory Management**: Contiguous memory allocation
4. **Video Games**: Collision detection using grid arrays
5. **Scientific Computing**: Matrix operations in numerical analysis

### Advanced Topics

1. **Dynamic Arrays**: Implementation and amortized analysis
2. **Sparse Arrays**: Efficient storage for arrays with many default values
3. **Array-based Data Structures**:
  - Heap
  - Hash Table
  - Stack
  - Queue

### FAQ Section

**Q: When should I use Two Pointers vs Sliding Window?** A: Use Two Pointers when you need to find pairs or compare elements from both ends (e.g., sorted array, palindrome). Use Sliding Window for problems involving contiguous subarrays of fixed or variable size (e.g., max sum subarray, longest substring).

**Q: How do I decide between O(n²) brute force and O(n) optimized solution?** A: Check constraints. If n ≤ 1000, O(n²) is usually acceptable. For n ≤ 10⁵ or 10⁶, you need O(n) or O(n log n). Always start with brute force to understand the problem, then optimize.

**Q: What's the difference between subarray and subsequence?** A: Subarray is contiguous (elements must be adjacent), e.g., [2,3] in [1,2,3,4]. Subsequence maintains relative order but doesn't need to be contiguous, e.g., [1,3] in [1,2,3,4].

**Q: How do I handle array index out of bounds errors?** A: Always validate indices before accessing. Use conditions like `if (i >= 0 && i < n)`. For sliding windows, ensure `right < n` before expansion and `left <= right` during contraction.

**Q: When should I sort the array first?** A: Sort when the problem involves finding pairs/triplets with target sum, removing duplicates, or when ordering doesn't affect the answer but enables efficient algorithms like binary search or two pointers.

### Interview Tips

1. Always clarify input constraints and array properties
2. Consider time/space complexity requirements
3. Look for sorting requirements or if input is already sorted
4. Consider using standard library functions when appropriate
5. Test your solution with edge cases before finalizing

---

## 2. String Algorithms and Techniques

*Fundamental Data Structures*

### Introduction

String manipulation and pattern matching are fundamental in computer science. Understanding string algorithms is crucial for text processing, pattern matching, and many real-world applications like text editors, compilers, and search engines.

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (strings are character arrays)
- Basic understanding of ASCII/Unicode
- Hashing (for rolling hash, pattern matching)

#### Related Topics

- **Builds on**: Arrays (character array operations)
- **Often uses**: Hashing (anagrams, Rabin-Karp), Two Pointers, Sliding Window
- **Advanced structures**: Trie (prefix-based operations)

### Pattern Recognition Guide

#### When to Use String Algorithms

**Keywords in problem**: "string", "substring", "pattern", "anagram", "palindrome", "parse"

**Use String techniques when you see**:

- Pattern matching or searching
- Anagram or permutation detection
- Palindrome problems
- String transformation
- Parsing or tokenization

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Sliding Window | "substring", "longest without repeating", "anagram in" | Longest Substring, Find Anagrams |
| Two Pointers | "palindrome", "reverse", "compare from ends" | Valid Palindrome, Reverse String |
| Hashing | "anagram", "frequency", "first unique" | Valid Anagram, Group Anagrams |
| Pattern Matching | "find pattern", "strStr", "needle in haystack" | Implement strStr, KMP problems |
| DP on Strings | "edit distance", "longest common", "regex" | Edit Distance, LCS, Regex Match |
| Trie | "prefix", "autocomplete", "word search" | Implement Trie, Word Search II |

#### When NOT to Use

- Problem is purely numeric → use Math or Arrays
- Need complex pattern logic → consider Trie or regex
- Character-level operations not needed → might be simpler

#### Common String Techniques

| Technique | When to Use | Complexity |
| --- | --- | --- |
| Sorting chars | Anagram comparison | O(n log n) |
| Hash/Counter | Frequency comparison | O(n) |
| KMP | Multiple pattern searches | O(n + m) |
| Rabin-Karp | Rolling hash, multiple patterns | O(n + m) avg |

### Core Concepts

#### Important Terminologies

- **String**: Sequence of characters
- **Substring**: Contiguous sequence within string
- **Subsequence**: Characters in order (not necessarily contiguous)
- **Prefix**: Beginning part of string
- **Suffix**: Ending part of string
- **Pattern**: String to search for
- **Text**: String to search in
- **Palindrome**: Reads same forward and backward
- **Anagram**: Same characters in different order
- **Rolling Hash**: Hash that updates efficiently
- **Edit Distance**: Minimum operations to transform string

#### String Properties

1. **Immutability**: Strings may be immutable (language dependent)
2. **Indexing**: Zero-based access to characters
3. **Length**: Number of characters
4. **Character Set**: ASCII, Unicode, etc.
5. **Case Sensitivity**: Upper vs lowercase

#### Time Complexity Analysis

| Operation | Average Case | Worst Case |
| --- | --- | --- |
| Access | O(1) | O(1) |
| Search | O(n) | O(n) |
| Insert/Delete | O(n) | O(n) |
| Concatenate | O(n+m) | O(n+m) |
| Pattern Match (Naive) | O(nm) | O(nm) |
| Pattern Match (KMP) | O(n+m) | O(n+m) |
| Rabin-Karp | O(n+m) | O(nm) |

Where:

- n = length of text
- m = length of pattern

### Implementation Patterns

#### 1. String Matching (KMP Algorithm)

**Pseudocode:**

```
Build LPS (Longest Proper Prefix Suffix) array:
1. lps[0] = 0, length = 0, i = 1
2. While i < pattern length:
   a. If pattern[i] == pattern[length]: lps[i++] = ++length
   b. Else if length != 0: length = lps[length-1]
   c. Else: lps[i++] = 0

KMP Search:
1. Build LPS for pattern
2. Compare text and pattern; on mismatch, use LPS to skip
```

```java
public int strStr(String haystack, String needle) {
    int[] lps = computeLPS(needle);
    int i = 0, j = 0;
    while (i < haystack.length()) {
        if (haystack.charAt(i) == needle.charAt(j)) { i++; j++; }
        if (j == needle.length()) return i - j;
        else if (i < haystack.length() && haystack.charAt(i) != needle.charAt(j)) {
            if (j != 0) j = lps[j - 1];
            else i++;
        }
    }
    return -1;
}
private int[] computeLPS(String pattern) {
    int[] lps = new int[pattern.length()];
    int len = 0, i = 1;
    while (i < pattern.length()) {
        if (pattern.charAt(i) == pattern.charAt(len)) lps[i++] = ++len;
        else if (len != 0) len = lps[len - 1];
        else lps[i++] = 0;
    }
    return lps;
}
```

#### 2. Rabin-Karp Algorithm

**Pseudocode:**

```
1. Compute hash of pattern and first window of text
2. For each window position:
   a. If hashes match: verify with string comparison
   b. Slide window: remove leading char, add trailing char
      new_hash = (old_hash - old_char × highest_power) × base + new_char
3. Return all matching positions
```

```java
public List<Integer> rabinKarp(String text, String pattern) {
    List<Integer> result = new ArrayList<>();
    int n = text.length(), m = pattern.length();
    if (m > n) return result;
    long prime = 101, d = 256, h = 1;
    for (int i = 0; i < m - 1; i++) h = (h * d) % prime;
    long patHash = 0, winHash = 0;
    for (int i = 0; i < m; i++) {
        patHash = (d * patHash + pattern.charAt(i)) % prime;
        winHash = (d * winHash + text.charAt(i)) % prime;
    }
    for (int i = 0; i <= n - m; i++) {
        if (patHash == winHash && text.substring(i, i + m).equals(pattern)) result.add(i);
        if (i < n - m) {
            winHash = (d * (winHash - text.charAt(i) * h) + text.charAt(i + m)) % prime;
            if (winHash < 0) winHash += prime;
        }
    }
    return result;
}
```

#### 3. Palindrome Check

**Pseudocode:**

```
Simple check: s == reverse(s)

Longest palindromic substring (expand around center):
1. For each position i:
   a. Expand from (i, i) for odd length palindromes
   b. Expand from (i, i+1) for even length palindromes
   c. Track longest found
Expand: while s[left] == s[right], extend outward
```

```java
public boolean isPalindrome(String s) {
    int left = 0, right = s.length() - 1;
    while (left < right) {
        while (left < right && !Character.isLetterOrDigit(s.charAt(left))) left++;
        while (left < right && !Character.isLetterOrDigit(s.charAt(right))) right--;
        if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right)))
            return false;
        left++; right--;
    }
    return true;
}
```

#### 4. Anagram Detection

**Pseudocode:**

```
Check if two strings are anagrams:
- Compare character frequency counts of both strings

Find all anagrams of pattern p in string s:
1. Create frequency count of pattern p
2. Use sliding window of size len(p):
   a. Add new character to window count
   b. Remove leftmost character when window exceeds pattern length
   c. If window count equals pattern count: found anagram at position i - len(p) + 1
3. Return all starting indices
```

```java
public List<Integer> findAnagrams(String s, String p) {
    List<Integer> result = new ArrayList<>();
    if (s.length() < p.length()) return result;
    int[] pCount = new int[26], sCount = new int[26];
    for (char c : p.toCharArray()) pCount[c - 'a']++;
    for (int i = 0; i < s.length(); i++) {
        sCount[s.charAt(i) - 'a']++;
        if (i >= p.length()) sCount[s.charAt(i - p.length()) - 'a']--;
        if (Arrays.equals(pCount, sCount)) result.add(i - p.length() + 1);
    }
    return result;
}
```

#### 5. String Compression

**Pseudocode:**

```
Run-length encoding:
1. Use write pointer and anchor pointer
2. For each position (read):
   a. If next char different or at end:
      - Write char at anchor position
      - If count > 1: write count digits
      - Move anchor to next position
3. Return write pointer (new length)
```

```java
public int compress(char[] chars) {
    int write = 0, anchor = 0;
    for (int read = 0; read < chars.length; read++) {
        if (read + 1 == chars.length || chars[read + 1] != chars[read]) {
            chars[write++] = chars[anchor];
            if (read > anchor) {
                for (char c : String.valueOf(read - anchor + 1).toCharArray())
                    chars[write++] = c;
            }
            anchor = read + 1;
        }
    }
    return write;
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `str.length()` | Character count |
| `str.charAt(i)` | Character at index i |
| `str.substring(begin, end)` | Extract a range — `end` is exclusive |
| `str.indexOf(x)` / `lastIndexOf(x)` | First / last position of a character or substring, or -1 |
| `str.split(regex)` | Break into an array on a delimiter pattern |
| `str.toCharArray()` | Convert to a mutable `char[]` for in-place-style work |
| `str.equals(other)` / `equalsIgnoreCase(other)` | Content comparison — never use `==` for strings |
| `str.trim()` / `strip()` | Remove leading/trailing whitespace |
| `str.replace(a, b)` | Replace all occurrences |
| `new StringBuilder().append(x).reverse().toString()` | Efficient mutable string building — string concatenation in a loop is O(n&sup2;), `StringBuilder` is O(n) |
| `Character.isDigit(c)` / `isLetter(c)` / `toLowerCase(c)` | Per-character classification and case conversion |

### Common Techniques

#### 1. Sliding Window

**Pseudocode:**

```
Longest substring without repeating characters:
1. Use hash map to store last seen index of each character
2. Maintain window start pointer
3. For each character at index i:
   a. If character seen before AND its last index >= window start:
      - Move window start to (last_index + 1)
   b. Else: update max_length = max(max_length, i - start + 1)
   c. Update character's last seen index to i
4. Return max_length
```

```java
public int lengthOfLongestSubstring(String s) {
    Map<Character, Integer> charIndex = new HashMap<>();
    int maxLen = 0, start = 0;
    for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        if (charIndex.containsKey(c) && charIndex.get(c) >= start)
            start = charIndex.get(c) + 1;
        else
            maxLen = Math.max(maxLen, i - start + 1);
        charIndex.put(c, i);
    }
    return maxLen;
}
```

#### 2. Two Pointers

**Pseudocode:**

```
Reverse string in-place:
1. Set left = 0, right = length - 1
2. While left < right:
   a. Swap s[left] and s[right]
   b. left++, right--
```

```java
public void reverseString(char[] s) {
    int left = 0, right = s.length - 1;
    while (left < right) {
        char temp = s[left];
        s[left++] = s[right];
        s[right--] = temp;
    }
}
```

### Edge Cases to Consider

1. Empty string
2. Single character string
3. All same characters
4. Special characters
5. Unicode characters
6. Whitespace
7. Case sensitivity
8. Very long strings
9. Pattern longer than text
10. Overlapping patterns

### Common Pitfalls

1. Not handling empty strings
2. Incorrect case handling
3. Buffer overflow
4. Unicode issues
5. Inefficient concatenation
6. Memory leaks
7. Off-by-one errors
8. Incorrect boundary checks

### Practice Problems by Difficulty

#### Easy

1. Valid Anagram (LC #242)
2. Reverse String (LC #344)
3. First Unique Character (LC #387)

#### Medium

1. Longest Substring Without Repeating Characters (LC #3)
2. Group Anagrams (LC #49)
3. Longest Palindromic Substring (LC #5)
4. String to Integer (atoi) (LC #8)

#### Hard

1. Regular Expression Matching (LC #10)
2. Minimum Window Substring (LC #76)
3. Text Justification (LC #68)

### Real-World Applications

1. **Text Editors**:
  - Search and replace
  - Syntax highlighting
2. **Compilers**:
  - Lexical analysis
  - Pattern matching
3. **Search Engines**:
  - Pattern matching
  - Relevance ranking
4. **Bioinformatics**:
  - DNA sequence matching
  - Protein analysis
5. **Data Validation**:
  - Input sanitization
  - Format checking
6. **Natural Language Processing**:
  - Text analysis
  - Language detection

### Advanced Topics

1. **String Matching Algorithms**:
  - Boyer-Moore
  - Aho-Corasick
2. **Suffix Arrays/Trees**:
  - Construction
  - Applications
3. **Regular Expressions**:
  - Pattern compilation
  - Efficient matching
4. **Unicode Handling**:
  - Normalization
  - Collation
5. **String Distance Metrics**:
  - Levenshtein
  - Hamming

### FAQ Section

**Q: When should I use KMP vs Rabin-Karp for pattern matching?** A: KMP is better for single pattern search with guaranteed O(n+m). Rabin-Karp is better for multiple pattern search or when you want simpler code (rolling hash). Rabin-Karp has O(nm) worst case due to hash collisions but O(n+m) average.

**Q: How do I efficiently check if two strings are anagrams?** A: (1) Sort both and compare - O(n log n), (2) Use character frequency count/hash map - O(n), (3) Use a single array of size 26 for lowercase letters. Method 2/3 is preferred for efficiency.

**Q: How do I handle case sensitivity in string problems?** A: Always clarify with interviewer. Common approaches: (1) Convert to lowercase at start, (2) Use case-insensitive comparison, (3) Treat as separate characters. Document your assumption.

**Q: What's the best way to build strings in a loop?** A: Use StringBuilder (Java) or list with join (Python) instead of string concatenation. String concatenation creates new string objects each time: O(n²) total. StringBuilder/list.join: O(n) total.

**Q: When should I use Trie vs HashMap for string problems?** A: Use Trie for prefix-based operations (autocomplete, prefix search, word validation with wildcards). Use HashMap for exact lookups, frequency counting, or when memory is constrained. Trie has O(m) operations where m is string length.

### Interview Tips

1. Clarify string properties
2. Consider case sensitivity
3. Handle special characters
4. Check for constraints
5. Consider space optimization
6. Use built-in functions wisely
7. Test with edge cases
8. Consider performance
9. Handle invalid input
10. Think about scalability

---

## 3. Linked List Data Structure

*Fundamental Data Structures*

### Introduction

A linked list is a linear data structure where elements are stored in nodes, and each node points to the next node in the sequence. Unlike arrays, linked lists don't require contiguous memory allocation.

### Prerequisites & Related Topics

#### Prerequisites

- Basic programming (pointers/references concept)
- Understanding of memory allocation
- Arrays (for comparison and understanding trade-offs)

#### Related Topics

- **Compare with**: Arrays (trade-offs in access vs insertion)
- **Used in**: Hashing (chaining for collision resolution), Stack and Queue (alternative implementations)
- **Techniques**: Two Pointers (fast/slow), Recursion (recursive operations)

### Pattern Recognition Guide

#### When to Use Linked List

**Keywords in problem**: "linked list", "node", "next pointer", "reverse", "merge lists", "cycle"

**Use Linked List when you see**:

- Frequent insertions/deletions at arbitrary positions
- Unknown size with frequent modifications
- Need to reverse or reorder nodes
- Cycle detection problems
- Merging sorted sequences

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Fast/Slow Pointers | "cycle", "middle element", "palindrome" | Linked List Cycle, Middle of List |
| Reverse | "reverse list", "reverse between", "k-group" | Reverse Linked List, Reverse K-Group |
| Merge | "merge sorted lists", "combine lists" | Merge Two Sorted Lists, Merge K Lists |
| Two Pointers | "nth from end", "remove nth", "intersection" | Remove Nth From End, Intersection Point |
| Dummy Node | "insert/delete at head", "simplify edge cases" | Add Two Numbers, Remove Duplicates |
| In-place Modify | "reorder", "partition", "rearrange" | Reorder List, Partition List |

#### When NOT to Use

- Need random access by index → use Arrays
- Frequent lookups by value → use Hashing
- Need sorted order with fast search → use BST or sorted Arrays
- Memory overhead is a concern (pointers add overhead)

### Core Concepts

#### Important Terminologies

- **Node**: Basic unit containing data and pointer(s)
- **Head**: First node of the linked list
- **Tail**: Last node of the linked list
- **Singly Linked List**: Each node has one pointer to next node
- **Doubly Linked List**: Each node has pointers to next and previous nodes
- **Circular Linked List**: Last node points back to first node
- **Dummy Node**: Extra node used to handle edge cases

#### Time Complexity Analysis

| Operation | Singly Linked | Doubly Linked |
| --- | --- | --- |
| Access | O(n) | O(n) |
| Search | O(n) | O(n) |
| Insert at Head | O(1) | O(1) |
| Insert at Tail | O(1)* | O(1) |
| Delete at Head | O(1) | O(1) |
| Delete at Tail | O(n) | O(1) |
| Insert at Position | O(n) | O(n) |
| Delete at Position | O(n) | O(n) |

*O(1) if we maintain tail pointer

#### Space Complexity

- **Singly Linked**: O(n) with 1 pointer per node
- **Doubly Linked**: O(n) with 2 pointers per node
- **Memory Overhead**: Higher than arrays due to pointers

### Implementation

#### Singly Linked List

**Pseudocode:**

```
Node: value, next pointer

Insert at head:
1. Create new node with value
2. new_node.next = head
3. head = new_node

Delete at head:
1. Store head value
2. head = head.next
3. Return stored value
```

```java
class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

class SinglyLinkedList {
    ListNode head;
    int size = 0;
    
    void insertAtHead(int val) {
        ListNode newNode = new ListNode(val);
        newNode.next = head;
        head = newNode;
        size++;
    }
    
    Integer deleteAtHead() {
        if (head == null) return null;
        int val = head.val;
        head = head.next;
        size--;
        return val;
    }
    
    int getSize() { return size; }
}
```

**Traversal gotcha:** Never advance the `head` reference itself while traversing — use a temporary pointer (`temp = head; temp = temp.next;`) or you'll permanently lose access to the start of the list. Also guard against the empty-list case: looping while `temp != null && temp.next != null` (not just `temp.next != null`) avoids a null-pointer exception when the list is empty.

#### Doubly Linked List

**Pseudocode:**

```
Node: value, next pointer, prev pointer

Insert at head:
1. Create new node
2. new_node.next = head
3. If head exists: head.prev = new_node
4. head = new_node, update tail if needed

Insert at tail:
1. Create new node
2. new_node.prev = tail
3. If tail exists: tail.next = new_node
4. tail = new_node, update head if needed
```

```java
class DoublyListNode {
    int val;
    DoublyListNode next, prev;
    DoublyListNode(int val) { this.val = val; }
}

class DoublyLinkedList {
    DoublyListNode head, tail;
    int size = 0;
    
    void insertAtHead(int val) {
        DoublyListNode newNode = new DoublyListNode(val);
        if (head == null) { head = tail = newNode; }
        else { newNode.next = head; head.prev = newNode; head = newNode; }
        size++;
    }
    
    void insertAtTail(int val) {
        DoublyListNode newNode = new DoublyListNode(val);
        if (tail == null) { head = tail = newNode; }
        else { newNode.prev = tail; tail.next = newNode; tail = newNode; }
        size++;
    }
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| Custom `ListNode` | Interview problems almost always define their own node class rather than using a built-in one |
| `LinkedList<T>` | The JDK's doubly-linked list — implements both `List` and `Deque` |
| `list.addFirst(x)` / `addLast(x)` | Insert at either end in O(1) |
| `list.removeFirst()` / `removeLast()` | Remove from either end in O(1) |
| `list.peekFirst()` / `peekLast()` | Look at either end without removing |
| `list.get(i)` | Indexed access — O(n), since it's a linked structure, not an array |

### Common Techniques

#### 1. Floyd's Cycle Detection (Tortoise and Hare)

**Pseudocode:**

```
1. Initialize slow = head, fast = head
2. While fast and fast.next exist:
   a. slow = slow.next (move 1 step)
   b. fast = fast.next.next (move 2 steps)
   c. If slow == fast: cycle detected, return true
3. Return false (no cycle - fast reached end)
```

```java
public boolean hasCycle(ListNode head) {
    if (head == null) return false;
    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
        if (slow == fast) return true;
    }
    return false;
}
```

#### 2. Reverse Linked List

**Pseudocode:**

```
1. Initialize prev = null, curr = head
2. While curr is not null:
   a. Store next = curr.next
   b. Reverse pointer: curr.next = prev
   c. Move prev = curr
   d. Move curr = next
3. Return prev (new head)
```

```java
public ListNode reverseList(ListNode head) {
    ListNode prev = null, curr = head;
    while (curr != null) {
        ListNode next = curr.next;
        curr.next = prev;
        prev = curr;
        curr = next;
    }
    return prev;
}
```

#### 3. Merge Two Sorted Lists

**Pseudocode:**

```
1. Create dummy node, set curr = dummy
2. While both lists have nodes:
   a. If l1.val <= l2.val: curr.next = l1, l1 = l1.next
   b. Else: curr.next = l2, l2 = l2.next
   c. curr = curr.next
3. Attach remaining list: curr.next = l1 or l2
4. Return dummy.next
```

```java
public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
    ListNode dummy = new ListNode(0), curr = dummy;
    while (l1 != null && l2 != null) {
        if (l1.val <= l2.val) { curr.next = l1; l1 = l1.next; }
        else { curr.next = l2; l2 = l2.next; }
        curr = curr.next;
    }
    curr.next = (l1 != null) ? l1 : l2;
    return dummy.next;
}
```

#### 4. Find Middle of Linked List

Use the same slow/fast pointer idea as cycle detection: the slow pointer advances one node per step while the fast pointer advances two. When the fast pointer reaches the end, the slow pointer is at the middle (for even-length lists, this lands on the second of the two middle nodes).

```
1. Initialize slow = head, fast = head
2. While fast is not null and fast.next is not null:
   a. slow = slow.next
   b. fast = fast.next.next
3. Return slow (the middle node)
```

```java
public ListNode findMiddle(ListNode head) {
    ListNode slow = head, fast = head;
    while (fast != null && fast.next != null) {
        slow = slow.next;
        fast = fast.next.next;
    }
    return slow;
}
```

**Time Complexity:** O(n) **Space Complexity:** O(1)

### Common Patterns

#### 1. Two Pointer Technique

- Fast & Slow pointers (Floyd's algorithm)
- Multiple passes with offset
- Parallel traversal

#### 2. Dummy Node Pattern

**Pseudocode:**

```
Remove nth from end:
1. Create dummy node, dummy.next = head
2. Set first = dummy, second = dummy
3. Advance first by n+1 steps
4. Move both until first reaches end
5. second.next = second.next.next (skip nth node)
6. Return dummy.next
```

```java
public ListNode removeNthFromEnd(ListNode head, int n) {
    ListNode dummy = new ListNode(0);
    dummy.next = head;
    ListNode first = dummy, second = dummy;
    for (int i = 0; i <= n; i++) first = first.next;
    while (first != null) { first = first.next; second = second.next; }
    second.next = second.next.next;
    return dummy.next;
}
```

### Edge Cases to Consider

1. Empty list
2. Single node list
3. Two node list
4. Circular list
5. List with cycles
6. Operations at head/tail
7. Duplicate values
8. Multiple cycles

### Common Pitfalls

1. Not handling null pointers
2. Memory leaks in deletion
3. Losing the head reference
4. Incorrect cycle detection
5. Off-by-one errors in counting
6. Not updating tail pointer

### Practice Problems by Difficulty

#### Easy

1. Reverse Linked List (LC #206)
2. Linked List Cycle (LC #141)
3. Palindrome Linked List (LC #234)
4. Middle of the Linked List (LC #876)

#### Medium

1. Add Two Numbers (LC #2)
2. Remove Nth Node From End of List (LC #19)
3. Rotate List (LC #61)
4. Sort List (LC #148)

#### Hard

1. Merge k Sorted Lists (LC #23)
2. Reverse Nodes in k-Group (LC #25)
3. Copy List with Random Pointer (LC #138)

### Real-World Applications

1. **Memory Management**: Implementation of free lists
2. **Undo Systems**: History tracking in editors
3. **Hash Tables**: Collision resolution using chaining
4. **File Systems**: Directory implementations
5. **Music Player**: Playlist implementation

### Advanced Topics

1. **Skip Lists**: Probabilistic alternative to balanced trees
2. **XOR Linked Lists**: Memory-efficient doubly linked lists
3. **Self-Organizing Lists**:
  - Move to Front
  - Transpose
  - Count
4. **Concurrent Linked Lists**:
  - Lock-free implementations
  - Wait-free implementations

### FAQ Section

**Q: When should I use linked list vs array?** A: Use linked list when you need frequent insertions/deletions at arbitrary positions (O(1) with pointer vs O(n) for array), or when size is unknown and varies significantly. Use arrays when you need random access or memory efficiency.

**Q: What is a dummy/sentinel node and when should I use it?** A: A dummy node is a placeholder node at the beginning of the list. Use it when operations might modify the head (deletion, insertion at head) to avoid special cases. Return `dummy.next` as the new head.

**Q: How do I detect a cycle in a linked list?** A: Use Floyd's Tortoise and Hare algorithm: two pointers, slow moves 1 step, fast moves 2 steps. If they meet, there's a cycle. To find cycle start, reset one pointer to head and move both at same speed until they meet.

**Q: How do I find the middle of a linked list?** A: Use slow and fast pointers. Slow moves 1 step, fast moves 2 steps. When fast reaches end, slow is at the middle. For even-length lists, this gives you the second middle node.

**Q: Should I use singly or doubly linked list?** A: Use singly linked list for simpler memory usage and when you only traverse forward. Use doubly linked list when you need to traverse both directions or delete a node given only that node's reference (O(1) deletion).

### Interview Tips

1. Always validate input parameters
2. Consider memory management
3. Handle edge cases explicitly
4. Use dummy nodes when helpful
5. Draw pointer manipulations
6. Test with small examples first
7. Consider maintaining tail pointer

---

## 4. Stack Data Structure

*Fundamental Data Structures*

### Introduction

A stack is a fundamental data structure that follows the Last-In-First-Out (LIFO) principle. Think of it like a stack of plates - you can only add or remove plates from the top.

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (array-based stack implementation)
- Basic understanding of LIFO concept

#### Related Topics

- **Compare with**: Queue (FIFO counterpart)
- **Essential for**: Recursion (call stack), Graph (DFS), Tree (iterative traversals)
- **Used in**: Strings (parentheses matching, expression evaluation), Backtracking

### Pattern Recognition Guide

#### When to Use Stack

**Keywords in problem**: "matching", "nested", "reverse", "undo", "previous/next greater/smaller"

**Use Stack when you see**:

- Matching pairs (parentheses, tags)
- Reverse order processing
- Undo operations or history
- Next/previous greater/smaller element
- Expression evaluation or parsing

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Parentheses Matching | "valid parentheses", "balanced brackets" | Valid Parentheses, Longest Valid |
| Monotonic Stack | "next greater", "previous smaller", "span" | Daily Temperatures, Stock Span |
| Expression Evaluation | "calculator", "evaluate expression", "RPN" | Basic Calculator, Evaluate RPN |
| Nested Structures | "decode string", "flatten nested", "nested tags" | Decode String, Flatten Nested List |
| Undo/History | "backspace", "remove adjacent", "simplify path" | Backspace String Compare |
| DFS Iterative | "iterative DFS", "avoid recursion" | Tree/Graph DFS without recursion |

#### When NOT to Use

- FIFO (first-in-first-out) needed → use Queue
- Need random access → use Arrays
- Priority-based retrieval → use Heap
- BFS traversal → use Queue

#### Monotonic Stack Pattern

```
For "next greater element":
- Use decreasing stack
- Pop when current > stack top
- Popped elements found their next greater
```

### Core Concepts

#### Important Terminologies

- **Stack**: A LIFO (Last-In-First-Out) data structure
- **Push**: Operation to add an element to the top of stack
- **Pop**: Operation to remove the top element from stack
- **Peek/Top**: Operation to view the top element without removing it
- **Stack Overflow**: When trying to push to a full stack
- **Stack Underflow**: When trying to pop from an empty stack
- **MinStack**: Stack with O(1) minimum element access
- **Monotonic Stack**: Stack maintaining increasing/decreasing order

#### Time Complexity Analysis

| Operation | Average Case | Worst Case |
| --- | --- | --- |
| Push | O(1) | O(1) |
| Pop | O(1) | O(1) |
| Peek | O(1) | O(1) |
| Search | O(n) | O(n) |
| isEmpty | O(1) | O(1) |

#### Space Complexity

- **Basic Stack**: O(n) where n is number of elements
- **MinStack**: O(n) for maintaining minimum values
- **Call Stack**: O(h) where h is recursion depth

### Implementation

#### Basic Stack Implementation

**Pseudocode:**

```
Stack operations (LIFO):
- push(item): add item to top
- pop(): remove and return top item
- peek(): return top item without removing
- is_empty(): check if stack is empty
- size(): return number of elements
```

```java
class Stack<T> {
    private List<T> items = new ArrayList<>();
    
    public void push(T item) { items.add(item); }
    
    public T pop() {
        if (isEmpty()) throw new RuntimeException("Pop from empty stack");
        return items.remove(items.size() - 1);
    }
    
    public T peek() {
        if (isEmpty()) throw new RuntimeException("Peek at empty stack");
        return items.get(items.size() - 1);
    }
    
    public boolean isEmpty() { return items.isEmpty(); }
    public int size() { return items.size(); }
}
```

#### MinStack Implementation

**Pseudocode:**

```
Stack with O(1) getMin:
- Use two stacks: main stack and min stack
- push(val): push to main; if val <= min_stack top, push to min_stack
- pop(): if main top == min_stack top, pop both; else pop main only
- getMin(): return min_stack top
```

```java
class MinStack {
    Stack<Integer> stack = new Stack<>();
    Stack<Integer> minStack = new Stack<>();
    
    public void push(int val) {
        stack.push(val);
        if (minStack.isEmpty() || val <= minStack.peek()) minStack.push(val);
    }
    public void pop() {
        if (stack.peek().equals(minStack.peek())) minStack.pop();
        stack.pop();
    }
    public int top() { return stack.peek(); }
    public int getMin() { return minStack.peek(); }
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `Deque<Integer> stack = new ArrayDeque<>()` | The recommended stack in modern Java — faster than the legacy `Stack` class, which is synchronized |
| `stack.push(x)` | Push onto the top |
| `stack.pop()` | Remove and return the top, or throws if empty |
| `stack.peek()` | Look at the top without removing |
| `stack.isEmpty()` | Check before popping to avoid an exception |

### Common Applications

#### 1. Expression Evaluation

**Pseudocode:**

```
Evaluate Reverse Polish Notation (RPN):
1. Initialize empty stack
2. For each token:
   a. If token is operator (+, -, *, /):
      - Pop two operands (b first, then a)
      - Apply operator: result = a operator b
      - Push result to stack
   b. Else: push number to stack
3. Return top of stack (final result)
```

```java
public int evalRPN(String[] tokens) {
    Stack<Integer> stack = new Stack<>();
    for (String token : tokens) {
        if ("+-*/".contains(token)) {
            int b = stack.pop(), a = stack.pop();
            switch (token) {
                case "+": stack.push(a + b); break;
                case "-": stack.push(a - b); break;
                case "*": stack.push(a * b); break;
                case "/": stack.push(a / b); break;
            }
        } else stack.push(Integer.parseInt(token));
    }
    return stack.pop();
}
```

#### 2. Parentheses Matching

**Pseudocode:**

```
Valid parentheses check:
1. Create stack and mapping: ')' -> '(', ']' -> '[', '}' -> '{'
2. For each character:
   a. If opening bracket: push to stack
   b. If closing bracket:
      - If stack empty OR top doesn't match: return false
      - Else: pop stack
3. Return true if stack is empty
```

```java
public boolean isValid(String s) {
    Stack<Character> stack = new Stack<>();
    Map<Character, Character> pairs = Map.of(')', '(', '}', '{', ']', '[');
    for (char c : s.toCharArray()) {
        if (c == '(' || c == '{' || c == '[') stack.push(c);
        else if (stack.isEmpty() || stack.pop() != pairs.get(c)) return false;
    }
    return stack.isEmpty();
}
```

### Common Patterns

#### 1. Monotonic Stack Pattern

Used for finding next greater/smaller element problems.

**Pseudocode:**

```
Next greater element using monotonic decreasing stack:
1. Initialize result array with -1, empty stack (stores indices)
2. For each index i from 0 to n-1:
   a. While stack not empty AND nums[i] > nums[stack.top()]:
      - Pop index from stack
      - Set result[popped_index] = nums[i] (found next greater)
   b. Push current index i to stack
3. Return result (remaining stack indices have no greater element)
```

```java
public int[] nextGreaterElement(int[] nums) {
    int[] result = new int[nums.length];
    Arrays.fill(result, -1);
    Stack<Integer> stack = new Stack<>();
    for (int i = 0; i < nums.length; i++) {
        while (!stack.isEmpty() && nums[i] > nums[stack.peek()])
            result[stack.pop()] = nums[i];
        stack.push(i);
    }
    return result;
}
```

#### 2. Calculator Pattern

Used for basic calculator problems.

**Pseudocode:**

```
Basic calculator (no parentheses):
1. Initialize result = 0, num = 0, sign = 1
2. For each character:
   a. If digit: num = num × 10 + digit
   b. If + or -:
      - result += sign × num
      - num = 0
      - sign = 1 if '+', else -1
3. Add final number: result += sign × num
```

```java
public int calculate(String s) {
    int result = 0, num = 0, sign = 1;
    for (char c : (s + "+").toCharArray()) {
        if (Character.isDigit(c)) num = num * 10 + (c - '0');
        else if (c == '+' || c == '-') {
            result += sign * num;
            num = 0;
            sign = (c == '+') ? 1 : -1;
        }
    }
    return result;
}
```

#### 3. Nearest Smaller Element on the Left

For each element, find the nearest element to its left that is smaller than it (or -1 if none exists). This is the mirror of the "next greater element" pattern above — a decreasing monotonic stack, scanned left to right, tracking values instead of indices.

```
function nearestSmallerLeft(nums):
    result = empty array, stack = empty
    for each num in nums:
        while stack not empty and stack.top() >= num:
            pop stack
        result[i] = stack.isEmpty() ? -1 : stack.top()
        push num onto stack
    return result
```

```java
public int[] nearestSmallerLeft(int[] nums) {
    int[] result = new int[nums.length];
    Deque<Integer> stack = new ArrayDeque<>();
    for (int i = 0; i < nums.length; i++) {
        while (!stack.isEmpty() && stack.peek() >= nums[i]) {
            stack.pop();
        }
        result[i] = stack.isEmpty() ? -1 : stack.peek();
        stack.push(nums[i]);
    }
    return result;
}
```

**Time Complexity:** O(n) — each element is pushed and popped at most once **Space Complexity:** O(n)

### Edge Cases to Consider

1. Empty stack operations
2. Stack with single element
3. Stack reaching maximum capacity
4. Invalid input formats
5. Nested expressions
6. Multiple valid solutions
7. Negative numbers in calculations

### Common Pitfalls

1. Forgetting to handle empty stack
2. Not considering operator precedence
3. Incorrect handling of negative numbers
4. Stack overflow in recursion
5. Not clearing stack between test cases

### Practice Problems by Difficulty

#### Easy

1. Valid Parentheses (LC #20)
2. Implement Stack using Queues (LC #225)
3. Baseball Game (LC #682)

#### Medium

1. Evaluate Reverse Polish Notation (LC #150)
2. Min Stack (LC #155)
3. Daily Temperatures (LC #739)
4. Next Greater Element II (LC #503)

#### Hard

1. Basic Calculator (LC #224)
2. Largest Rectangle in Histogram (LC #84)
3. Maximum Frequency Stack (LC #895)

### Real-World Applications

1. **Browser History**: Back/Forward navigation
2. **Undo/Redo**: Text editors and graphic software
3. **Expression Evaluation**: Calculators and compilers
4. **Memory Management**: Call stack in programming languages
5. **Syntax Parsing**: Compiler design and validation
6. **Code Editors**: Matching opening/closing tags in HTML, XML, and bracket pairs while typing

### Advanced Topics

1. **Thread-Safe Stacks**: Concurrent implementations
2. **Memory Efficient Stacks**: Using linked lists
3. **Custom Stack Implementations**:
  - Bounded Stack
  - Circular Stack
  - Double Stack

### FAQ Section

**Q: When should I use a stack vs other data structures?** A: Use a stack when you need LIFO (Last-In-First-Out) behavior: matching parentheses, undo operations, function call tracking, DFS traversal, or when you need to process elements in reverse order of their arrival.

**Q: What is a monotonic stack and when do I use it?** A: A monotonic stack maintains elements in sorted order (increasing or decreasing). Use it for "next greater/smaller element" problems, histogram problems, or when you need to efficiently find the nearest larger/smaller element for each position.

**Q: How do I implement a stack that supports getMin() in O(1)?** A: Use two stacks: one for values and one for minimums. When pushing, also push to min-stack if value ≤ current minimum. When popping, also pop from min-stack if the popped value equals the current minimum.

**Q: Can I use an array as a stack?** A: Yes! Arrays with push (append) and pop (remove last) operations work as stacks. In Python, use `list.append()` and `list.pop()`. This is often more efficient than implementing a node-based stack.

**Q: How do I convert recursive solution to iterative using a stack?** A: Replace the function call stack with an explicit stack. Push initial state, then loop while stack is not empty: pop state, process it, and push new states for "recursive calls". This is essentially manual DFS.

### Interview Tips

1. Always validate input constraints
2. Consider time/space complexity requirements
3. Handle edge cases explicitly
4. Use built-in implementations when allowed
5. Consider stack variations (min stack, monotonic stack)
6. Test your solution with boundary conditions

---

## 5. Queue Data Structure

*Fundamental Data Structures*

### Introduction

A queue is a fundamental data structure that follows the First-In-First-Out (FIFO) principle. Think of it like a line of people waiting - the first person to join the line is the first one to be served.

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (array-based queue implementation)
- Linked List (linked list-based implementation)
- Basic understanding of FIFO concept

#### Related Topics

- **Compare with**: Stack (LIFO vs FIFO)
- **Essential for**: Graph (BFS traversal), Tree (level-order traversal)
- **Extensions**: Heap/Priority Queue (priority-based ordering)

### Pattern Recognition Guide

#### When to Use Queue

**Keywords in problem**: "FIFO", "first-come-first-serve", "level order", "BFS", "process in order"

**Use Queue when you see**:

- Breadth-First Search (BFS) traversal
- Level-order tree traversal
- Processing in arrival order
- Sliding window maximum/minimum (with deque)
- Task scheduling with order preservation

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| BFS Traversal | "shortest path (unweighted)", "minimum moves" | Word Ladder, Open the Lock |
| Level Order | "level by level", "print levels", "zigzag" | Binary Tree Level Order, Zigzag Traversal |
| Sliding Window Max/Min | "maximum in window", "sliding maximum" | Sliding Window Maximum |
| Simulation | "queue of tasks", "process in order" | Number of Recent Calls |
| Multi-source BFS | "rotting oranges", "walls and gates", "infection" | Rotting Oranges, 01 Matrix |
| Circular Queue | "ring buffer", "fixed size queue" | Design Circular Queue |

#### When NOT to Use

- Need LIFO (last-in-first-out) → use Stack
- Need priority-based processing → use Heap
- Need random access → use Arrays
- DFS traversal → use Stack or Recursion

### Core Concepts

#### Important Terminologies

- **Queue**: A FIFO (First-In-First-Out) data structure
- **Enqueue**: Operation to add an element to the back of queue
- **Dequeue**: Operation to remove an element from the front of queue
- **Front/Head**: First element in the queue
- **Rear/Tail**: Last element in the queue
- **Deque**: Double-ended queue allowing operations at both ends
- **Priority Queue**: Queue where elements have priorities
- **Circular Queue**: Fixed-size queue implemented circularly

#### Time Complexity Analysis

| Operation | Average Case | Worst Case |
| --- | --- | --- |
| Enqueue | O(1) | O(1) |
| Dequeue | O(1) | O(1) |
| Peek | O(1) | O(1) |
| Search | O(n) | O(n) |
| isEmpty | O(1) | O(1) |

#### Space Complexity

- **Basic Queue**: O(n) where n is number of elements
- **Circular Queue**: O(n) where n is fixed size
- **Priority Queue**: O(n) for binary heap implementation

### Implementation

#### Basic Queue Implementation

**Pseudocode:**

```
Queue operations (FIFO):
- enqueue(item): add item to back of queue
- dequeue(): remove and return item from front
- front(): return front item without removing
- is_empty(): check if queue has no elements
- size(): return number of elements
```

```java
class Queue<T> {
    private LinkedList<T> items = new LinkedList<>();
    
    public void enqueue(T item) { items.addLast(item); }
    
    public T dequeue() {
        if (isEmpty()) throw new RuntimeException("Dequeue from empty queue");
        return items.removeFirst();
    }
    
    public T front() {
        if (isEmpty()) throw new RuntimeException("Front from empty queue");
        return items.getFirst();
    }
    
    public boolean isEmpty() { return items.isEmpty(); }
    public int size() { return items.size(); }
}
```

#### Circular Queue Implementation

**Pseudocode:**

```
Fixed-size circular queue:
- Use front and rear pointers, both start at -1
- enqueue: if not full, rear = (rear + 1) % size, add item
- dequeue: if not empty, get item at front, front = (front + 1) % size
- is_full: (rear + 1) % size == front
- is_empty: front == -1
Wrapping allows reuse of space when elements are dequeued
```

```java
class CircularQueue {
    int[] queue;
    int front = -1, rear = -1, size;
    
    CircularQueue(int size) {
        this.size = size;
        queue = new int[size];
    }
    
    void enqueue(int item) {
        if (isFull()) throw new RuntimeException("Queue is full");
        if (front == -1) front = 0;
        rear = (rear + 1) % size;
        queue[rear] = item;
    }
    
    int dequeue() {
        if (isEmpty()) throw new RuntimeException("Queue is empty");
        int item = queue[front];
        if (front == rear) { front = rear = -1; }
        else { front = (front + 1) % size; }
        return item;
    }
    
    boolean isEmpty() { return front == -1; }
    boolean isFull() { return (rear + 1) % size == front; }
}
```

#### Deque Implementation

**Pseudocode:**

```
Double-ended queue operations:
- add_front(item): insert item at front of deque
- add_rear(item): insert item at back of deque
- remove_front(): remove and return item from front
- remove_rear(): remove and return item from back
- is_empty(): check if deque has no elements
```

```java
class Deque<T> {
    private LinkedList<T> items = new LinkedList<>();
    
    void addFront(T item) { items.addFirst(item); }
    void addRear(T item) { items.addLast(item); }
    T removeFront() { return items.removeFirst(); }
    T removeRear() { return items.removeLast(); }
    boolean isEmpty() { return items.isEmpty(); }
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `Queue<Integer> q = new LinkedList<>()` or `new ArrayDeque<>()` | Standard FIFO queue — prefer `ArrayDeque` for performance |
| `q.offer(x)` | Enqueue at the rear |
| `q.poll()` | Dequeue from the front, or `null` if empty |
| `q.peek()` | Look at the front without removing |
| `Deque<Integer> dq = new ArrayDeque<>()` | Double-ended queue — needed for sliding-window-maximum style problems |
| `dq.offerFirst(x)` / `offerLast(x)` | Push to the front / rear |
| `dq.pollFirst()` / `pollLast()` | Pop from the front / rear |

### Common Applications

#### 1. BFS Implementation

**Pseudocode:**

```
1. Create visited set, add start vertex
2. Create queue, enqueue start
3. While queue not empty:
   a. Dequeue vertex, process it
   b. For each neighbor:
      - If not visited: mark visited, enqueue
```

```java
public void bfs(Map<Integer, List<Integer>> graph, int start) {
    Set<Integer> visited = new HashSet<>();
    Queue<Integer> queue = new LinkedList<>();
    queue.offer(start);
    visited.add(start);
    while (!queue.isEmpty()) {
        int vertex = queue.poll();
        System.out.print(vertex + " ");
        for (int neighbor : graph.getOrDefault(vertex, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                visited.add(neighbor);
                queue.offer(neighbor);
            }
        }
    }
}
```

#### 2. Sliding Window Maximum

**Pseudocode:**

```
Using monotonic deque (store indices):
1. For each element at index i:
   a. Remove indices outside window: while front < i - k + 1, pop_front
   b. Remove smaller elements: while back element < current, pop_back
   c. Add current index to back
   d. If i >= k - 1: add nums[front] to result (front is max)
```

```java
public int[] maxSlidingWindow(int[] nums, int k) {
    int[] result = new int[nums.length - k + 1];
    Deque<Integer> deque = new ArrayDeque<>();
    for (int i = 0; i < nums.length; i++) {
        while (!deque.isEmpty() && deque.peekFirst() < i - k + 1) deque.pollFirst();
        while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) deque.pollLast();
        deque.offerLast(i);
        if (i >= k - 1) result[i - k + 1] = nums[deque.peekFirst()];
    }
    return result;
}
```

### Common Patterns

#### 1. Level Order Traversal

**Pseudocode:**

```
1. If root is null, return empty list
2. Create queue, enqueue root
3. While queue not empty:
   a. level_size = queue size (nodes at current level)
   b. Create level list
   c. For i from 0 to level_size:
      - Dequeue node, add value to level list
      - Enqueue left and right children if exist
   d. Add level list to result
```

```java
public List<List<Integer>> levelOrder(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    if (root == null) return result;
    Queue<TreeNode> queue = new LinkedList<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
        int size = queue.size();
        List<Integer> level = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            TreeNode node = queue.poll();
            level.add(node.val);
            if (node.left != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }
        result.add(level);
    }
    return result;
}
```

#### 2. Task Scheduling

**Pseudocode:**

```
Minimum intervals with cooldown:
1. Count frequency of each task
2. Find max_freq (most frequent task count)
3. Count tasks with max_freq
4. Minimum time = max(total_tasks, (max_freq - 1) × (n + 1) + max_freq_count)
```

```java
public int leastInterval(char[] tasks, int n) {
    int[] count = new int[26];
    for (char c : tasks) count[c - 'A']++;
    int maxFreq = Arrays.stream(count).max().getAsInt();
    int maxCount = (int) Arrays.stream(count).filter(c -> c == maxFreq).count();
    return Math.max(tasks.length, (maxFreq - 1) * (n + 1) + maxCount);
}
```

### Edge Cases to Consider

1. Empty queue operations
2. Queue with single element
3. Queue reaching maximum capacity
4. Circular queue wrap-around
5. Priority conflicts in priority queue
6. Deque operations at both ends
7. Multiple elements with same priority

### Common Pitfalls

1. Not handling empty queue
2. Incorrect circular queue indexing
3. Memory leaks in custom implementations
4. Not maintaining FIFO order
5. Inefficient array-based implementation

### Practice Problems by Difficulty

#### Easy

1. Implement Queue using Stacks (LC #232)
2. Number of Recent Calls (LC #933)
3. First Unique Character in a String (LC #387)

#### Medium

1. Design Circular Queue (LC #622)
2. Perfect Squares (LC #279)
3. Number of Islands (LC #200)
4. Rotting Oranges (LC #994)

#### Hard

1. Sliding Window Maximum (LC #239)
2. Find Median from Data Stream (LC #295)
3. Maximum Performance of a Team (LC #1383)

### Real-World Applications

1. **Job Scheduling**: Process and task management
2. **Printer Queue**: Document printing order
3. **Web Servers**: Request handling
4. **BFS Applications**: GPS navigation, social networks
5. **Cache Implementation**: LRU cache

### Advanced Topics

1. **Priority Queue Implementations**:
  - Binary Heap
  - Fibonacci Heap
  - Binomial Heap
2. **Specialized Queues**:
  - Double-ended Priority Queue
  - Multi-level Queue
  - Blocking Queue
3. **Concurrent Queue Implementation**

### FAQ Section

**Q: When should I use a queue vs a stack?** A: Use a queue (FIFO) when order of processing matters and you need to process elements in the order they arrived: BFS traversal, task scheduling, buffering. Use a stack (LIFO) when you need reverse order or nested structure handling.

**Q: What's the difference between Queue and Deque?** A: Queue allows insertion at rear and removal from front only. Deque (Double-Ended Queue) allows insertion and removal at both ends. Deque is more versatile and can simulate both stack and queue.

**Q: When should I use a Priority Queue?** A: Use Priority Queue when elements have different priorities and you need to always process the highest (or lowest) priority element first: Dijkstra's algorithm, task scheduling with priorities, finding kth largest/smallest elements.

**Q: How do I implement a queue using two stacks?** A: Use one stack for enqueue (push) and one for dequeue. When dequeuing, if the dequeue stack is empty, pop all elements from enqueue stack and push to dequeue stack, then pop from dequeue stack.

**Q: What's a circular queue and when do I use it?** A: Circular queue reuses empty spaces by wrapping around. Use it when you have a fixed-size buffer and want efficient memory usage: CPU scheduling, traffic management, buffer in streaming data.

### Interview Tips

1. Clarify queue type requirements
2. Consider space/time complexity trade-offs
3. Handle edge cases explicitly
4. Use built-in implementations when allowed
5. Consider thread-safety requirements
6. Test boundary conditions thoroughly

---

## 6. Hashing and Hash Tables

*Fundamental Data Structures*

### Introduction

Hashing is a technique that maps data of arbitrary size to fixed-size values. Hash tables use hashing to implement associative arrays, providing fast data access. Understanding hashing is crucial for efficient data storage and retrieval.

#### Set vs. Map

Two data structures build directly on hashing: a **Set** stores unique elements with fast membership checks and no associated value, while a **Map** (associative array / dictionary) stores key-value pairs for fast key-based lookup, insertion, and deletion.

| Language | Set Equivalent | Map Equivalent |
| --- | --- | --- |
| Java | HashSet | HashMap |
| C++ | unordered_set | unordered_map |
| Python | set | dict |
| JavaScript / Ruby | Set | Map / Hash |
| C# | HashSet | Dictionary |

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (hash tables are built on arrays)
- Basic understanding of modular arithmetic

#### Related Topics

- **Builds on**: Arrays, Linked List (for chaining)
- **Used in**: Strings (anagram detection, pattern matching), Graph (adjacency representation)
- **Alternative to**: Cyclic Sort (for finding missing/duplicates in ranges)

### Pattern Recognition Guide

#### When to Use Hashing

**Keywords in problem**: "find", "lookup", "duplicate", "frequency", "count", "unique", "anagram"

**Use Hashing when you see**:

- Need O(1) average lookup/insert/delete
- Counting frequencies of elements
- Finding duplicates or unique elements
- Checking if element exists
- Grouping elements by some property

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Two Sum Pattern | "pair with sum", "complement exists" | Two Sum, Four Sum |
| Frequency Count | "most frequent", "top k", "count occurrences" | Top K Frequent, First Unique Character |
| Grouping | "group by", "anagrams", "same pattern" | Group Anagrams, Isomorphic Strings |
| Duplicate Detection | "contains duplicate", "find duplicate" | Contains Duplicate, Find Duplicate |
| Subarray Sum | "subarray with sum k", "continuous sum" | Subarray Sum Equals K |
| Sliding Window + Hash | "distinct in window", "anagram in string" | Longest Substring Without Repeating |

#### When NOT to Use

- Need sorted order → use Sorting or Tree-based structures
- Range queries needed → use Prefix Sum or Segment Trees
- Memory is extremely limited → consider Bit Manipulation
- Numbers are in range [1, n] → consider Cyclic Sort

### Core Concepts

#### Important Terminologies

- **Hash Function**: Maps data to fixed-size value
- **Hash Table**: Data structure using hash function
- **Hash Map**: Key-value pair storage
- **Hash Set**: Unique element storage
- **Collision**: Multiple keys hash to same index
- **Load Factor**: Ratio of entries to table size
- **Chaining**: Collision resolution using linked lists
- **Open Addressing**: Collision resolution by probing
- **Rehashing**: Resizing hash table
- **Bucket**: Storage unit in hash table

#### Types of Hash Tables

1. **Separate Chaining**:
  - Uses linked lists for collisions
  - No size limit per bucket
  - Extra space for links
2. **Open Addressing**:
  - Linear Probing
  - Quadratic Probing
  - Double Hashing

#### Time Complexity Analysis

| Operation | Average Case | Worst Case |
| --- | --- | --- |
| Insert | O(1) | O(n) |
| Delete | O(1) | O(n) |
| Search | O(1) | O(n) |
| Space | O(n) | O(n) |

Factors affecting performance:

- Load factor
- Hash function quality
- Collision resolution method
- Initial capacity

### Implementation Patterns

#### 1. Basic Hash Map Implementation

**Pseudocode:**

```
Hash Map with Chaining:
- _hash(key): return hash(key) mod table_size
- put(key, value): 
  Find bucket using _hash(key)
  If key exists in bucket: update value
  Else: append (key, value) to bucket
- get(key):
  Find bucket, search for key, return value or default
- remove(key):
  Find bucket, remove (key, value) pair if exists
```

```java
class HashMap<K, V> {
    private List<List<Map.Entry<K, V>>> table;
    private int size;
    
    HashMap(int size) {
        this.size = size;
        table = new ArrayList<>(size);
        for (int i = 0; i < size; i++) table.add(new ArrayList<>());
    }
    
    private int hash(K key) { return Math.abs(key.hashCode()) % size; }
    
    void put(K key, V value) {
        int idx = hash(key);
        List<Map.Entry<K, V>> bucket = table.get(idx);
        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).getKey().equals(key)) {
                bucket.set(i, Map.entry(key, value));
                return;
            }
        }
        bucket.add(Map.entry(key, value));
    }
    
    V get(K key, V defaultVal) {
        int idx = hash(key);
        for (Map.Entry<K, V> entry : table.get(idx)) {
            if (entry.getKey().equals(key)) return entry.getValue();
        }
        return defaultVal;
    }
    
    void remove(K key) {
        int idx = hash(key);
        table.get(idx).removeIf(e -> e.getKey().equals(key));
    }
}
```

#### 2. Custom Hash Function

**Pseudocode:**

```
Polynomial rolling hash for strings:
1. Initialize hash = 0
2. For each character c in string:
   a. hash = (hash × multiplier + char_code(c)) mod modulus
3. Return hash
(Common values: multiplier = 31, modulus = 10^9 + 7)
```

```java
class CustomHash {
    private static final int MULTIPLIER = 31;
    private static final long MOD = (long) 1e9 + 7;
    
    long hashString(String s) {
        long hash = 0;
        for (char c : s.toCharArray()) {
            hash = (hash * MULTIPLIER + c) % MOD;
        }
        return hash;
    }
    
    long hashList(List<?> lst) {
        long hash = 0;
        for (Object item : lst) {
            hash = (hash * MULTIPLIER + item.hashCode()) % MOD;
        }
        return hash;
    }
}
```

#### 3. Rolling Hash

**Pseudocode:**

```
Rolling hash for sliding window:
1. Compute hash of first window (pattern length)
2. Store highest_power = base^(pattern_length - 1) mod modulus
3. For each position i:
   a. Record current window_hash
   b. To slide window:
      - Remove leftmost char: hash -= char × highest_power
      - Add rightmost char: hash = hash × base + new_char
      - Apply modulus
```

```java
public long[] rollingHash(String text, int patternLen) {
    long base = 26, mod = (long)1e9 + 7;
    long hash = 0, power = 1;
    for (int i = 0; i < patternLen - 1; i++) power = (power * base) % mod;
    long[] result = new long[text.length() - patternLen + 1];
    for (int i = 0; i < text.length(); i++) {
        hash = (hash * base + text.charAt(i)) % mod;
        if (i >= patternLen) hash = (hash - text.charAt(i - patternLen) * power % mod + mod) % mod;
        if (i >= patternLen - 1) result[i - patternLen + 1] = hash;
    }
    return result;
}
```

#### 4. Frequency Counter

**Pseudocode:**

```
Frequency analysis:
1. Create frequency map: for each item, freq[item]++
2. Most common: sort by frequency descending, take top k
3. Unique elements: items where freq[item] == 1
4. Duplicates: items where freq[item] > 1
```

```java
Map<String, Object> frequencyAnalysis(int[] items) {
    Map<Integer, Integer> freq = new HashMap<>();
    for (int item : items) freq.merge(item, 1, Integer::sum);
    
    // Find most common
    List<int[]> sorted = new ArrayList<>();
    for (var e : freq.entrySet()) sorted.add(new int[]{e.getKey(), e.getValue()});
    sorted.sort((a, b) -> b[1] - a[1]);
    
    // Find unique and duplicates
    List<Integer> unique = new ArrayList<>(), duplicates = new ArrayList<>();
    for (var e : freq.entrySet()) {
        if (e.getValue() == 1) unique.add(e.getKey());
        else duplicates.add(e.getKey());
    }
    
    return Map.of("frequencies", freq, "mostCommon", sorted.subList(0, Math.min(3, sorted.size())),
                  "unique", unique, "duplicates", duplicates);
}
```

#### 5. Two Sum Pattern

**Pseudocode:**

```
1. Create empty hash map (seen)
2. For each (index, num) in array:
   a. complement = target - num
   b. If complement in seen: return [seen[complement], index]
   c. Add num -> index to seen
3. Return empty (no solution found)
```

```java
public int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> seen = new HashMap<>();
    for (int i = 0; i < nums.length; i++) {
        int complement = target - nums[i];
        if (seen.containsKey(complement))
            return new int[]{seen.get(complement), i};
        seen.put(nums[i], i);
    }
    return new int[]{};
}
```

#### 6. Longest Subarray with Sum Zero

Given an array of positive and negative integers, find the length of the longest subarray whose elements sum to zero.

**Approach:** Track a running prefix sum while scanning left to right, storing each sum's first index in a hash map. If the same sum reappears at a later index, everything between those two indices sums to zero — giving a candidate length. If the running sum itself is ever zero, the subarray from the start also qualifies.

```
function findMaxLength(arr):
    seen = empty hashmap of sum -> index
    sum = 0, maxLength = 0
    for i from 0 to n - 1:
        sum += arr[i]
        if sum == 0: maxLength = i + 1
        if sum in seen: maxLength = max(maxLength, i - seen[sum])
        else: seen[sum] = i
    return maxLength
```

```java
public int findMaxLength(int[] arr) {
    Map<Integer, Integer> seen = new HashMap<>();
    int sum = 0, maxLength = 0;
    for (int i = 0; i < arr.length; i++) {
        sum += arr[i];
        if (sum == 0) maxLength = i + 1;
        if (seen.containsKey(sum)) {
            maxLength = Math.max(maxLength, i - seen.get(sum));
        } else {
            seen.put(sum, i);
        }
    }
    return maxLength;
}
```

**Time Complexity:** O(n) **Space Complexity:** O(n)

#### 7. Longest Consecutive Sequence

Given an unsorted array, find the length of the longest run of consecutive integers that can be formed from its elements (order doesn't matter).

**Brute Force:** For each number, repeatedly look for the next consecutive value by scanning the array.

**Time Complexity:** O(n&sup3;) **Space Complexity:** O(1)

**Optimized (Hash Set):** Put every number in a set. A number only **starts** a sequence if its predecessor (num - 1) is absent from the set; from each such start, count forward while consecutive values exist. Every number is visited by the inner while-loop at most once overall, keeping the total work linear.

```java
public int longestConsecutive(int[] nums) {
    Set<Integer> set = new HashSet<>();
    for (int num : nums) set.add(num);

    int maxLen = 0;
    for (int num : set) {
        if (!set.contains(num - 1)) {
            int length = 0;
            int current = num;
            while (set.contains(current)) {
                length++;
                current++;
            }
            maxLen = Math.max(maxLen, length);
        }
    }
    return maxLen;
}
```

**Time Complexity:** O(n) **Space Complexity:** O(n)

### Common Java Methods

| Method | What it does |
| --- | --- |
| `map.put(k, v)` | Insert or overwrite a key's value |
| `map.get(k)` | Look up a value, or `null` if the key is absent |
| `map.getOrDefault(k, def)` | Look up with a fallback — avoids a manual null-check, the backbone of frequency counting |
| `map.containsKey(k)` / `containsValue(v)` | Membership check for a key or a value |
| `map.merge(k, 1, Integer::sum)` | One-line "increment count for k, starting at 0" — the idiomatic frequency counter |
| `map.putIfAbsent(k, v)` | Insert only if the key isn't already present |
| `map.computeIfAbsent(k, x -> new ArrayList<>())` | Get-or-create a bucket in one call — common for grouping (e.g. group anagrams) |
| `map.keySet()` / `values()` / `entrySet()` | Iterate over keys, values, or key-value pairs |
| `set.add(x)` / `contains(x)` / `remove(x)` | The three core `HashSet` operations, each O(1) average |

### Common Techniques

#### 1. Collision Resolution

**Pseudocode:**

```
Separate Chaining:
1. Each bucket is a linked list/array
2. On collision: append to bucket's list
3. Search: hash to find bucket, linear search within bucket

Open Addressing (Linear Probing):
1. On collision: try next slot (index + 1) mod size
2. Continue until empty slot found
3. Search: probe starting from hash until found or empty
```

#### 2. Load Factor Management

**Pseudocode:**

```
Dynamic resizing:
1. load_factor = count / table_size
2. If load_factor >= threshold (e.g., 0.75):
   a. Create new table with 2× size
   b. Rehash all existing entries into new table
   c. Replace old table with new table
```

### Edge Cases to Consider

1. Empty hash table
2. Single entry
3. Multiple collisions
4. Duplicate keys
5. Non-existent keys
6. Null keys/values
7. Mutable keys
8. Integer overflow
9. High load factor
10. Concurrent access

### Common Pitfalls

1. Poor hash function
2. Not handling collisions
3. Ignoring load factor
4. Mutable key usage
5. Integer overflow
6. Memory leaks
7. Incorrect equality comparison
8. Thread safety issues

### Practice Problems by Difficulty

#### Easy

1. Two Sum (LC #1)
2. Valid Anagram (LC #242)
3. Contains Duplicate (LC #217)

#### Medium

1. Group Anagrams (LC #49)
2. Top K Frequent Elements (LC #347)
3. Design HashMap (LC #706)
4. Subarray Sum Equals K (LC #560)

#### Hard

1. Longest Consecutive Sequence (LC #128)
2. First Missing Positive (LC #41)
3. LFU Cache (LC #460)

### Real-World Applications

1. **Database Indexing**:
  - Fast record lookup
  - Unique key constraints
2. **Caching Systems**:
  - Memory caches
  - Web caches
3. **Cryptography**:
  - Password hashing
  - Digital signatures
4. **Data Deduplication**:
  - File systems
  - Data compression
5. **Symbol Tables**:
  - Compiler design
  - Language processing
6. **Load Balancing**:
  - Consistent hashing
  - Server selection

### Advanced Topics

1. **Perfect Hashing**:
  - Static dictionary
  - Zero collision
2. **Consistent Hashing**:
  - Distributed systems
  - Load balancing
3. **Bloom Filters**:
  - Probabilistic data structure
  - Space efficiency
4. **Cuckoo Hashing**:
  - Multiple hash functions
  - Worst-case O(1)
5. **Cryptographic Hashing**:
  - SHA family
  - MD5, bcrypt

### FAQ Section

**Q: When should I use a hash map vs other data structures?** A: Use hash map when you need O(1) average lookup/insert/delete by key: counting frequencies, checking existence, grouping by key. Use tree map when you need sorted order. Use array when keys are small integers.

**Q: How do I handle hash collisions?** A: Two main approaches: (1) Chaining - each bucket holds a linked list of entries, (2) Open addressing - probe for next empty slot (linear, quadratic, or double hashing). Built-in implementations handle this for you.

**Q: What makes a good hash function?** A: (1) Deterministic - same input always gives same output, (2) Uniform distribution - spreads keys evenly across buckets, (3) Fast to compute, (4) Minimizes collisions. For interviews, use built-in hash functions.

**Q: What is the Two Sum pattern?** A: Store complement (target - current) in hash map as you iterate. For each element, check if it exists in map. This converts O(n²) brute force to O(n). Applicable to many "find pair/triplet with sum" problems.

**Q: When should I use a Set vs a Map?** A: Use Set when you only need to track existence (no associated values): checking for duplicates, membership testing. Use Map when you need to associate values with keys: counting, storing indices, grouping.

### Interview Tips

1. Choose appropriate hash function
2. Consider collision handling
3. Analyze space-time trade-offs
4. Handle edge cases
5. Consider thread safety
6. Use built-in implementations
7. Test with various inputs
8. Consider load factor
9. Discuss scalability
10. Think about security

---

## 7. Tree Data Structure

*Tree-Based Structures*

### Introduction

A tree is a hierarchical data structure composed of nodes connected by edges. Each node contains a value and references to its child nodes. Trees are widely used for representing hierarchical relationships and optimizing search operations.

### Prerequisites & Related Topics

#### Prerequisites

- Recursion (essential for tree traversals and operations)
- Linked List (similar node-pointer concepts)
- Queue (for level-order/BFS traversal)
- Stack (for iterative DFS traversals)

#### Related Topics

- **Special case of**: Graph (connected acyclic graph)
- **Implementations**: Heap/Priority Queue (complete binary tree), Trie (prefix tree)
- **Traversal uses**: Recursion, Stack, Queue

### Pattern Recognition Guide

#### When to Use Tree Data Structures

**Keywords in problem**: "tree", "root", "node", "children", "ancestor", "BST", "binary tree"

**Use Trees when you see**:

- Hierarchical data representation
- Binary Search Tree operations
- Tree traversal problems
- Lowest Common Ancestor
- Path-based problems

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| DFS Traversal | "inorder/preorder/postorder", "serialize tree" | Tree Traversals, Serialize Tree |
| BFS Traversal | "level order", "right side view", "zigzag" | Level Order, Right Side View |
| BST Operations | "search BST", "insert BST", "validate BST" | Validate BST, Kth Smallest in BST |
| LCA | "lowest common ancestor", "distance between nodes" | LCA of Binary Tree |
| Path Problems | "path sum", "max path", "root to leaf" | Path Sum, Binary Tree Max Path Sum |
| Tree Construction | "build tree from traversals", "construct BST" | Build Tree from Preorder/Inorder |
| Tree Modification | "invert", "flatten", "prune" | Invert Binary Tree, Flatten to List |

#### When NOT to Use

- Data has multiple parents → use Graph
- Need fast lookup by value → use Hashing (unless BST property needed)
- Simple linear data → use Arrays or Linked List
- Priority-based access → use Heap (simpler for just min/max)

#### Traversal Choice Guide

| Need | Traversal | Use Case |
| --- | --- | --- |
| Sorted order (BST) | Inorder | Validate BST, Kth smallest |
| Copy/Serialize | Preorder | Clone tree, serialize |
| Delete tree | Postorder | Free memory, evaluate expression |
| Level by level | BFS | Level order, right view |

### Core Concepts

#### Important Terminologies

- **Node**: Basic unit containing data and references to children
- **Root**: Top node of the tree
- **Leaf**: Node with no children
- **Internal Node**: Node with at least one child
- **Parent/Child**: Relationship between connected nodes
- **Ancestor/Descendant**: Nodes in path to root/leaves
- **Height**: Length of path from node to deepest leaf
- **Depth**: Length of path from node to root
- **Level**: Number of edges from root to node
- **Balanced Tree**: Height difference of subtrees ≤ 1
- **Binary Tree**: Each node has at most 2 children
- **Binary Search Tree (BST)**: Left subtree < node < right subtree
- **Complete Tree**: All levels filled except possibly last
- **Perfect Tree**: All levels completely filled

#### Time Complexity Analysis

| Operation | Average (BST) | Worst (BST) | Balanced BST |
| --- | --- | --- | --- |
| Search | O(log n) | O(n) | O(log n) |
| Insert | O(log n) | O(n) | O(log n) |
| Delete | O(log n) | O(n) | O(log n) |
| Traversal | O(n) | O(n) | O(n) |
| Height | O(log n) | O(n) | O(log n) |

#### Space Complexity

- **Perfect Binary Tree**: O(2^h) where h is height
- **Balanced Binary Tree**: O(n) where n is number of nodes
- **Skewed Tree**: O(n) but behaves like linked list

### Implementation

#### Basic Tree Node

**Pseudocode:**

```
Binary tree node structure:
- value: data stored in node
- left: reference to left child (or null)
- right: reference to right child (or null)
```

```java
class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int val) { this.val = val; }
}
```

#### Binary Search Tree Implementation

**Pseudocode:**

```
BST Insert:
1. If tree empty: create root node with value
2. Start at root, traverse:
   a. If value < current: go left (create node if null)
   b. If value >= current: go right (create node if null)

BST Search:
1. Start at root
2. While current node exists AND value not found:
   a. If value < current: go left
   b. Else: go right
3. Return current node (null if not found)
```

```java
class BST {
    TreeNode root;
    
    void insert(int val) {
        if (root == null) { root = new TreeNode(val); return; }
        TreeNode curr = root;
        while (true) {
            if (val < curr.val) {
                if (curr.left == null) { curr.left = new TreeNode(val); break; }
                curr = curr.left;
            } else {
                if (curr.right == null) { curr.right = new TreeNode(val); break; }
                curr = curr.right;
            }
        }
    }
    
    TreeNode search(int val) {
        TreeNode curr = root;
        while (curr != null && curr.val != val) {
            curr = val < curr.val ? curr.left : curr.right;
        }
        return curr;
    }
}
```

#### Search in a General Binary Tree

A plain binary tree has no ordering guarantee, so a BST-style search (compare and go left/right) doesn't apply. Instead, the target may be anywhere, so both subtrees must be checked — O(n) instead of the BST's O(log n).

```java
public boolean exists(TreeNode root, int key) {
    if (root == null) return false;
    if (root.val == key) return true;
    return exists(root.left, key) || exists(root.right, key);
}
```

**Time Complexity:** O(n) **Space Complexity:** O(h), recursion stack (h = height)

### Common Java Methods

| Method | What it does |
| --- | --- |
| `TreeMap` / `TreeSet` | Self-balancing BSTs built into the JDK — useful when a problem needs BST behavior without hand-writing one |
| `treeMap.firstKey()` / `lastKey()` | Smallest / largest key in O(log n) |
| `treeMap.floorKey(k)` / `ceilingKey(k)` | Largest key ≤ k / smallest key ≥ k |
| `treeMap.higherKey(k)` / `lowerKey(k)` | Smallest key > k / largest key < k (strict) |
| `treeSet.first()` / `last()` / `floor()` / `ceiling()` | Same operations for a `TreeSet` of values instead of a key-value map |

A hand-rolled `TreeNode` (as used throughout this topic) has no built-in equivalent, but when a problem just needs "sorted, searchable data," reaching for `TreeMap`/`TreeSet` is usually faster than implementing a BST from scratch.

### Tree Traversal Techniques

#### 1. Depth-First Search (DFS)

**Pseudocode:**

```
Inorder (Left, Root, Right):
1. If node null, return
2. Recurse on left, process node, recurse on right

Preorder (Root, Left, Right):
1. If node null, return
2. Process node, recurse on left, recurse on right

Postorder (Left, Right, Root):
1. If node null, return
2. Recurse on left, recurse on right, process node
```

```java
// Inorder Traversal
public List<Integer> inorder(TreeNode root) {
    List<Integer> result = new ArrayList<>();
    inorderHelper(root, result);
    return result;
}
private void inorderHelper(TreeNode node, List<Integer> result) {
    if (node == null) return;
    inorderHelper(node.left, result);
    result.add(node.val);
    inorderHelper(node.right, result);
}
```

#### 2. Breadth-First Search (BFS)

**Pseudocode:**

```
Level order traversal:
1. If root is null, return empty list
2. Create queue, add root
3. While queue not empty:
   a. Get level_size = queue size (nodes at current level)
   b. Process level_size nodes:
      - Dequeue node, add value to current level list
      - Enqueue left and right children if they exist
   c. Add level list to result
4. Return result (list of lists, one per level)
```

```java
public List<List<Integer>> levelOrder(TreeNode root) {
    List<List<Integer>> result = new ArrayList<>();
    if (root == null) return result;
    Queue<TreeNode> queue = new LinkedList<>();
    queue.offer(root);
    while (!queue.isEmpty()) {
        int levelSize = queue.size();
        List<Integer> level = new ArrayList<>();
        for (int i = 0; i < levelSize; i++) {
            TreeNode node = queue.poll();
            level.add(node.val);
            if (node.left != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }
        result.add(level);
    }
    return result;
}
```

### Common Techniques

#### 1. Lowest Common Ancestor (LCA)

**Pseudocode:**

```
1. If root is null or equals p or q, return root
2. Recursively search left and right subtrees
3. If both searches return non-null: root is LCA
4. Else: return whichever is non-null (or null if both null)
```

```java
public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
    if (root == null || root == p || root == q) return root;
    TreeNode left = lowestCommonAncestor(root.left, p, q);
    TreeNode right = lowestCommonAncestor(root.right, p, q);
    if (left != null && right != null) return root;
    return left != null ? left : right;
}
```

**LCA in a Binary Search Tree (Optimized):** When the tree is known to be a BST, the ordering property gives an O(h) solution without exploring both subtrees — compare the two target values against the current node's value to decide whether the LCA lies left, right, or is the current node.

```java
public TreeNode lowestCommonAncestorBST(TreeNode root, TreeNode p, TreeNode q) {
    if (root.val > p.val && root.val > q.val) {
        return lowestCommonAncestorBST(root.left, p, q);
    }
    if (root.val < p.val && root.val < q.val) {
        return lowestCommonAncestorBST(root.right, p, q);
    }
    return root;
}
```

**Time Complexity:** O(h) **Space Complexity:** O(h)

#### 2. Path Sum

**Pseudocode:**

```
Check if path exists from root to leaf with given sum:
1. If root is null: return false
2. If root is leaf (no children):
   a. Return true if root.val equals remaining target_sum
3. Recursively check left OR right subtree with reduced target:
   a. Return has_path_sum(left, target - root.val) OR
          has_path_sum(right, target - root.val)
```

```java
public boolean hasPathSum(TreeNode root, int targetSum) {
    if (root == null) return false;
    if (root.left == null && root.right == null) return root.val == targetSum;
    return hasPathSum(root.left, targetSum - root.val) || hasPathSum(root.right, targetSum - root.val);
}
```

#### 3. Tree Validation

**Pseudocode:**

```
Validate BST:
1. Pass valid range (min_val, max_val) to each node
2. If root null, return true
3. If root.val <= min_val OR root.val >= max_val, return false
4. Recursively validate:
   - Left subtree with (min_val, root.val)
   - Right subtree with (root.val, max_val)
```

```java
public boolean isValidBST(TreeNode root) {
    return isValid(root, Long.MIN_VALUE, Long.MAX_VALUE);
}
private boolean isValid(TreeNode node, long min, long max) {
    if (node == null) return true;
    if (node.val <= min || node.val >= max) return false;
    return isValid(node.left, min, node.val) && isValid(node.right, node.val, max);
}
```

#### 4. Node-to-Root Path

Given a target node's value, collect the path of nodes from that node up to the root. Search recursively; each ancestor appends itself to the path only after the recursive call below it confirms the target was found, so the path naturally builds in target-to-root order.

```
function nodeToRootPath(root, key, path):
    if root == null: return false
    if root.val == key:
        path.add(root.val)
        return true
    if nodeToRootPath(root.left, key, path) or nodeToRootPath(root.right, key, path):
        path.add(root.val)
        return true
    return false
```

```java
public boolean nodeToRootPath(TreeNode root, int key, List<Integer> path) {
    if (root == null) return false;
    if (root.val == key) {
        path.add(root.val);
        return true;
    }
    if (nodeToRootPath(root.left, key, path) || nodeToRootPath(root.right, key, path)) {
        path.add(root.val);
        return true;
    }
    return false;
}
```

**Time Complexity:** O(n) **Space Complexity:** O(h)

### Edge Cases to Consider

1. Empty tree
2. Single node tree
3. Complete binary tree
4. Perfect binary tree
5. Skewed tree (left/right)
6. Duplicate values
7. Negative values
8. Maximum/minimum values
9. Unbalanced tree
10. Tree with cycles (invalid)

### Common Pitfalls

1. Not handling null nodes
2. Incorrect recursion base cases
3. Stack overflow in deep trees
4. Not considering duplicates
5. Assuming balanced tree
6. Incorrect BST validation
7. Memory leaks in deletion

### Practice Problems by Difficulty

#### Easy

1. Same Tree (LC #100)
2. Maximum Depth of Binary Tree (LC #104)
3. Path Sum (LC #112)
4. Invert Binary Tree (LC #226)

#### Medium

1. Binary Tree Level Order Traversal (LC #102)
2. Construct Binary Tree from Preorder and Inorder (LC #105)
3. Binary Tree Zigzag Level Order Traversal (LC #103)
4. Validate Binary Search Tree (LC #98)

#### Hard

1. Binary Tree Maximum Path Sum (LC #124)
2. Serialize and Deserialize Binary Tree (LC #297)
3. Binary Tree Cameras (LC #968)

### Real-World Applications

1. **File Systems**: Directory structure
2. **HTML DOM**: Web page structure
3. **Database Indexing**: B-trees and variants
4. **Compiler Design**: Abstract syntax trees
5. **Network Routing**: Routing tables
6. **AI/Game Theory**: Decision trees
7. **Compression**: Huffman coding
8. **Social Media**: Comment/reply threads form a tree of replies-to-replies
9. **Family Trees**: Grandparents, parents, children represented as a hierarchy

### Advanced Topics

1. **Self-Balancing Trees**:
  - AVL Trees
  - Red-Black Trees
  - B-Trees
2. **Segment Trees**: Range queries
3. **Fenwick Trees**: Prefix sums
4. **Threaded Binary Trees**
5. **Splay Trees**
6. **Trie (Prefix Trees)**

### FAQ Section

**Q: When should I use DFS vs BFS for tree problems?** A: Use DFS (recursion/stack) for problems involving paths, depth, or when you need to process nodes before their children (preorder) or after (postorder). Use BFS (queue) for level-by-level processing, shortest path in unweighted trees, or when you need to process nodes at the same level together.

**Q: How do I choose between recursive and iterative tree traversal?** A: Recursive is cleaner and easier to write for most tree problems. Use iterative when you're worried about stack overflow (very deep trees) or need more control over the traversal order. Morris traversal is O(1) space but modifies the tree temporarily.

**Q: What's the difference between a complete, full, and perfect binary tree?** A: Complete: all levels filled except possibly the last, which fills left-to-right. Full: every node has 0 or 2 children. Perfect: all internal nodes have 2 children and all leaves at same level. A perfect tree is both complete and full.

**Q: How do I handle null nodes in tree problems?** A: Always check for null at the start of recursive functions (`if not root: return`). This is your base case. For iterative solutions, check before adding children to queue/stack.

**Q: When should I use a parent pointer?** A: Use parent pointers when you need to traverse upward (e.g., finding ancestors, LCA with given node references) or when the problem requires bidirectional movement. Otherwise, avoid them to save space.

### Interview Tips

1. Clarify tree type and properties
2. Consider recursive vs iterative approaches
3. Analyze space complexity (recursion stack)
4. Handle edge cases explicitly
5. Use helper functions for complex logic
6. Consider in-place vs new tree solutions
7. Test with small examples first
8. Draw the tree for visualization

---

## 8. Trie (Prefix Tree) Data Structure

*Tree-Based Structures*

### Introduction

A trie (pronounced "try") is a tree-like data structure used to store and retrieve strings. It's particularly efficient for prefix-based operations and is commonly used in applications like autocomplete, spell checkers, and IP routing tables.

### Prerequisites & Related Topics

#### Prerequisites

- Tree (trie is a specialized tree structure)
- Strings (operations on character sequences)
- Recursion (for traversal and search operations)

#### Related Topics

- **Builds on**: Tree (tree traversal concepts), Strings (character processing)
- **Alternative to**: Hashing (for string lookups, with different trade-offs)
- **Used with**: Backtracking (word search problems), Graph (word ladder)

### Pattern Recognition Guide

#### When to Use Trie

**Keywords in problem**: "prefix", "dictionary", "autocomplete", "word search", "starts with"

**Use Trie when you see**:

- Prefix-based searching or matching
- Autocomplete/typeahead functionality
- Word dictionary with frequent lookups
- Finding words with common prefixes
- Word search in a grid with dictionary

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Prefix Search | "starts with", "words with prefix", "autocomplete" | Implement Trie, Search Suggestions |
| Word Dictionary | "add word", "search word", "dictionary" | Add and Search Word |
| Word Search | "find words in grid", "word search with list" | Word Search II |
| Longest Prefix | "longest common prefix", "longest matching" | Longest Common Prefix |
| XOR Problems | "maximum XOR", "XOR queries" | Maximum XOR of Two Numbers |
| Stream Matching | "stream of characters", "match suffix" | Stream of Characters |

#### When NOT to Use

- Exact word lookup only → use Hashing (simpler, O(1))
- Small dictionary → simple array/set might suffice
- No prefix-based operations needed
- Memory is constrained (tries can use significant space)

#### Trie vs Hash Map

| Operation | Trie | Hash Map |
| --- | --- | --- |
| Exact lookup | O(m) | O(m) avg |
| Prefix search | O(p + results) | O(n) scan needed |
| Autocomplete | Natural fit | Requires extra work |
| Space | O(ALPHABET × m × n) | O(total chars) |
| Memory locality | Poor | Better |

*m = word length, n = number of words, p = prefix length*

### Core Concepts

#### Important Terminologies

- **Trie**: Tree-like data structure for storing strings
- **Node**: Contains children references and flags
- **Root**: Starting node of the trie
- **Prefix**: Common starting characters of strings
- **Terminal Node**: Marks end of a complete word
- **Children**: Next characters in sequences
- **Branch**: Path from root to any node
- **Leaf**: Node with no children
- **Pattern**: Sequence of characters to match

#### Time Complexity Analysis

| Operation | Average Case | Worst Case |
| --- | --- | --- |
| Insert | O(m) | O(m) |
| Search | O(m) | O(m) |
| Delete | O(m) | O(m) |
| Prefix Search | O(p + n) | O(p + n) |
| Space Complexity | O(ALPHABET_SIZE * m * n) | O(ALPHABET_SIZE * m * n) |

Where:

- m = length of word
- p = length of prefix
- n = number of matches
- ALPHABET_SIZE = size of character set

### Implementation

#### Basic Trie Node

**Pseudocode:**

```
TrieNode structure:
- children: map/array of child nodes (26 for lowercase letters)
- is_end_of_word: boolean flag marking complete words
```

```java
class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord = false;
}
```

#### Complete Trie Implementation

**Pseudocode:**

```
Insert(word):
1. Start at root
2. For each char in word:
   a. If char not in children: create new node
   b. Move to child node
3. Mark current node as end of word

Search(word):
1. Traverse trie following word characters
2. If any char missing: return false
3. Return node.is_end_of_word

StartsWith(prefix):
1. Traverse trie following prefix characters
2. If any char missing: return false
3. Return true (prefix exists)
```

```java
class Trie {
    private TrieNode root = new TrieNode();
    
    public void insert(String word) {
        TrieNode node = root;
        for (char c : word.toCharArray()) {
            if (node.children[c - 'a'] == null)
                node.children[c - 'a'] = new TrieNode();
            node = node.children[c - 'a'];
        }
        node.isEndOfWord = true;
    }
    
    public boolean search(String word) {
        TrieNode node = searchPrefix(word);
        return node != null && node.isEndOfWord;
    }
    
    public boolean startsWith(String prefix) {
        return searchPrefix(prefix) != null;
    }
    
    private TrieNode searchPrefix(String prefix) {
        TrieNode node = root;
        for (char c : prefix.toCharArray()) {
            if (node.children[c - 'a'] == null) return null;
            node = node.children[c - 'a'];
        }
        return node;
    }
}
```

**Pseudocode (Get Words with Prefix):**

```
1. Navigate to prefix node (return empty if prefix doesn't exist)
2. DFS from prefix node to find all complete words:
   a. If current node is end of word: add current path to results
   b. For each child: recurse with extended path
3. Return all words found
```

```java
public List<String> getWordsWithPrefix(String prefix) {
    List<String> words = new ArrayList<>();
    TrieNode node = root;
    for (char c : prefix.toCharArray()) {
        if (node.children[c - 'a'] == null) return words;
        node = node.children[c - 'a'];
    }
    dfs(node, new StringBuilder(prefix), words);
    return words;
}
private void dfs(TrieNode node, StringBuilder curr, List<String> words) {
    if (node.isEndOfWord) words.add(curr.toString());
    for (char c = 'a'; c <= 'z'; c++) {
        if (node.children[c - 'a'] != null) {
            curr.append(c);
            dfs(node.children[c - 'a'], curr, words);
            curr.deleteCharAt(curr.length() - 1);
        }
    }
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `Map<Character, TrieNode> children = new HashMap<>()` | The usual node structure — no built-in Trie class exists in Java |
| `children.containsKey(c)` / `get(c)` | Check for / descend into a child during insert or search |
| `children.putIfAbsent(c, new TrieNode())` | Create a child node only if it doesn't already exist, in one call |
| `StringBuilder.append(c)` / `deleteCharAt(len-1)` | Build up and backtrack the current path string during a DFS collecting words (autocomplete) |

### Common Applications

#### 1. Autocomplete System

**Pseudocode:**

```
Autocomplete with frequency ranking:
1. Build trie from dictionary words with frequency counts
2. On input prefix:
   a. Get all words matching prefix using trie traversal
   b. Sort by frequency (descending), then alphabetically
   c. Return top k suggestions (typically 3)
3. On complete (#): add/update word in dictionary
```

```java
class AutocompleteSystem {
    Trie trie = new Trie();
    Map<String, Integer> wordCount = new HashMap<>();
    
    AutocompleteSystem(String[] words, int[] times) {
        for (int i = 0; i < words.length; i++) {
            wordCount.put(words[i], times[i]);
            trie.insert(words[i]);
        }
    }
    
    List<String> input(String prefix) {
        List<String> suggestions = trie.getWordsWithPrefix(prefix);
        suggestions.sort((a, b) -> {
            int cntA = wordCount.getOrDefault(a, 0);
            int cntB = wordCount.getOrDefault(b, 0);
            return cntA != cntB ? cntB - cntA : a.compareTo(b);
        });
        return suggestions.subList(0, Math.min(3, suggestions.size()));
    }
}
```

#### 2. Spell Checker

**Pseudocode:**

```
Suggest corrections within 1 edit distance:
1. Build trie from dictionary
2. DFS with edit tracking:
   a. If edits > max allowed: return
   b. If at end and edits valid: add to suggestions
   c. For each child char: recurse with or without counting edit
```

```java
class SpellChecker {
    Trie trie = new Trie();
    
    SpellChecker(String[] dictionary) {
        for (String word : dictionary) trie.insert(word);
    }
    
    List<String> suggestCorrections(String word) {
        List<String> suggestions = new ArrayList<>();
        dfs(trie.root, new StringBuilder(), word, 0, 0, suggestions);
        return suggestions;
    }
    
    void dfs(TrieNode node, StringBuilder curr, String target, int idx, int edits, List<String> suggestions) {
        if (edits > 1) return;
        if (node.isEndOfWord && idx == target.length()) suggestions.add(curr.toString());
        if (idx >= target.length()) return;
        for (char c = 'a'; c <= 'z'; c++) {
            if (node.children[c - 'a'] != null) {
                curr.append(c);
                int newEdits = (c == target.charAt(idx)) ? edits : edits + 1;
                dfs(node.children[c - 'a'], curr, target, idx + 1, newEdits, suggestions);
                curr.deleteCharAt(curr.length() - 1);
            }
        }
    }
}
```

### Common Patterns

#### 1. Word Dictionary with Wildcards

**Pseudocode:**

```
Search with wildcard '.' matching any character:
1. Use DFS with current node, word, and index
2. Base case: if index == word length, return node.is_end_of_word
3. If current char is '.':
   a. Try ALL children recursively
   b. Return true if any child path matches
4. Else: if char not in children return false
   Otherwise: continue DFS with matching child
```

```java
public boolean searchWithDots(String word) {
    return dfs(root, word, 0);
}
private boolean dfs(TrieNode node, String word, int index) {
    if (index == word.length()) return node.isEndOfWord;
    char c = word.charAt(index);
    if (c == '.') {
        for (TrieNode child : node.children) {
            if (child != null && dfs(child, word, index + 1)) return true;
        }
        return false;
    }
    if (node.children[c - 'a'] == null) return false;
    return dfs(node.children[c - 'a'], word, index + 1);
}
```

#### 2. Replace Words with Roots

**Pseudocode:**

```
1. Build trie from all root words
2. For each word in sentence:
   a. Traverse trie character by character
   b. If reach end-of-word marker: replace with root (prefix)
   c. If can't continue: keep original word
3. Return modified sentence
```

```java
public String replaceWithRoot(String sentence, List<String> roots) {
    Trie trie = new Trie();
    for (String root : roots) trie.insert(root);
    String[] words = sentence.split(" ");
    for (int i = 0; i < words.length; i++) {
        TrieNode node = trie.root;
        for (int j = 0; j < words[i].length(); j++) {
            char c = words[i].charAt(j);
            if (node.children[c - 'a'] == null) break;
            node = node.children[c - 'a'];
            if (node.isEndOfWord) { words[i] = words[i].substring(0, j + 1); break; }
        }
    }
    return String.join(" ", words);
}
```

### Edge Cases to Consider

1. Empty string operations
2. Single character words
3. Overlapping prefixes
4. Case sensitivity
5. Special characters
6. Very long words
7. Words that are prefixes of other words
8. Maximum word length
9. Memory constraints
10. Concurrent access

### Common Pitfalls

1. Not handling memory efficiently
2. Incorrect end-of-word marking
3. Case sensitivity issues
4. Not cleaning up deleted words
5. Inefficient children implementation
6. Not considering space complexity
7. Poor handling of special characters

### Practice Problems by Difficulty

#### Easy

1. Implement Trie (Prefix Tree) (LC #208)
2. Longest Common Prefix (LC #14)
3. Map Sum Pairs (LC #677)

#### Medium

1. Add and Search Word (LC #211)
2. Replace Words (LC #648)
3. Design Search Autocomplete System (LC #642)
4. Word Search II (LC #212)

#### Hard

1. Stream of Characters (LC #1032)
2. Word Squares (LC #425)
3. Palindrome Pairs (LC #336)

### Real-World Applications

1. **Autocomplete Systems**: Search suggestions
2. **Spell Checkers**: Word validation and correction
3. **IP Routing Tables**: Network routing
4. **Phone Directories**: Contact search
5. **Text Editors**: Word completion
6. **DNA Analysis**: Pattern matching
7. **Natural Language Processing**: Word prediction

### Advanced Topics

1. **Compressed Trie (Radix Tree)**:
  - Path compression
  - Space optimization
2. **Ternary Search Tree**:
  - Space-efficient alternative
3. **Suffix Tree/Array**:
  - Pattern matching
  - String operations
4. **Patricia Trie**:
  - Compact representation
5. **Concurrent Trie**:
  - Thread-safe operations

### FAQ Section

**Q: When should I use a Trie vs HashMap for string problems?** A: Use Trie for prefix-based operations (autocomplete, spell check, prefix search), when you need to find all words with a prefix, or for word games. Use HashMap for exact string lookups, frequency counting, or when memory is limited.

**Q: How much space does a Trie use?** A: O(ALPHABET_SIZE × total_characters × average_word_length) in worst case. For 26 lowercase letters, this can be significant. Optimization: use HashMap for children instead of array, or use compressed trie (radix tree).

**Q: How do I implement wildcard search in a Trie?** A: When you encounter a wildcard (like '.'), recursively search ALL children instead of just one specific child. Return true if any child path matches the rest of the pattern.

**Q: Can I use Trie for problems other than strings?** A: Yes! Tries work for any sequence: binary numbers (bitwise trie for XOR problems), arrays of integers, or any data that can be represented as a sequence of discrete symbols.

**Q: How do I delete a word from a Trie?** A: Mark the end-of-word flag as false. Optionally, remove nodes that are no longer needed (have no children and are not end of another word). Deletion is O(m) where m is word length.

### Interview Tips

1. Clarify character set and constraints
2. Consider memory-space tradeoffs
3. Discuss optimization possibilities
4. Handle edge cases explicitly
5. Consider case sensitivity
6. Implement helper functions
7. Test with small examples
8. Consider deletion requirements

---

## 9. Heap and Priority Queue Data Structures

*Tree-Based Structures*

### Introduction

A heap is a specialized tree-based data structure that satisfies the heap property. A priority queue is an abstract data type that operates similarly to a regular queue but with each element having a priority. Heaps are commonly used to implement priority queues.

#### Why a Heap? Comparing Alternatives

| Structure | Insert | getMin() | deleteMin() |
| --- | --- | --- | --- |
| Sorted Array | O(N) | O(1) | O(N) ascending, O(1) descending |
| Sorted Linked List | O(N) | O(1) | O(1) |
| Binary Search Tree | O(N) | O(N) | O(N) |
| Balanced BST | O(log N) | O(log N) | O(log N) |
| **Min Heap** | **O(log N)** | **O(1)** | **O(log N)** |

A heap gives the best balance of all three operations — it's the only structure above with both O(1) minimum lookup *and* O(log N) insert/delete, which is why it's the default choice for repeated min/max extraction.

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (binary heaps are implemented using arrays)
- Tree (conceptual understanding of complete binary trees)
- Basic understanding of logarithmic operations

#### Related Topics

- **Builds on**: Arrays (array-based implementation), Tree (heap is a tree structure)
- **Used in**: Sorting (heap sort), Graph (Dijkstra's, Prim's algorithms)
- **Optimizes**: Greedy algorithms (efficient selection), Intervals (meeting rooms)

### Pattern Recognition Guide

#### When to Use Heap/Priority Queue

**Keywords in problem**: "k largest", "k smallest", "top k", "median", "schedule", "merge sorted"

**Use Heap when you see**:

- Need to repeatedly find min/max element
- K-th largest/smallest element problems
- Merging K sorted lists/arrays
- Stream of data with running statistics
- Priority-based scheduling

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Top K | "k largest", "k smallest", "k most frequent" | Kth Largest, Top K Frequent Elements |
| Merge K Sorted | "merge k lists", "k sorted arrays" | Merge K Sorted Lists |
| Running Median | "median from stream", "sliding window median" | Find Median from Data Stream |
| Scheduling | "minimize wait time", "task scheduling", "CPU" | Task Scheduler, Meeting Rooms II |
| Greedy + Heap | "minimum cost", "optimal selection" | Minimum Cost to Hire K Workers |
| Two Heaps | "balance", "median", "smaller/larger half" | Find Median, Sliding Window Median |

#### When NOT to Use

- Need to access all elements (not just min/max) → use Arrays
- Need sorted iteration → use sorted Arrays or BST
- Simple FIFO/LIFO operations → use Queue/Stack
- K is very small → simple iteration might suffice

### Core Concepts

#### Important Terminologies

- **Heap**: Complete binary tree with heap property
- **Min Heap**: Parent nodes are smaller than or equal to children
- **Max Heap**: Parent nodes are larger than or equal to children
- **Priority Queue**: Queue where elements have priorities
- **Heapify**: Process of creating a heap from an array
- **Heap Property**: Relationship between parent and child nodes
- **Complete Binary Tree**: All levels filled except possibly last
- **Binary Heap**: Implementation using array
- **d-ary Heap**: Each node has d children

#### Time Complexity Analysis

| Operation | Average Case | Worst Case |
| --- | --- | --- |
| Insert | O(log n) | O(log n) |
| Delete Min/Max | O(log n) | O(log n) |
| Get Min/Max | O(1) | O(1) |
| Build Heap | O(n) | O(n) |
| Heapify | O(log n) | O(log n) |
| Decrease Key | O(log n) | O(log n) |
| Increase Key | O(log n) | O(log n) |

#### Space Complexity

- **Binary Heap**: O(n) where n is number of elements
- **d-ary Heap**: O(n) but with different constant factors
- **Priority Queue**: O(n) based on heap implementation

### Implementation

#### Basic Binary Heap

**Pseudocode:**

```
Array-based heap (0-indexed):
- parent(i) = (i - 1) / 2
- left_child(i) = 2*i + 1
- right_child(i) = 2*i + 2

Insert: append to end, sift_up to restore heap property
Extract: swap root with last, remove last, sift_down from root
Sift_up: while parent violates heap property, swap with parent
Sift_down: while children violate heap property, swap with best child
```

```java
class BinaryHeap {
    private List<Integer> heap = new ArrayList<>();
    private boolean maxHeap;
    
    BinaryHeap(boolean maxHeap) { this.maxHeap = maxHeap; }
    
    void insert(int key) {
        heap.add(key);
        siftUp(heap.size() - 1);
    }
    
    int extractTop() {
        if (heap.isEmpty()) throw new RuntimeException("Empty heap");
        int top = heap.get(0);
        int last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) { heap.set(0, last); siftDown(0); }
        return top;
    }
    
    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (maxHeap ? heap.get(parent) < heap.get(i) : heap.get(parent) > heap.get(i)) {
                Collections.swap(heap, i, parent);
                i = parent;
            } else break;
        }
    }
    
    private void siftDown(int i) {
        int size = heap.size();
        while (true) {
            int best = i, left = 2*i+1, right = 2*i+2;
            if (left < size && (maxHeap ? heap.get(left) > heap.get(best) : heap.get(left) < heap.get(best))) best = left;
            if (right < size && (maxHeap ? heap.get(right) > heap.get(best) : heap.get(right) < heap.get(best))) best = right;
            if (best == i) break;
            Collections.swap(heap, i, best);
            i = best;
        }
    }
}
```

#### Priority Queue using heapq

**Pseudocode:**

```
Priority Queue operations:
- push(item, priority): add (priority, index, item) to heap
  (index breaks ties, ensures FIFO for same priority)
- pop(): remove and return item with highest priority (lowest value for min-heap)
- peek(): return top item without removing
- is_empty(): check if heap is empty
```

```java
class PriorityQueueWrapper<T> {
    private PriorityQueue<int[]> queue = new PriorityQueue<>((a, b) -> a[0] - b[0]);
    private Map<Integer, T> items = new HashMap<>();
    private int index = 0;
    
    void push(T item, int priority) {
        queue.offer(new int[]{priority, index});
        items.put(index++, item);
    }
    
    T pop() {
        int[] top = queue.poll();
        return items.remove(top[1]);
    }
    
    boolean isEmpty() { return queue.isEmpty(); }
}
// Note: Java's PriorityQueue can be used directly: new PriorityQueue<>() for min-heap
// or new PriorityQueue<>(Collections.reverseOrder()) for max-heap
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `new PriorityQueue<>()` | Min-heap by default (natural ordering) |
| `new PriorityQueue<>(Collections.reverseOrder())` | Max-heap |
| `new PriorityQueue<>((a, b) -> a[0] - b[0])` | Custom comparator — common when heap elements are arrays/objects |
| `pq.offer(x)` | Insert — O(log n) |
| `pq.poll()` | Remove and return the top — O(log n) |
| `pq.peek()` | Look at the top without removing — O(1) |
| `pq.size()` | Current element count, used to cap a heap at size k |

### Common Applications

#### 1. K-th Largest Element

**Pseudocode:**

```
Using min-heap of size k:
1. For each number in array:
   a. Push to heap
   b. If heap size > k: pop smallest
2. After processing all: heap top is kth largest
(Heap maintains k largest elements, smallest of those is kth largest)
```

```java
public int findKthLargest(int[] nums, int k) {
    PriorityQueue<Integer> heap = new PriorityQueue<>();
    for (int num : nums) {
        heap.offer(num);
        if (heap.size() > k) heap.poll();
    }
    return heap.peek();
}
```

#### 2. Merge K Sorted Lists

**Pseudocode:**

```
1. Create min-heap with first element from each list: (value, list_index, element_index)
2. While heap not empty:
   a. Pop smallest (val, list_idx, elem_idx)
   b. Add val to result
   c. If list has next element: push (next_val, list_idx, elem_idx+1) to heap
3. Return result
```

```java
public ListNode mergeKLists(ListNode[] lists) {
    PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b) -> a.val - b.val);
    for (ListNode node : lists) if (node != null) pq.offer(node);
    ListNode dummy = new ListNode(0), curr = dummy;
    while (!pq.isEmpty()) {
        ListNode node = pq.poll();
        curr.next = node;
        curr = curr.next;
        if (node.next != null) pq.offer(node.next);
    }
    return dummy.next;
}
```

#### 3. Running Median

**Pseudocode:**

```
Two heaps: max-heap for smaller half, min-heap for larger half
Add number:
1. Add to max-heap (smaller half)
2. Move max of smaller to larger (balance values)
3. If larger heap bigger: move min of larger to smaller (balance sizes)
Find median:
- If heaps equal size: average of both tops
- Else: top of larger heap
```

```java
class MedianFinder {
    PriorityQueue<Integer> small = new PriorityQueue<>(Collections.reverseOrder());
    PriorityQueue<Integer> large = new PriorityQueue<>();
    
    public void addNum(int num) {
        small.offer(num);
        large.offer(small.poll());
        if (large.size() > small.size()) small.offer(large.poll());
    }
    
    public double findMedian() {
        return small.size() > large.size() ? small.peek() : (small.peek() + large.peek()) / 2.0;
    }
}
```

#### 4. Merge K Sorted Arrays (e.g. Matrix Rows)

Given a matrix where every row is individually sorted, merge all rows into one fully sorted array — the array analogue of merging K sorted linked lists above.

**Approach:** Seed a min-heap with the first element of every row. Repeatedly pop the smallest, append it to the result, then push the next element from that same row (if any).

```
function mergeSortedRows(matrix):
    heap = min-heap of (value, row, col), seeded with (matrix[r][0], r, 0) for every row r
    result = []
    while heap is not empty:
        (val, r, c) = pop min from heap
        result.add(val)
        if c + 1 < number of columns:
            push (matrix[r][c+1], r, c+1) to heap
    return result
```

```java
public int[] mergeSortedRows(int[][] matrix) {
    int rows = matrix.length, cols = matrix[0].length;
    PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // {value, row, col}
    for (int r = 0; r < rows; r++) {
        heap.offer(new int[]{matrix[r][0], r, 0});
    }
    int[] result = new int[rows * cols];
    int idx = 0;
    while (!heap.isEmpty()) {
        int[] top = heap.poll();
        result[idx++] = top[0];
        int r = top[1], c = top[2];
        if (c + 1 < cols) {
            heap.offer(new int[]{matrix[r][c + 1], r, c + 1});
        }
    }
    return result;
}
```

**Time Complexity:** O(N × M × log N), where N = rows **Space Complexity:** O(N)

#### 5. Kth Smallest Pair Sum

Given two sorted arrays A and B, consider every possible pair sum `A[i] + B[j]`; find the k-th smallest such sum without generating all N×M pairs.

**Approach:** Start from the smallest possible pair (index 0, 0) and use a min-heap to always expand from the current smallest sum toward its two neighboring candidates (advance i or advance j), tracking visited index pairs to avoid pushing the same pair twice.

```java
public int kthSmallestPairSum(int[] A, int[] B, int k) {
    int n = A.length, m = B.length;
    PriorityQueue<int[]> heap = new PriorityQueue<>(
        (x, y) -> (A[x[0]] + B[x[1]]) - (A[y[0]] + B[y[1]])
    );
    Set<Long> visited = new HashSet<>();
    heap.offer(new int[]{0, 0});
    visited.add(0L);

    int result = -1;
    for (int count = 0; count < k; count++) {
        int[] top = heap.poll();
        int i = top[0], j = top[1];
        result = A[i] + B[j];

        if (i + 1 < n && visited.add((long) (i + 1) * m + j)) {
            heap.offer(new int[]{i + 1, j});
        }
        if (j + 1 < m && visited.add((long) i * m + (j + 1))) {
            heap.offer(new int[]{i, j + 1});
        }
    }
    return result;
}
```

**Time Complexity:** O(K log K) **Space Complexity:** O(K)

### Edge Cases to Consider

1. Empty heap operations
2. Single element heap
3. Duplicate priorities
4. Equal elements
5. Negative priorities
6. Maximum capacity
7. Priority overflow/underflow
8. Concurrent access
9. Memory constraints
10. Large number of operations

### Common Pitfalls

1. Not maintaining heap property
2. Incorrect parent-child relationships
3. Array index errors
4. Not handling duplicates properly
5. Inefficient heapify implementation
6. Memory leaks
7. Priority inversion

### Practice Problems by Difficulty

#### Easy

1. Last Stone Weight (LC #1046)
2. Kth Largest Element in a Stream (LC #703)
3. Relative Ranks (LC #506)

#### Medium

1. Kth Largest Element in an Array (LC #215)
2. Top K Frequent Elements (LC #347)
3. Task Scheduler (LC #621)
4. Ugly Number II (LC #264)

#### Hard

1. Find Median from Data Stream (LC #295)
2. Merge k Sorted Lists (LC #23)
3. Sliding Window Maximum (LC #239)

### Real-World Applications

1. **Operating Systems**: Process scheduling
2. **Graph Algorithms**: Dijkstra's shortest path
3. **Data Compression**: Huffman coding
4. **Event-Driven Simulation**: Event scheduling
5. **Network Management**: Packet scheduling
6. **Database Systems**: Query optimization
7. **Load Balancing**: Task prioritization

### Advanced Topics

1. **Fibonacci Heap**:
  - Amortized complexity
  - Decrease key operation
2. **Binomial Heap**:
  - Multiple trees
  - Merge operation
3. **Pairing Heap**:
  - Simple implementation
  - Good practical performance
4. **Double-Ended Priority Queue**:
  - Min-max heap
  - Deap
5. **Concurrent Priority Queue**:
  - Lock-free implementation
  - Skip list based

### FAQ Section

**Q: When should I use a heap vs sorting?** A: Use heap when you need the k smallest/largest elements (O(n log k) vs O(n log n)), streaming data, or repeated min/max extraction. Sort when you need all elements in order or will access by index.

**Q: How do I implement a max heap when the library only provides min heap?** A: Negate the values: push `-value` and negate when popping. In Python: `heapq.heappush(heap, -value)`. Alternatively, use tuples with negated priority: `(-priority, value)`.

**Q: What's the difference between heap and priority queue?** A: Priority queue is the abstract data type (ADT) - elements with priorities, highest priority served first. Heap is the most common implementation of priority queue. Other implementations: sorted array, unsorted array, BST.

**Q: Why is building a heap O(n) instead of O(n log n)?** A: Using heapify (sift-down from bottom), most nodes are near the bottom and need few swaps. Mathematical analysis shows total work is O(n). Inserting n elements one by one is O(n log n).

**Q: How do I find the kth largest element efficiently?** A: Use a min-heap of size k. For each element: if heap size < k, push it; else if element > heap top, pop and push. After processing all elements, heap top is kth largest. Time: O(n log k).

### Interview Tips

1. Clarify heap type requirements
2. Consider built-in implementations
3. Handle edge cases explicitly
4. Analyze space-time tradeoffs
5. Consider custom comparators
6. Test with small examples
7. Optimize for specific operations
8. Consider thread safety needs

---

## 10. Matrix Data Structure and Algorithms

*Advanced Data Structures*

### Introduction

A matrix is a 2D array structure that organizes data in rows and columns. Matrix operations are fundamental in computer graphics, scientific computing, and many algorithmic problems. Understanding matrix manipulation is crucial for solving grid-based problems efficiently.

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (matrices are 2D arrays)
- Basic understanding of nested loops
- Coordinate systems (row, column indexing)

#### Related Topics

- **Builds on**: Arrays (extension to 2D)
- **Traversal uses**: Graph (DFS/BFS for grid problems), Recursion
- **Optimization with**: Dynamic Programming (grid DP problems)

### Pattern Recognition Guide

#### When to Use Matrix Techniques

**Keywords in problem**: "grid", "matrix", "2D array", "rows and columns", "cell", "board"

**Use Matrix techniques when you see**:

- 2D grid traversal problems
- Image manipulation (rotate, flip)
- Path finding in grids
- Game boards (Sudoku, Tic-tac-toe)
- Dynamic programming on grids

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Traversal | "spiral", "diagonal", "zigzag" | Spiral Matrix, Diagonal Traverse |
| Rotation/Transformation | "rotate 90°", "flip", "transpose" | Rotate Image, Flip and Invert |
| Search in Matrix | "sorted matrix", "search element" | Search 2D Matrix, Kth Smallest |
| Island/Connected Components | "number of islands", "surrounded regions" | Number of Islands, Flood Fill |
| Path Finding | "unique paths", "minimum path sum" | Unique Paths, Minimum Path Sum |
| Game Simulation | "game of life", "battleship", "sudoku" | Game of Life, Valid Sudoku |

#### When NOT to Use

- Data is 1D linear → use Arrays
- Complex relationships beyond grid → use Graph
- Sparse matrix with few elements → consider Hashing

#### Direction Arrays (Memorize)

```
4-directions: dx = [-1, 0, 1, 0], dy = [0, 1, 0, -1]
8-directions: Include diagonals [-1,-1], [-1,1], [1,-1], [1,1]
```

### Core Concepts

#### Important Terminologies

- **Matrix**: 2D array of elements arranged in rows and columns
- **Row**: Horizontal line of elements
- **Column**: Vertical line of elements
- **Diagonal**: Elements where row index equals column index
- **Transpose**: Matrix flipped over its diagonal
- **Identity Matrix**: Square matrix with 1s on diagonal, 0s elsewhere
- **Sparse Matrix**: Matrix with mostly zero elements
- **Dense Matrix**: Matrix with mostly non-zero elements
- **Square Matrix**: Equal number of rows and columns
- **Rectangular Matrix**: Different number of rows and columns
- **Symmetric Matrix**: Equal to its transpose

#### Matrix Properties

1. **Dimensions**: m × n (m rows, n columns)
2. **Access Pattern**: matrix[row][column]
3. **Memory Layout**: Contiguous in row-major or column-major order
4. **Common Operations**: Transpose, Rotation, Search, Traversal

#### Time Complexity Analysis

| Operation | Time Complexity | Space Complexity |
| --- | --- | --- |
| Access Element | O(1) | O(1) |
| Row Traversal | O(n) | O(1) |
| Column Traversal | O(m) | O(1) |
| Matrix Multiplication | O(n³) | O(n²) |
| Transpose | O(m×n) | O(1) or O(m×n) |
| Rotation | O(m×n) | O(1) or O(m×n) |
| Search | O(m×n) | O(1) |
| DFS/BFS | O(m×n) | O(m×n) |

### Implementation Patterns

#### 1. Matrix Creation and Basic Operations

**Pseudocode:**

```
Create matrix: initialize rows × cols 2D array with default value
Transpose: swap matrix[i][j] with matrix[j][i] for all i < j
Get dimensions: (len(matrix), len(matrix[0]))
Access element: matrix[row][col]
```

#### 2. Matrix Rotation

**Pseudocode:**

```
Rotate 90° clockwise (in-place):
1. Transpose: for i < j, swap matrix[i][j] with matrix[j][i]
2. Reverse each row

Rotate 90° counter-clockwise:
1. Transpose the matrix
2. Reverse each column (or: reverse rows first, then transpose)
```

```java
public void rotate(int[][] matrix) {
    int n = matrix.length;
    // Transpose
    for (int i = 0; i < n; i++)
        for (int j = i; j < n; j++) {
            int temp = matrix[i][j];
            matrix[i][j] = matrix[j][i];
            matrix[j][i] = temp;
        }
    // Reverse each row
    for (int i = 0; i < n; i++)
        for (int j = 0; j < n / 2; j++) {
            int temp = matrix[i][j];
            matrix[i][j] = matrix[i][n - 1 - j];
            matrix[i][n - 1 - j] = temp;
        }
}
```

#### 3. Spiral Traversal

**Pseudocode:**

```
1. Initialize boundaries: top=0, bottom=m-1, left=0, right=n-1
2. While top <= bottom AND left <= right:
   a. Traverse right: row=top, col from left to right
   b. top++
   c. Traverse down: col=right, row from top to bottom
   d. right--
   e. If top <= bottom: traverse left: row=bottom, col from right to left
   f. bottom--
   g. If left <= right: traverse up: col=left, row from bottom to top
   h. left++
```

```java
public List<Integer> spiralOrder(int[][] matrix) {
    List<Integer> result = new ArrayList<>();
    if (matrix.length == 0) return result;
    int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;
    while (top <= bottom && left <= right) {
        for (int j = left; j <= right; j++) result.add(matrix[top][j]);
        top++;
        for (int i = top; i <= bottom; i++) result.add(matrix[i][right]);
        right--;
        if (top <= bottom) { for (int j = right; j >= left; j--) result.add(matrix[bottom][j]); bottom--; }
        if (left <= right) { for (int i = bottom; i >= top; i--) result.add(matrix[i][left]); left++; }
    }
    return result;
}
```

#### 4. Matrix Search

**Pseudocode:**

```
Search in row-wise and column-wise sorted matrix:
1. Start at top-right corner (row=0, col=n-1)
2. While within bounds:
   a. If matrix[row][col] == target: found
   b. If matrix[row][col] > target: col-- (eliminate column)
   c. If matrix[row][col] < target: row++ (eliminate row)
3. Return not found
```

```java
public boolean searchMatrix(int[][] matrix, int target) {
    if (matrix.length == 0) return false;
    int row = 0, col = matrix[0].length - 1;
    while (row < matrix.length && col >= 0) {
        if (matrix[row][col] == target) return true;
        else if (matrix[row][col] > target) col--;
        else row++;
    }
    return false;
}
```

#### 5. Island Problems (DFS)

**Pseudocode:**

```
Count islands:
1. For each cell (i, j) in grid:
   a. If cell is land ('1'):
      - Increment island count
      - DFS to mark all connected land as visited
2. DFS(i, j):
   a. If out of bounds OR not land: return
   b. Mark cell as visited (e.g., change to '#')
   c. DFS on all 4 neighbors (up, down, left, right)
```

```java
public int numIslands(char[][] grid) {
    int count = 0;
    for (int i = 0; i < grid.length; i++) {
        for (int j = 0; j < grid[0].length; j++) {
            if (grid[i][j] == '1') { dfs(grid, i, j); count++; }
        }
    }
    return count;
}
private void dfs(char[][] grid, int i, int j) {
    if (i < 0 || i >= grid.length || j < 0 || j >= grid[0].length || grid[i][j] != '1') return;
    grid[i][j] = '#';
    dfs(grid, i+1, j); dfs(grid, i-1, j); dfs(grid, i, j+1); dfs(grid, i, j-1);
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `matrix.length` / `matrix[0].length` | Row count and column count — there's no single "size" method for a 2D array |
| `new int[m][n]` | Allocate an m×n grid, every cell defaulting to 0 |
| `Arrays.fill(matrix[i], val)` | Fill one row with a value (call once per row — there's no single-call 2D fill) |
| `Arrays.deepToString(matrix)` | Printable form of a 2D array for debugging |

### Common Techniques

#### 1. Direction Arrays

**Pseudocode:**

```
4-directional movement (up, right, down, left):
dx = [-1, 0, 1, 0]
dy = [0, 1, 0, -1]

8-directional (including diagonals):
Add: [-1,-1], [-1,1], [1,-1], [1,1]

Move: new_x = x + dx[i], new_y = y + dy[i]
Check bounds: 0 <= new_x < rows AND 0 <= new_y < cols
```

```java
// 4 directions (up, right, down, left)
int[] dx = {-1, 0, 1, 0};
int[] dy = {0, 1, 0, -1};
// 8 directions
int[] dx8 = {-1, -1, -1, 0, 0, 1, 1, 1};
int[] dy8 = {-1, 0, 1, -1, 1, -1, 0, 1};
boolean isValid(int x, int y, int rows, int cols) {
    return x >= 0 && x < rows && y >= 0 && y < cols;
}
```

#### 2. Layer by Layer Processing

**Pseudocode:**

```
Process matrix in concentric layers:
1. layers = min(m, n) / 2
2. For each layer from 0 to layers-1:
   a. first = layer (starting index)
   b. last = min(m, n) - 1 - layer (ending index)
   c. Process elements in current layer ring
```

```java
void processMatrixLayers(int[][] matrix) {
    int m = matrix.length, n = matrix[0].length;
    int layers = Math.min(m, n) / 2;
    for (int layer = 0; layer < layers; layer++) {
        int first = layer, last = Math.min(m, n) - 1 - layer;
        for (int i = first; i < last; i++) {
            // Process current layer
        }
    }
}
```

### Edge Cases to Consider

1. Empty matrix
2. Single element matrix
3. Single row matrix
4. Single column matrix
5. Square vs rectangular matrix
6. Matrix with negative numbers
7. Matrix with duplicates
8. Sparse matrix
9. Identity matrix
10. Matrix with all same elements

### Common Pitfalls

1. Row/column index confusion
2. Out of bounds access
3. Incorrect rotation logic
4. Not handling empty matrix
5. Memory inefficient solutions
6. Incorrect traversal order
7. Missing edge cases
8. Modifying input when not allowed

### Practice Problems by Difficulty

#### Easy

1. Matrix Diagonal Sum (LC #1572)
2. Flood Fill (LC #733)
3. Transpose Matrix (LC #867)

#### Medium

1. Rotate Image (LC #48)
2. Spiral Matrix (LC #54)
3. Set Matrix Zeroes (LC #73)
4. Search a 2D Matrix (LC #74)

#### Hard

1. Word Search II (LC #212)
2. Sudoku Solver (LC #37)
3. Maximum Rectangle (LC #85)

### Real-World Applications

1. **Image Processing**:
  - Pixel manipulation
  - Filters and transformations
2. **Computer Graphics**:
  - 2D transformations
  - Game board representations
3. **Scientific Computing**:
  - Linear algebra operations
  - Numerical methods
4. **Machine Learning**:
  - Feature matrices
  - Convolutional operations
5. **Game Development**:
  - Game boards
  - Collision detection
6. **Data Analysis**:
  - Correlation matrices
  - Heat maps

### Advanced Topics

1. **Matrix Optimization**:
  - Cache-friendly access
  - Memory-efficient storage
2. **Sparse Matrix Techniques**:
  - Compressed storage
  - Efficient operations
3. **Special Matrices**:
  - Toeplitz matrix
  - Circulant matrix
4. **Matrix Decomposition**:
  - LU decomposition
  - QR decomposition

### FAQ Section

**Q: How do I traverse a matrix in spiral order?** A: Maintain four boundaries (top, bottom, left, right). Go right along top row (increment top), down along right column (decrement right), left along bottom row (decrement bottom), up along left column (increment left). Repeat until boundaries cross.

**Q: How do I rotate a matrix 90 degrees clockwise in place?** A: Transpose the matrix (swap matrix[i][j] with matrix[j][i]), then reverse each row. For counter-clockwise: transpose then reverse each column (or reverse rows first, then transpose).

**Q: How do I search in a row-wise and column-wise sorted matrix?** A: Start from top-right (or bottom-left) corner. If target < current, move left. If target > current, move down. This eliminates one row or column each step: O(m+n) time.

**Q: What are direction arrays and how do I use them?** A: Direction arrays encode movement: `dx = [-1,0,1,0]`, `dy = [0,1,0,-1]` for 4-directional (up, right, down, left). Loop through directions: `newX = x + dx[i]`, `newY = y + dy[i]`. Add diagonals for 8-directional.

**Q: How do I handle island/flood fill problems?** A: Use DFS or BFS from each unvisited land cell. Mark cells as visited (modify in place or use visited set). Count connected components for number of islands. Track component size for island area.

### Interview Tips

1. Clarify matrix properties
2. Consider space optimization
3. Handle edge cases explicitly
4. Use direction arrays
5. Consider in-place operations
6. Draw examples
7. Test boundary conditions
8. Optimize traversal patterns
9. Consider symmetry properties
10. Discuss trade-offs

---

## 11. Graph Data Structure and Algorithms

*Advanced Data Structures*

### Introduction

A graph is a non-linear data structure consisting of vertices (nodes) and edges that connect these vertices. Graphs are used to represent networks, relationships, and various real-world problems from social networks to computer networks.

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (for adjacency list/matrix representation)
- Queue (essential for BFS traversal)
- Stack (for iterative DFS)
- Recursion (for recursive DFS)
- Hashing (for visited set, adjacency map)

#### Related Topics

- **Builds on**: Tree (trees are special graphs), Linked List (adjacency lists)
- **Algorithms use**: Heap (Dijkstra's), Dynamic Programming (shortest paths)
- **Traversal relates to**: Backtracking (graph exploration)

### Pattern Recognition Guide

#### When to Use Graph Algorithms

**Keywords in problem**: "connected", "path", "network", "nodes/vertices", "edges", "reachable"

**Use Graphs when you see**:

- Entities with relationships/connections
- Network or map traversal problems
- Dependency relationships (prerequisites)
- Finding shortest/longest paths
- Detecting cycles or connectivity

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| BFS | "shortest path (unweighted)", "level order", "minimum steps" | Word Ladder, Rotting Oranges |
| DFS | "all paths", "connected components", "explore all" | Number of Islands, Clone Graph |
| Topological Sort | "prerequisites", "ordering", "dependencies", "schedule" | Course Schedule, Alien Dictionary |
| Union-Find | "connected components", "groups", "union", "redundant" | Number of Provinces, Redundant Connection |
| Dijkstra | "shortest path (weighted)", "minimum cost", "cheapest" | Network Delay Time, Cheapest Flights |
| Cycle Detection | "detect cycle", "circular dependency", "valid tree" | Course Schedule, Graph Valid Tree |

#### When NOT to Use

- Data is strictly hierarchical with single parent → use Tree
- Simple sequential processing → use Arrays
- Grid without complex connectivity → may use simpler Matrix traversal
- Problem doesn't involve relationships between entities

### Core Concepts

#### Important Terminologies

- **Vertex/Node**: Basic unit of a graph
- **Edge**: Connection between two vertices
- **Directed Graph**: Edges have direction
- **Undirected Graph**: Edges are bidirectional
- **Weighted Graph**: Edges have weights/costs
- **Path**: Sequence of vertices connected by edges
- **Cycle**: Path that starts and ends at same vertex
- **DAG**: Directed Acyclic Graph (no cycles)
- **Connected Component**: Subset of connected vertices
- **Degree**: Number of edges connected to a vertex
- **Tree**: Connected graph with no cycles
- **Bipartite Graph**: Vertices can be split into two sets
- **Strongly Connected**: Every vertex reachable from every other
- **Adjacency**: Direct connection between vertices

#### Graph Representations

1. **Adjacency Matrix**:
  - 2D array where matrix[i][j] represents edge from i to j
  - Space: O(V²)
  - Good for dense graphs
2. **Adjacency List**:
  - Array of lists where list[i] contains vertices adjacent to i
  - Space: O(V + E)
  - Good for sparse graphs
3. **Edge List**:
  - List of all edges in graph
  - Space: O(E)
  - Good for algorithms that process all edges

#### Time Complexity Analysis

| Operation | Adjacency List | Adjacency Matrix |
| --- | --- | --- |
| Add Vertex | O(1) | O(V²) |
| Add Edge | O(1) | O(1) |
| Remove Vertex | O(V + E) | O(V²) |
| Remove Edge | O(E) | O(1) |
| Query Edge | O(V) | O(1) |
| Find Neighbors | O(V) | O(V) |
| Storage Space | O(V + E) | O(V²) |

### Implementation

#### Basic Graph using Adjacency List

**Pseudocode:**

```
Graph structure:
- Use dictionary/map where key=vertex, value=list of neighbors
- add_vertex(v): if v not in graph, create empty list for v
- add_edge(v1, v2): add v2 to v1's list; if undirected, add v1 to v2's list
- get_vertices(): return all keys
- get_edges(): collect all (v, neighbor) pairs from adjacency lists
```

```java
class Graph {
    Map<Integer, List<Integer>> graph = new HashMap<>();
    boolean directed;
    
    Graph(boolean directed) { this.directed = directed; }
    
    void addVertex(int v) { graph.putIfAbsent(v, new ArrayList<>()); }
    
    void addEdge(int v1, int v2) {
        addVertex(v1); addVertex(v2);
        graph.get(v1).add(v2);
        if (!directed) graph.get(v2).add(v1);
    }
    
    Set<Integer> getVertices() { return graph.keySet(); }
    
    List<int[]> getEdges() {
        List<int[]> edges = new ArrayList<>();
        Set<String> seen = new HashSet<>();
        for (int v : graph.keySet()) {
            for (int neighbor : graph.get(v)) {
                String key = directed ? v + "-" + neighbor : Math.min(v, neighbor) + "-" + Math.max(v, neighbor);
                if (!seen.contains(key)) { edges.add(new int[]{v, neighbor}); seen.add(key); }
            }
        }
        return edges;
    }
}
```

#### Weighted Graph Implementation

**Pseudocode:**

```
Weighted Graph structure:
- Use nested dictionary: graph[v1][v2] = weight
- add_edge(v1, v2, weight): graph[v1][v2] = weight
- For undirected: also set graph[v2][v1] = weight
- get_weight(v1, v2): return graph[v1][v2] or infinity if not exists
```

```java
class WeightedGraph {
    Map<Integer, Map<Integer, Integer>> graph = new HashMap<>();
    boolean directed;
    
    WeightedGraph(boolean directed) { this.directed = directed; }
    
    void addVertex(int v) { graph.putIfAbsent(v, new HashMap<>()); }
    
    void addEdge(int v1, int v2, int weight) {
        addVertex(v1); addVertex(v2);
        graph.get(v1).put(v2, weight);
        if (!directed) graph.get(v2).put(v1, weight);
    }
    
    int getWeight(int v1, int v2) {
        return graph.getOrDefault(v1, new HashMap<>()).getOrDefault(v2, Integer.MAX_VALUE);
    }
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `graph.computeIfAbsent(v, k -> new ArrayList<>()).add(neighbor)` | Add an edge without a separate null-check for a vertex seen for the first time |
| `new ArrayDeque<>()` | The queue used for BFS — faster than `LinkedList` as a `Queue` |
| `new boolean[n]` / `new HashSet<>()` | Visited-tracking, indexed by vertex number or by arbitrary key |
| `Collections.reverse(list)` | Topological sort (DFS-based) builds the order backward, then reverses it once at the end |
| `PriorityQueue<int[]>` with a comparator | The min-heap that drives Dijkstra's and Prim's algorithms |

### Common Algorithms

#### 1. Depth-First Search (DFS)

**Pseudocode:**

```
1. Mark start vertex as visited
2. Process start vertex (print, add to result, etc.)
3. For each neighbor of start:
   a. If neighbor not visited:
      - Recursively call DFS on neighbor
```

```java
public void dfs(Map<Integer, List<Integer>> graph, int start, Set<Integer> visited) {
    visited.add(start);
    System.out.print(start + " ");
    for (int neighbor : graph.getOrDefault(start, new ArrayList<>())) {
        if (!visited.contains(neighbor)) {
            dfs(graph, neighbor, visited);
        }
    }
}
```

#### 2. Breadth-First Search (BFS)

**Pseudocode:**

```
1. Create visited set, add start to it
2. Create queue, enqueue start
3. While queue not empty:
   a. Dequeue vertex, process it
   b. For each neighbor of vertex:
      - If not visited: mark visited, enqueue neighbor
```

```java
public void bfs(Map<Integer, List<Integer>> graph, int start) {
    Set<Integer> visited = new HashSet<>();
    Queue<Integer> queue = new LinkedList<>();
    visited.add(start);
    queue.offer(start);
    while (!queue.isEmpty()) {
        int vertex = queue.poll();
        System.out.print(vertex + " ");
        for (int neighbor : graph.getOrDefault(vertex, new ArrayList<>())) {
            if (!visited.contains(neighbor)) {
                visited.add(neighbor);
                queue.offer(neighbor);
            }
        }
    }
}
```

#### 3. Dijkstra's Shortest Path

**Pseudocode:**

```
1. Initialize distances: all vertices = infinity, start = 0
2. Create min-heap priority queue with (0, start)
3. While priority queue not empty:
   a. Pop (current_dist, current_vertex)
   b. If current_dist > distances[current_vertex]: skip (stale entry)
   c. For each neighbor with edge weight:
      - new_dist = current_dist + weight
      - If new_dist < distances[neighbor]:
        Update distances[neighbor], push (new_dist, neighbor) to queue
4. Return distances array
```

```java
public int[] dijkstra(int[][] graph, int start) {
    int n = graph.length;
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[start] = 0;
    PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);
    pq.offer(new int[]{start, 0});
    while (!pq.isEmpty()) {
        int[] curr = pq.poll();
        int u = curr[0], d = curr[1];
        if (d > dist[u]) continue;
        for (int v = 0; v < n; v++) {
            if (graph[u][v] > 0 && dist[u] + graph[u][v] < dist[v]) {
                dist[v] = dist[u] + graph[u][v];
                pq.offer(new int[]{v, dist[v]});
            }
        }
    }
    return dist;
}
```

#### 4. Topological Sort

**Pseudocode:**

```
1. Create visited set and result stack
2. For each vertex in graph:
   a. If not visited: call DFS on it
3. DFS(vertex):
   a. Mark vertex as visited
   b. For each neighbor: if not visited, DFS(neighbor)
   c. After processing all neighbors: push vertex to stack
4. Return reversed stack (or pop elements one by one)
```

```java
public List<Integer> topologicalSort(Map<Integer, List<Integer>> graph) {
    Set<Integer> visited = new HashSet<>();
    Stack<Integer> stack = new Stack<>();
    for (int vertex : graph.keySet())
        if (!visited.contains(vertex)) dfs(graph, vertex, visited, stack);
    Collections.reverse(stack);
    return new ArrayList<>(stack);
}
private void dfs(Map<Integer, List<Integer>> graph, int v, Set<Integer> visited, Stack<Integer> stack) {
    visited.add(v);
    for (int neighbor : graph.getOrDefault(v, new ArrayList<>()))
        if (!visited.contains(neighbor)) dfs(graph, neighbor, visited, stack);
    stack.push(v);
}
```

#### 5. Union-Find (Disjoint Set)

**Pseudocode:**

```
Initialize: parent[v] = v for all vertices, rank[v] = 0

Find(x) with path compression:
1. If parent[x] != x: parent[x] = Find(parent[x])
2. Return parent[x]

Union(x, y) with union by rank:
1. rootX = Find(x), rootY = Find(y)
2. If rootX == rootY: return (already same set)
3. Attach smaller rank tree under larger rank tree
4. If ranks equal: increment rank of new root
```

```java
class UnionFind {
    int[] parent, rank;
    UnionFind(int n) {
        parent = new int[n]; rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
    }
    int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }
    void union(int x, int y) {
        int px = find(x), py = find(y);
        if (px == py) return;
        if (rank[px] < rank[py]) parent[px] = py;
        else if (rank[px] > rank[py]) parent[py] = px;
        else { parent[py] = px; rank[px]++; }
    }
}
```

#### 6. Topological Sort (BFS / Kahn's Algorithm)

An alternative to the DFS-based topological sort above. Repeatedly remove vertices with indegree 0 (no remaining dependencies), decrementing the indegree of their neighbors as they're removed. If fewer than N vertices are ever processed, the graph has a cycle.

```
function topologicalSortBFS(graph, n):
    indegree = indegree count of every vertex
    queue = all vertices with indegree 0
    order = []
    while queue is not empty:
        u = dequeue()
        order.add(u)
        for v in graph[u]:
            indegree[v] -= 1
            if indegree[v] == 0: enqueue(v)
    if length(order) != n: graph has a cycle
    return order
```

```java
public List<Integer> topologicalSortBFS(Map<Integer, List<Integer>> graph, int n) {
    int[] indegree = new int[n];
    for (int u : graph.keySet()) {
        for (int v : graph.get(u)) indegree[v]++;
    }
    Queue<Integer> queue = new LinkedList<>();
    for (int i = 0; i < n; i++) {
        if (indegree[i] == 0) queue.offer(i);
    }
    List<Integer> order = new ArrayList<>();
    while (!queue.isEmpty()) {
        int u = queue.poll();
        order.add(u);
        for (int v : graph.getOrDefault(u, new ArrayList<>())) {
            if (--indegree[v] == 0) queue.offer(v);
        }
    }
    if (order.size() != n) throw new IllegalStateException("Graph has a cycle");
    return order;
}
```

**Time Complexity:** O(V + E) **Space Complexity:** O(V)

#### 7. Multi-Source BFS: Rotten Oranges

Given a grid where cells are empty (0), fresh (1), or rotten (2), every minute a fresh orange adjacent to a rotten one becomes rotten. Find the minimum time for all oranges to rot, or -1 if impossible.

**Approach:** Instead of running BFS once per rotten orange, seed the queue with **every** rotten orange at once (multi-source BFS) and expand outward in lockstep, tracking the time each cell turned rotten. The answer is the maximum recorded time; if any fresh orange never gets reached, return -1.

```
function orangesRotting(mat):
    time = matrix of same size, initialized to -1
    queue = all (i, j) where mat[i][j] == 2, with time[i][j] = 0
    while queue is not empty:
        (x, y) = dequeue()
        for (nx, ny) in the 4 neighbors of (x, y):
            if time[nx][ny] == -1:
                time[nx][ny] = time[x][y] + 1
                if mat[nx][ny] == 1: mat[nx][ny] = 2
                enqueue(nx, ny)
    ans = 0
    for each cell:
        if mat[cell] == 1: return -1   // never rotted
        if mat[cell] == 2: ans = max(ans, time[cell])
    return ans
```

```java
public int orangesRotting(int[][] mat) {
    int n = mat.length, m = mat[0].length;
    int[][] time = new int[n][m];
    for (int[] row : time) Arrays.fill(row, -1);
    Queue<int[]> queue = new LinkedList<>();
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
            if (mat[i][j] == 2) {
                queue.offer(new int[]{i, j});
                time[i][j] = 0;
            }
        }
    }
    int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    while (!queue.isEmpty()) {
        int[] cell = queue.poll();
        for (int[] d : dirs) {
            int nx = cell[0] + d[0], ny = cell[1] + d[1];
            if (nx >= 0 && nx < n && ny >= 0 && ny < m && time[nx][ny] == -1) {
                queue.offer(new int[]{nx, ny});
                time[nx][ny] = time[cell[0]][cell[1]] + 1;
                if (mat[nx][ny] == 1) mat[nx][ny] = 2;
            }
        }
    }
    int ans = 0;
    for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
            if (mat[i][j] == 1) return -1;
            if (mat[i][j] == 2) ans = Math.max(ans, time[i][j]);
        }
    }
    return ans;
}
```

**Time Complexity:** O(N × M) **Space Complexity:** O(N × M)

#### 8. Bipartite Graph Check

A graph is bipartite if its vertices can be split into two sets such that no two vertices in the same set are adjacent. This can be tested by trying to 2-color the graph: color each vertex the opposite color of its parent, and fail as soon as two adjacent vertices share a color.

```
function isBipartite(graph, n):
    color = array of n, all -1
    for i from 0 to n - 1:
        if color[i] == -1:
            color[i] = 0
            if not dfs(i, graph, color): return false
    return true

function dfs(u, graph, color):
    for v in graph[u]:
        if color[v] == -1:
            color[v] = 1 - color[u]
            if not dfs(v, graph, color): return false
        else if color[v] == color[u]:
            return false
    return true
```

```java
public boolean isBipartite(Map<Integer, List<Integer>> graph, int n) {
    int[] color = new int[n];
    Arrays.fill(color, -1);
    for (int i = 0; i < n; i++) {
        if (color[i] == -1) {
            color[i] = 0;
            if (!bipartiteDFS(graph, i, color)) return false;
        }
    }
    return true;
}
private boolean bipartiteDFS(Map<Integer, List<Integer>> graph, int u, int[] color) {
    for (int v : graph.getOrDefault(u, new ArrayList<>())) {
        if (color[v] == -1) {
            color[v] = 1 - color[u];
            if (!bipartiteDFS(graph, v, color)) return false;
        } else if (color[v] == color[u]) {
            return false;
        }
    }
    return true;
}
```

**Time Complexity:** O(V + E) **Space Complexity:** O(V)

#### 9. Minimum Spanning Tree: Kruskal's Algorithm

A Minimum Spanning Tree (MST) of a connected weighted graph is a subset of edges connecting all vertices with the minimum possible total edge weight. Kruskal's algorithm sorts all edges by weight and greedily adds each edge that doesn't create a cycle, using the **Union-Find** structure defined above to test connectivity in near O(1).

**Prim's Algorithm** is a common alternative: starting from any vertex, repeatedly extend the tree by choosing the cheapest edge that connects a new vertex, using a min-heap of candidate edges.

```
function kruskalMST(n, edges):     // edges = (u, v, weight)
    sort edges by weight ascending
    uf = UnionFind(n)
    totalWeight = 0
    for (u, v, w) in edges:
        if find(u) != find(v):
            union(u, v)
            totalWeight += w
    return totalWeight
```

```java
public int kruskalMST(int n, int[][] edges) {
    Arrays.sort(edges, (a, b) -> a[2] - b[2]);
    UnionFind uf = new UnionFind(n);
    int totalWeight = 0;
    for (int[] edge : edges) {
        int u = edge[0], v = edge[1], w = edge[2];
        if (uf.find(u) != uf.find(v)) {
            uf.union(u, v);
            totalWeight += w;
        }
    }
    return totalWeight;
}
```

**Time Complexity:** O(E log E) for sorting **Space Complexity:** O(V)

#### 10. Bellman-Ford Algorithm

Finds shortest distances from a source to all vertices, like Dijkstra, but also works with **negative edge weights** and can detect negative-weight cycles (which Dijkstra cannot handle). It relaxes every edge N-1 times — the maximum number of edges in any shortest path without a cycle.

```
function bellmanFord(n, edges, source):
    dist = array of n, all infinity
    dist[source] = 0
    repeat (n - 1) times:
        for (u, v, w) in edges:
            if dist[u] + w < dist[v]: dist[v] = dist[u] + w
    // one more pass: if any edge still relaxes, a negative cycle exists
    return dist
```

```java
public int[] bellmanFord(int n, int[][] edges, int source) {
    int[] dist = new int[n];
    Arrays.fill(dist, Integer.MAX_VALUE);
    dist[source] = 0;
    for (int i = 0; i < n - 1; i++) {
        for (int[] edge : edges) {
            int u = edge[0], v = edge[1], w = edge[2];
            if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                dist[v] = dist[u] + w;
            }
        }
    }
    for (int[] edge : edges) {
        int u = edge[0], v = edge[1], w = edge[2];
        if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
            throw new IllegalStateException("Graph contains a negative cycle");
        }
    }
    return dist;
}
```

**Time Complexity:** O(V × E) **Space Complexity:** O(V)

#### 11. Floyd-Warshall Algorithm

Computes shortest distances between **every pair** of vertices at once, by considering each vertex k as a possible intermediate stop on the path between every pair (i, j) and relaxing if routing through k is shorter.

```
function floydWarshall(dist):      // dist[i][j] = direct edge weight, or infinity
    for k from 0 to n - 1:
        for u from 0 to n - 1:
            for v from 0 to n - 1:
                dist[u][v] = min(dist[u][v], dist[u][k] + dist[k][v])
    return dist
```

```java
public int[][] floydWarshall(int[][] dist) {
    int n = dist.length;
    for (int k = 0; k < n; k++) {
        for (int u = 0; u < n; u++) {
            for (int v = 0; v < n; v++) {
                if (dist[u][k] != Integer.MAX_VALUE && dist[k][v] != Integer.MAX_VALUE
                        && dist[u][k] + dist[k][v] < dist[u][v]) {
                    dist[u][v] = dist[u][k] + dist[k][v];
                }
            }
        }
    }
    return dist;
}
```

**Time Complexity:** O(V&sup3;) **Space Complexity:** O(V&sup2;)

### Common Patterns

#### 1. Cycle Detection

**Pseudocode:**

```
For directed graph:
1. Use visited set and recursion_stack set
2. DFS(vertex):
   a. Add to visited and recursion_stack
   b. For each neighbor:
      - If not visited and DFS(neighbor) returns true: return true
      - If neighbor in recursion_stack: return true (back edge = cycle)
   c. Remove from recursion_stack, return false
3. Call DFS for each unvisited vertex
```

#### 2. Connected Components

**Pseudocode:**

```
1. Create visited set and components list
2. For each vertex:
   a. If not visited:
      - Create new component list
      - DFS from vertex, adding each visited node to component
      - Add component to components list
3. Return components list
```

### Edge Cases to Consider

1. Empty graph
2. Single vertex
3. Disconnected components
4. Self-loops
5. Parallel edges
6. Negative weights
7. Cycles
8. Dense vs sparse graphs
9. Directed vs undirected
10. Bipartite properties

### Common Pitfalls

1. Not handling disconnected components
2. Incorrect cycle detection
3. Stack overflow in DFS
4. Not considering edge weights
5. Assuming undirected graph
6. Memory issues with adjacency matrix
7. Not handling self-loops

### Practice Problems by Difficulty

#### Easy

1. Find the Town Judge (LC #997)
2. Find Center of Star Graph (LC #1791)
3. Number of Islands (LC #200)

#### Medium

1. Course Schedule (LC #207)
2. Clone Graph (LC #133)
3. Redundant Connection (LC #684)
4. Network Delay Time (LC #743)

#### Hard

1. Critical Connections in a Network (LC #1192)
2. Word Ladder (LC #127)
3. Bus Routes (LC #815)

### Real-World Applications

1. **Social Networks**: Friend connections
2. **Computer Networks**: Network topology
3. **GPS Navigation**: Road networks
4. **Recommendation Systems**: User-item relationships
5. **Compiler Design**: Control flow analysis
6. **Biology**: Protein interaction networks
7. **Circuit Design**: Electronic circuits

### Advanced Topics

1. **Advanced Graph Algorithms**:
  - A* Search
  - Bellman-Ford
  - Floyd-Warshall
2. **Network Flow**:
  - Ford-Fulkerson
  - Max-Flow Min-Cut
3. **Graph Coloring**:
  - Vertex coloring
  - Edge coloring
4. **Planar Graphs**
5. **Graph Isomorphism**
6. **Spectral Graph Theory**

### FAQ Section

**Q: When should I use adjacency list vs adjacency matrix?** A: Use adjacency list for sparse graphs (E << V²) - it's more space efficient O(V+E). Use adjacency matrix for dense graphs or when you need O(1) edge lookup. Matrix is also better when you frequently check if an edge exists.

**Q: How do I detect a cycle in a graph?** A: For undirected graphs: DFS with parent tracking or Union-Find. For directed graphs: DFS with three colors (white/gray/black) or check if back edge exists. A back edge points to an ancestor in the DFS tree.

**Q: When should I use Dijkstra vs BFS vs Bellman-Ford?** A: BFS: unweighted graphs (all edges = 1). Dijkstra: weighted graphs with non-negative edges. Bellman-Ford: graphs with negative edges (also detects negative cycles). For negative edges, Dijkstra fails!

**Q: What's the difference between topological sort and regular DFS?** A: Topological sort is DFS that adds nodes to result AFTER processing all descendants (post-order). It only works on DAGs (Directed Acyclic Graphs). Regular DFS can work on any graph.

**Q: How do I choose between DFS and BFS for graph traversal?** A: Use BFS for shortest path in unweighted graphs, level-by-level processing, or when solution is likely near the start. Use DFS for path finding, cycle detection, topological sort, or when you need to explore as far as possible before backtracking.

### Interview Tips

1. Clarify graph properties
2. Choose appropriate representation
3. Consider time/space complexity
4. Handle edge cases explicitly
5. Draw examples
6. Consider optimization opportunities
7. Test with small graphs first
8. Discuss trade-offs

---

## 12. Interval Problems and Algorithms

*Advanced Data Structures*

### Introduction

Interval problems involve ranges defined by start and end points. These problems are common in scheduling, resource allocation, and time management applications. Understanding interval manipulation and algorithms is crucial for solving real-world optimization problems.

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (for storing intervals)
- Sorting (most interval algorithms require sorting first)
- Basic comparison operations (start/end point comparisons)

#### Related Topics

- **Builds on**: Arrays, Sorting (sort by start/end time)
- **Often uses**: Heap/Priority Queue (for meeting rooms, merge K sorted)
- **Algorithmic approach**: Greedy (interval scheduling maximization)

### Pattern Recognition Guide

#### When to Use Interval Techniques

**Keywords in problem**: "intervals", "meetings", "schedule", "overlap", "merge", "time range"

**Use Interval techniques when you see**:

- Problems involving ranges [start, end]
- Scheduling or resource allocation
- Finding overlaps or gaps
- Merging time/space ranges
- Calendar or booking systems

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Merge Intervals | "merge overlapping", "combine ranges" | Merge Intervals, Insert Interval |
| Meeting Rooms | "minimum rooms", "conflicting meetings", "can attend all" | Meeting Rooms I & II |
| Interval Scheduling | "maximum non-overlapping", "select most" | Non-overlapping Intervals |
| Sweep Line | "number of overlaps at time t", "max concurrent" | Maximum Population Year |
| Interval Intersection | "common time", "overlap of lists" | Interval List Intersections |
| Insert/Remove | "add interval", "remove range" | Insert Interval, Remove Interval |

#### When NOT to Use

- Point data, not ranges → use Arrays or Hashing
- No time/range aspect to the problem
- Simple 1D array problems → use basic Array techniques

#### Sorting Strategy

- **Sort by start time**: When merging or checking overlaps sequentially
- **Sort by end time**: When maximizing number of non-overlapping intervals (greedy)

### Core Concepts

#### Important Terminologies

- **Interval**: Range defined by start and end points
- **Overlapping**: Intervals that intersect
- **Disjoint**: Non-overlapping intervals
- **Merge**: Combining overlapping intervals
- **Intersection**: Common range between intervals
- **Union**: Combined range of intervals
- **Nested**: One interval completely inside another
- **Adjacent**: Intervals that touch but don't overlap
- **Coverage**: Total range covered by intervals
- **Gap**: Space between non-overlapping intervals

#### Types of Interval Problems

1. **Overlap Detection**: Find if intervals overlap
2. **Merging**: Combine overlapping intervals
3. **Scheduling**: Find maximum non-overlapping intervals
4. **Resource Allocation**: Track simultaneous intervals
5. **Coverage**: Find total covered range

#### Time Complexity Analysis

| Operation | Time Complexity | Space Complexity |
| --- | --- | --- |
| Sort Intervals | O(n log n) | O(1) or O(n) |
| Merge Intervals | O(n) | O(n) |
| Find Overlaps | O(n log n) | O(n) |
| Maximum Non-overlapping | O(n log n) | O(1) |
| Meeting Rooms | O(n log n) | O(n) |
| Insert Interval | O(n) | O(n) |

### Implementation Patterns

#### 1. Basic Interval Operations

**Pseudocode:**

```
Check overlap: max(a.start, b.start) <= min(a.end, b.end)
Get intersection: if overlap, return [max(starts), min(ends)]
Merge two intervals: if overlap, return [min(starts), max(ends)]
```

```java
class Interval {
    int start, end;
    Interval(int start, int end) { this.start = start; this.end = end; }
}

boolean doOverlap(Interval a, Interval b) {
    return Math.max(a.start, b.start) <= Math.min(a.end, b.end);
}

Interval getOverlap(Interval a, Interval b) {
    if (!doOverlap(a, b)) return null;
    return new Interval(Math.max(a.start, b.start), Math.min(a.end, b.end));
}

Interval mergeTwoIntervals(Interval a, Interval b) {
    if (!doOverlap(a, b)) return null;
    return new Interval(Math.min(a.start, b.start), Math.max(a.end, b.end));
}
```

#### 2. Merge Intervals

**Pseudocode:**

```
1. Sort intervals by start time
2. Add first interval to result
3. For each interval:
   a. If current.start <= last_result.end: (overlap)
      - Update last_result.end = max(last_result.end, current.end)
   b. Else: add current to result
4. Return merged result
```

```java
public int[][] merge(int[][] intervals) {
    if (intervals.length <= 1) return intervals;
    Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
    List<int[]> result = new ArrayList<>();
    int[] current = intervals[0];
    result.add(current);
    for (int[] interval : intervals) {
        if (interval[0] <= current[1])
            current[1] = Math.max(current[1], interval[1]);
        else {
            current = interval;
            result.add(current);
        }
    }
    return result.toArray(new int[result.size()][]);
}
```

#### 3. Meeting Rooms

**Pseudocode:**

```
Minimum rooms needed:
1. Sort meetings by start time
2. Create min-heap to track end times of ongoing meetings
3. For each meeting:
   a. If heap not empty AND heap_top <= meeting.start:
      Pop from heap (that room is now free)
   b. Push current meeting's end time to heap
4. Return heap size (number of concurrent meetings at peak)
```

```java
public int minMeetingRooms(int[][] intervals) {
    if (intervals.length == 0) return 0;
    Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
    PriorityQueue<Integer> heap = new PriorityQueue<>();
    heap.offer(intervals[0][1]);
    for (int i = 1; i < intervals.length; i++) {
        if (heap.peek() <= intervals[i][0]) heap.poll();
        heap.offer(intervals[i][1]);
    }
    return heap.size();
}
```

#### 4. Insert Interval

**Pseudocode:**

```
1. Add all intervals that end before newInterval starts (no overlap)
2. Merge overlapping intervals:
   a. While current.start <= newInterval.end:
      - newInterval.start = min(newInterval.start, current.start)
      - newInterval.end = max(newInterval.end, current.end)
3. Add merged newInterval
4. Add all remaining intervals
```

```java
public int[][] insert(int[][] intervals, int[] newInterval) {
    List<int[]> result = new ArrayList<>();
    int i = 0;
    while (i < intervals.length && intervals[i][1] < newInterval[0])
        result.add(intervals[i++]);
    while (i < intervals.length && intervals[i][0] <= newInterval[1]) {
        newInterval[0] = Math.min(newInterval[0], intervals[i][0]);
        newInterval[1] = Math.max(newInterval[1], intervals[i][1]);
        i++;
    }
    result.add(newInterval);
    while (i < intervals.length) result.add(intervals[i++]);
    return result.toArray(new int[result.size()][]);
}
```

#### 5. Non-overlapping Intervals

**Pseudocode:**

```
Minimum removals for non-overlapping:
1. Sort by end time (greedy: keep intervals that end earliest)
2. count = 1, current_end = first interval's end
3. For each interval:
   a. If start >= current_end: (no overlap)
      - Increment count, update current_end
4. Return total - count (intervals to remove)
```

```java
public int eraseOverlapIntervals(int[][] intervals) {
    if (intervals.length == 0) return 0;
    Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
    int count = 1, end = intervals[0][1];
    for (int i = 1; i < intervals.length; i++) {
        if (intervals[i][0] >= end) { count++; end = intervals[i][1]; }
    }
    return intervals.length - count;
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `Arrays.sort(intervals, (a, b) -> a[0] - b[0])` | Sort by start time — the prerequisite step for almost every interval algorithm |
| `Comparator.comparingInt(iv -> iv[0])` | Same sort, as a named comparator |
| `list.add(new int[]{start, end})` | Build up a result list of intervals when the count isn't known upfront |
| `Math.max(a.end, b.end)` / `Math.min(...)` | Compute a merged interval's new end, or an intersection's bounds |

### Common Techniques

#### 1. Sweep Line Algorithm

**Pseudocode:**

```
Find maximum overlap:
1. Create events: (start, +1) and (end, -1) for each interval
2. Sort events by time (process ends before starts at same time)
3. Sweep through events:
   a. current_count += event_value
   b. max_overlap = max(max_overlap, current_count)
4. Return max_overlap
```

```java
public int sweepLine(int[][] intervals) {
    List<int[]> events = new ArrayList<>();
    for (int[] interval : intervals) {
        events.add(new int[]{interval[0], 1});  // start
        events.add(new int[]{interval[1], -1}); // end
    }
    events.sort((a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
    int current = 0, maxOverlap = 0;
    for (int[] event : events) {
        current += event[1];
        maxOverlap = Math.max(maxOverlap, current);
    }
    return maxOverlap;
}
```

#### 2. Interval Tree

**Pseudocode:**

```
BST where each node stores an interval:
- Node: interval, max_end (max end point in subtree), left, right
- Insert: BST insert by start time, update max_end going back up
- Search for overlap: 
  If left exists AND left.max_end >= query.start: search left
  Else: search right
```

```java
class IntervalNode {
    int[] interval;
    int maxEnd;
    IntervalNode left, right;
    IntervalNode(int[] interval) { this.interval = interval; this.maxEnd = interval[1]; }
}
IntervalNode insertIntervalTree(IntervalNode root, int[] interval) {
    if (root == null) return new IntervalNode(interval);
    if (interval[0] < root.interval[0]) root.left = insertIntervalTree(root.left, interval);
    else root.right = insertIntervalTree(root.right, interval);
    root.maxEnd = Math.max(root.maxEnd, interval[1]);
    return root;
}
```

### Edge Cases to Consider

1. Empty interval list
2. Single interval
3. All intervals same
4. No overlap
5. Complete overlap
6. Nested intervals
7. Adjacent intervals
8. Negative time values
9. Large time values
10. Duplicate intervals

### Common Pitfalls

1. Not sorting intervals
2. Incorrect overlap check
3. Not handling empty input
4. Modifying input array
5. Integer overflow
6. Wrong sorting criteria
7. Memory inefficiency
8. Not considering duplicates

### Practice Problems by Difficulty

#### Easy

1. Meeting Rooms (LC #252)
2. Interval List Intersections (LC #986)
3. Teemo Attacking (LC #495)

#### Medium

1. Merge Intervals (LC #56)
2. Insert Interval (LC #57)
3. Meeting Rooms II (LC #253)
4. Non-overlapping Intervals (LC #435)

#### Hard

1. Employee Free Time (LC #759)
2. Minimum Number of Arrows to Burst Balloons (LC #452)
3. Data Stream as Disjoint Intervals (LC #352)

### Real-World Applications

1. **Calendar Systems**:
  - Meeting scheduling
  - Resource booking
2. **Resource Management**:
  - CPU scheduling
  - Memory allocation
3. **Network Management**:
  - Bandwidth allocation
  - Traffic scheduling
4. **Project Planning**:
  - Task scheduling
  - Timeline management
5. **Database Systems**:
  - Transaction scheduling
  - Lock management
6. **Transportation**:
  - Flight scheduling
  - Vehicle routing

### Advanced Topics

1. **Interval Trees**:
  - Construction
  - Query optimization
2. **Segment Trees**:
  - Range queries
  - Lazy propagation
3. **Line Sweep Algorithms**:
  - Event processing
  - Geometric applications
4. **Dynamic Intervals**:
  - Online algorithms
  - Real-time updates

### FAQ Section

**Q: Should I sort intervals by start time or end time?** A: It depends on the problem. Sort by start time for merging intervals. Sort by end time for activity selection (maximum non-overlapping intervals). When in doubt, try both approaches.

**Q: How do I check if two intervals overlap?** A: Two intervals [a,b] and [c,d] overlap if `max(a,c) <= min(b,d)`. Equivalently, they DON'T overlap if one ends before the other starts: `b < c` or `d < a`. Negate this condition.

**Q: What's the sweep line technique?** A: Convert intervals to events (start = +1, end = -1), sort by time, and sweep through maintaining a running count. Useful for finding maximum overlap, number of concurrent events, or interval coverage.

**Q: How do I merge overlapping intervals?** A: Sort by start time. Iterate through: if current interval overlaps with previous (current.start <= prev.end), merge them (update end to max of both ends). Otherwise, add current to result.

**Q: How do I find minimum meeting rooms needed?** A: Use sweep line: create start (+1) and end (-1) events, sort by time (process ends before starts at same time), track max concurrent meetings. Or use min-heap of end times: for each meeting, pop if earliest end ≤ current start, then push current end.

### Interview Tips

1. Clarify interval representation
2. Consider sorting strategy
3. Handle edge cases explicitly
4. Draw timeline diagrams
5. Consider optimization opportunities
6. Test with small examples
7. Analyze time/space complexity
8. Consider follow-up questions
9. Discuss trade-offs
10. Think about scalability

---

## 13. Sorting Algorithms

*Algorithmic Techniques*

### Introduction

Sorting is the process of arranging elements in a specific order, typically in ascending or descending order. Understanding sorting algorithms is crucial as they form the basis for many other algorithms and are frequently used in real-world applications.

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (in-place sorting, array manipulation)
- Basic comparison operations
- Recursion (for divide-and-conquer algorithms like merge sort, quick sort)

#### Related Topics

- **Builds on**: Arrays, Recursion (divide and conquer)
- **Used by**: Heap/Priority Queue (heap sort), Intervals, Greedy
- **Enables**: Binary Search, Two Pointers technique

### Pattern Recognition Guide

#### When to Use Sorting

**Keywords in problem**: "sorted order", "arrange", "organize", "k-th largest/smallest", "merge"

**Use Sorting when you see**:

- Need to process elements in order
- Finding k-th element problems
- Merge-related problems
- Interval problems (sort by start/end)
- Problems simplified by ordering

#### Problem Indicators

| Pattern | Keywords/Clues | Algorithm Choice |
| --- | --- | --- |
| General sorting | "sort array", "arrange in order" | Quick Sort (avg), Merge Sort (stable) |
| K-th element | "k-th largest", "k-th smallest" | Quick Select O(n), or Heap O(n log k) |
| Nearly sorted | "k positions away", "almost sorted" | Insertion Sort O(nk) |
| Limited range | "values 0 to k", "age/grade sorting" | Counting Sort O(n+k) |
| Stability needed | "preserve original order for ties" | Merge Sort, Counting Sort |
| Custom ordering | "sort by multiple keys", "special order" | Custom comparator |

#### Common Sorting Applications

| Problem Type | Why Sort? | Example |
| --- | --- | --- |
| Two Pointers | Enables O(n) two-pointer technique | Two Sum II (sorted) |
| Intervals | Process in order by start/end | Merge Intervals |
| Greedy | Sort to make greedy choices | Activity Selection |
| Binary Search | Enables O(log n) search | Search in Sorted Array |

#### When NOT to Use

- Already sorted or order doesn't matter
- Need to maintain insertion order → preserve original
- Hash-based solution is O(n) vs sort O(n log n)
- Streaming data that can't be fully loaded

### Core Concepts

#### Important Terminologies

- **In-place Sorting**: Algorithm uses O(1) extra space
- **Stable Sorting**: Preserves relative order of equal elements
- **Comparison Sort**: Uses element comparisons to sort
- **Non-comparison Sort**: Uses element properties to sort
- **Adaptive Sort**: Performance improves with presorted data
- **Internal Sort**: All data fits in main memory
- **External Sort**: Data needs to be retrieved from external storage
- **Natural Sort**: Exploits existing order in the data
- **Hybrid Sort**: Combines multiple sorting algorithms

#### Time and Space Complexity Analysis

| Algorithm | Best | Average | Worst | Space | Stable | In-place |
| --- | --- | --- | --- | --- | --- | --- |
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) | Yes | Yes |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) | No | Yes |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) | Yes | Yes |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) | Yes | No |
| Quick Sort | O(n log n) | O(n log n) | O(n²) | O(log n) | No | Yes |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) | O(1) | No | Yes |
| Counting Sort | O(n + k) | O(n + k) | O(n + k) | O(k) | Yes | No |
| Radix Sort | O(d(n + k)) | O(d(n + k)) | O(d(n + k)) | O(n + k) | Yes | No |
| Shell Sort | O(n log n) | O(n^1.3) | O(n²) | O(1) | No | Yes |
| Tim Sort | O(n) | O(n log n) | O(n log n) | O(n) | Yes | No |

Where:

- n = number of elements
- k = range of elements
- d = number of digits

### Implementation

#### 1. Quick Sort

**Pseudocode:**

```
1. If low >= high, return (base case)
2. Partition: choose pivot (e.g., last element)
   a. i = low - 1
   b. For j from low to high-1:
      If arr[j] <= pivot: i++, swap arr[i] and arr[j]
   c. Swap arr[i+1] and pivot
   d. Return i+1 (pivot's final position)
3. Recursively sort left of pivot, then right of pivot
```

```java
public void quickSort(int[] arr, int low, int high) {
    if (low < high) {
        int pi = partition(arr, low, high);
        quickSort(arr, low, pi - 1);
        quickSort(arr, pi + 1, high);
    }
}
private int partition(int[] arr, int low, int high) {
    int pivot = arr[high], i = low - 1;
    for (int j = low; j < high; j++) {
        if (arr[j] <= pivot) { i++; int t = arr[i]; arr[i] = arr[j]; arr[j] = t; }
    }
    int t = arr[i+1]; arr[i+1] = arr[high]; arr[high] = t;
    return i + 1;
}
```

#### 2. Merge Sort

**Pseudocode:**

```
1. If array length <= 1, return array
2. Split into left and right halves
3. Recursively sort each half
4. Merge sorted halves:
   a. Compare front elements of both halves
   b. Take smaller element, add to result
   c. Repeat until one half empty
   d. Append remaining elements
```

```java
public void mergeSort(int[] arr, int left, int right) {
    if (left < right) {
        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }
}
private void merge(int[] arr, int left, int mid, int right) {
    int[] temp = new int[right - left + 1];
    int i = left, j = mid + 1, k = 0;
    while (i <= mid && j <= right)
        temp[k++] = arr[i] <= arr[j] ? arr[i++] : arr[j++];
    while (i <= mid) temp[k++] = arr[i++];
    while (j <= right) temp[k++] = arr[j++];
    System.arraycopy(temp, 0, arr, left, temp.length);
}
```

#### 3. Heap Sort

**Pseudocode:**

```
1. Build max-heap: for i from n/2-1 down to 0, heapify(n, i)
2. Extract elements: for i from n-1 down to 1:
   a. Swap arr[0] with arr[i] (move max to end)
   b. Heapify(i, 0) on reduced heap
Heapify: ensure parent >= children, recursively fix violations
```

```java
public void heapSort(int[] arr) {
    int n = arr.length;
    for (int i = n / 2 - 1; i >= 0; i--) heapify(arr, n, i);
    for (int i = n - 1; i > 0; i--) {
        int temp = arr[0]; arr[0] = arr[i]; arr[i] = temp;
        heapify(arr, i, 0);
    }
}
private void heapify(int[] arr, int n, int i) {
    int largest = i, left = 2 * i + 1, right = 2 * i + 2;
    if (left < n && arr[left] > arr[largest]) largest = left;
    if (right < n && arr[right] > arr[largest]) largest = right;
    if (largest != i) {
        int temp = arr[i]; arr[i] = arr[largest]; arr[largest] = temp;
        heapify(arr, n, largest);
    }
}
```

#### 4. Counting Sort

**Pseudocode:**

```
1. Find min and max values, calculate range
2. Create count array of size range
3. Count occurrences: count[num - min]++
4. Build cumulative count: count[i] += count[i-1]
5. Build output: for each element from end to start:
   a. Place in output at position count[num - min] - 1
   b. Decrement count
(Stable sort, O(n + k) where k is range)
```

```java
public int[] countingSort(int[] arr) {
    if (arr.length == 0) return arr;
    int maxVal = Arrays.stream(arr).max().getAsInt();
    int minVal = Arrays.stream(arr).min().getAsInt();
    int range = maxVal - minVal + 1;
    int[] count = new int[range], output = new int[arr.length];
    for (int num : arr) count[num - minVal]++;
    for (int i = 1; i < range; i++) count[i] += count[i - 1];
    for (int i = arr.length - 1; i >= 0; i--) {
        output[count[arr[i] - minVal] - 1] = arr[i];
        count[arr[i] - minVal]--;
    }
    return output;
}
```

#### 5. Selection Sort

Repeatedly finds the minimum element from the unsorted portion of the array and places it at the beginning, growing the sorted prefix by one element each pass.

**Time Complexity:** O(n&sup2;) **Space Complexity:** O(1) — in-place

#### 6. Insertion Sort

Iterates through the array, comparing each element with the previous ones and inserting it at its correct position within the already-sorted prefix.

**Time Complexity:** O(n&sup2;) worst case, O(n) best case (already sorted) **Space Complexity:** O(1) — in-place

#### 7. Radix Sort

A non-comparison sort that processes digits from least significant to most significant, using a stable sort (typically Counting Sort) as a subroutine for each digit position.

**Time Complexity:** O(d × (n + k)), where d = number of digits, k = digit range (usually 10) **Space Complexity:** O(n + k)

### Common Java Methods

| Method | What it does |
| --- | --- |
| `Arrays.sort(arr)` | Sorts a primitive array ascending in place (dual-pivot Quicksort) |
| `Arrays.sort(objArr)` | Sorts an object array using a stable Merge/TimSort — needed whenever tie-order matters |
| `Arrays.sort(arr, from, to)` | Sorts only a sub-range in place |
| `Collections.sort(list, comparator)` | Sorts a `List` using a custom comparator |
| `Comparator.comparingInt(x -> x.val)` | Builds a comparator from a key extractor; chain with `.reversed()` or `.thenComparing()` |

In practice almost nobody hand-writes these algorithms outside of interviews — `Arrays.sort()`/`Collections.sort()` cover essentially every real use case.

### Common Techniques

#### 1. Three-Way Partitioning (Dutch National Flag)

**Pseudocode:**

```
Sort array with values 0, 1, 2:
1. Initialize low = 0, mid = 0, high = n-1
2. While mid <= high:
   a. If nums[mid] == 0: swap(low, mid), low++, mid++
   b. If nums[mid] == 1: mid++
   c. If nums[mid] == 2: swap(mid, high), high--
(Partitions into: [0s | 1s | 2s])
```

```java
public void sortColors(int[] nums) {
    int low = 0, mid = 0, high = nums.length - 1;
    while (mid <= high) {
        if (nums[mid] == 0) { swap(nums, low++, mid++); }
        else if (nums[mid] == 1) { mid++; }
        else { swap(nums, mid, high--); }
    }
}
private void swap(int[] nums, int i, int j) { int t = nums[i]; nums[i] = nums[j]; nums[j] = t; }
```

#### 2. Custom Comparator

**Pseudocode:**

```
Sort with custom ordering:
1. Define comparison function: compare(a, b) returns negative/zero/positive
2. Or define key function: key(x) returns value to sort by
3. For multi-key sort: return tuple (primary_key, secondary_key, ...)
Example: sort strings by length, then alphabetically
key = lambda x: (len(x), x)
```

```java
// Example: Sort strings by length then lexicographically
String[] strings = {"banana", "apple", "cherry"};
Arrays.sort(strings, (a, b) -> {
    if (a.length() != b.length()) return a.length() - b.length();
    return a.compareTo(b);
});
```

#### 3. Counting Inversions using Merge Sort

An inversion pair is (i, j) with i < j and A[i] > A[j]. Count all such pairs.

**Brute Force:** Compare every pair of elements directly.

**Time Complexity:** O(n&sup2;) **Space Complexity:** O(1)

**Optimized:** Modify merge sort so that during the merge step, whenever an element from the right half is placed before remaining elements of the left half, all of those remaining left-half elements form inversions with it — add their count directly instead of comparing pairwise.

```java
public long countInversions(int[] A) {
    int[] temp = new int[A.length];
    return mergeSortCount(A, temp, 0, A.length - 1);
}
private long mergeSortCount(int[] arr, int[] temp, int left, int right) {
    long invCount = 0;
    if (right > left) {
        int mid = (left + right) / 2;
        invCount += mergeSortCount(arr, temp, left, mid);
        invCount += mergeSortCount(arr, temp, mid + 1, right);
        invCount += merge(arr, temp, left, mid + 1, right);
    }
    return invCount;
}
private long merge(int[] arr, int[] temp, int left, int mid, int right) {
    int i = left, j = mid, k = left;
    long invCount = 0;
    while (i <= mid - 1 && j <= right) {
        if (arr[i] <= arr[j]) {
            temp[k++] = arr[i++];
        } else {
            temp[k++] = arr[j++];
            invCount += (mid - i);
        }
    }
    while (i <= mid - 1) temp[k++] = arr[i++];
    while (j <= right) temp[k++] = arr[j++];
    for (i = left; i <= right; i++) arr[i] = temp[i];
    return invCount;
}
```

**Time Complexity:** O(n log n) **Space Complexity:** O(n)

### Edge Cases to Consider

1. Empty array
2. Single element array
3. Array with all identical elements
4. Array already sorted
5. Array sorted in reverse
6. Array with negative numbers
7. Array with floating point numbers
8. Very large arrays
9. Arrays with duplicates
10. Arrays with special characters

### Common Pitfalls

1. Not handling empty or single-element arrays
2. Incorrect pivot selection in QuickSort
3. Stack overflow in recursive implementations
4. Not considering stability requirements
5. Inefficient handling of duplicates
6. Memory leaks in implementations
7. Incorrect boundary conditions

### Practice Problems by Difficulty

#### Easy

1. Sort Array By Parity (LC #905)
2. Height Checker (LC #1051)
3. Sort Array by Increasing Frequency (LC #1636)

#### Medium

1. Sort Colors (LC #75)
2. Sort Characters By Frequency (LC #451)
3. Custom Sort String (LC #791)
4. Sort the Matrix Diagonally (LC #1329)

#### Hard

1. First Missing Positive (LC #41)
2. Maximum Gap (LC #164)
3. Count of Smaller Numbers After Self (LC #315)

### Real-World Applications

1. **Database Systems**: Indexing and query optimization
2. **File Systems**: File organization
3. **Operating Systems**: Process scheduling
4. **Graphics**: Rendering order
5. **Text Processing**: Dictionary ordering
6. **Network Routing**: Packet scheduling
7. **Computational Biology**: Genome sequencing
8. **Everyday Ordering**: Dictionaries and phone books sort entries alphabetically for fast lookup
9. **E-commerce**: Product listings sorted by price, popularity, or rating
10. **Live Systems**: Quick Sort updates real-time leaderboards; Merge Sort's external-sort variant loads huge datasets in databases

### Advanced Topics

1. **External Sorting**:
  - Multi-way merge
  - Replacement selection
2. **Parallel Sorting**:
  - Parallel merge sort
  - Bitonic sort
3. **Specialized Sorting**:
  - Network sorting
  - Pancake sorting
4. **String Sorting**:
  - Radix sort variations
  - Suffix arrays
5. **Online Sorting**:
  - Insertion streams
  - Priority queues

### FAQ Section

**Q: Which sorting algorithm should I use?** A: Quick Sort for general purpose (fast average case). Merge Sort when stability is needed or for linked lists. Heap Sort for guaranteed O(n log n) with O(1) space. Counting/Radix Sort for integers in known range. In practice, use built-in sort (Timsort).

**Q: What does "stable" sorting mean and when does it matter?** A: Stable sort preserves the relative order of equal elements. It matters when you sort by multiple keys (sort by name, then by age - stable sort keeps name order for same ages) or when original order has meaning.

**Q: When is O(n²) sorting acceptable?** A: For small arrays (n < 50), insertion sort is often faster than O(n log n) algorithms due to lower overhead. It's also good when array is nearly sorted. That's why Timsort uses insertion sort for small runs.

**Q: How do I sort custom objects?** A: Define a comparison function or key function. In Python: `sorted(arr, key=lambda x: x.attr)`. In Java: implement Comparable or pass Comparator. Sort by tuple for multiple criteria: `key=lambda x: (x.age, x.name)`.

**Q: What's the lower bound for comparison-based sorting?** A: Ω(n log n). You can't do better with comparisons alone. Non-comparison sorts (counting, radix, bucket) can achieve O(n) for restricted inputs (integers in range, uniform distribution).

### Interview Tips

1. Clarify input constraints
2. Consider stability requirements
3. Analyze space complexity needs
4. Choose appropriate algorithm
5. Handle edge cases explicitly
6. Consider optimization opportunities
7. Test with small examples
8. Discuss trade-offs between algorithms

---

## 14. Binary Search

*Algorithmic Techniques*

### Introduction

Binary Search is a divide-and-conquer algorithm that finds the position of a target value within a **sorted** (or monotonic) sequence in O(log n) time. At each step it eliminates half of the remaining search space by comparing the target with the middle element. Beyond searching sorted arrays, the same idea powers a broader pattern called **"binary search on the answer"**, used to solve optimization problems whose feasibility function is monotonic.

#### Intuition: Linear vs. Binary Search

Every search problem defines two things: the **Target** (what you're looking for) and the **Search Space** (where you look for it). **Linear Search** checks each element one by one — O(n) time, O(1) space — and works on any data, sorted or not. **Binary Search** only works on sorted (or monotonic) data, but exploits that order to reject half the search space at every step, dropping to O(log n).

A useful analogy: looking up a word in a dictionary. Opening it at random and landing past your word means it must be earlier — you discard the entire right half without reading it. Repeating this a few times narrows millions of entries down to one in a handful of steps, which is exactly how binary search behaves on a sorted array.

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (indexing, bounds)
- Sorting (binary search requires sorted or monotonic input)
- Basic understanding of loop invariants and O(log n) complexity
- Recursion (optional — for the recursive formulation)

#### Related Topics

- **Builds on**: Arrays, Sorting
- **Used by**: Dynamic Programming (LIS with BS, DP + BS), Greedy (parametric search), Matrix (search in sorted matrix), Intervals
- **Enables**: O(log n) lookups, search-on-answer, rotated-array queries

### Pattern Recognition Guide

#### When to Use Binary Search

**Keywords in problem**: "sorted array", "find / search", "O(log n)", "monotonic", "minimum / maximum value such that…", "smallest / largest that satisfies", "first / last occurrence", "peak", "rotated sorted array", "find in matrix sorted row & column"

**Use Binary Search when you see**:

- Input is sorted (or can be sorted cheaply) and you need a fast lookup
- The answer lies in a numeric range and the predicate `canDo(x)` is **monotonic** (if `canDo(x)` is true, then `canDo(x+1)` is also true — or vice versa)
- "Minimize the maximum" / "Maximize the minimum" style optimization problems
- Need to find boundary: first element ≥ target, last element ≤ target, insertion point
- Rotated sorted array, bitonic array, or a "peak" element
- Problem has O(n) brute force but constraints demand O(n log n) or O(log n)

#### Problem Indicators

| Pattern | Keywords/Clues | Template |
| --- | --- | --- |
| Exact match in sorted array | "search", "find index of target" | Standard BS |
| First true / last true | "first occurrence", "leftmost", "lower bound" | `lower_bound` template |
| Last true / upper bound | "last occurrence", "rightmost", "insertion point" | `upper_bound` template |
| Rotated sorted array | "rotated", "pivot" | Modified BS (compare with ends) |
| Peak element | "peak", "local maximum", "mountain array" | BS on slope direction |
| Search on answer | "minimum capacity", "smallest days", "split array" | BS on value range + feasibility check |
| 2D sorted matrix | "each row sorted", "staircase" | BS on flattened index / staircase from corner |
| Square root / Nth root | "integer sqrt", "kth root" | BS on answer range |

#### When NOT to Use

- Input is unsorted and sorting costs more than solving the problem (often hashing is O(n))
- Data is dynamic with frequent inserts/deletes → use a balanced BST / heap / skip list instead
- The predicate is **not monotonic** — binary search will silently give a wrong answer
- Very small arrays (n ≤ 20); linear scan has less overhead
- You need all occurrences, not just a boundary → scan after finding one boundary

### Core Concepts

#### Important Terminologies

- **Search Space**: The inclusive range `[lo, hi]` still being considered
- **Invariant**: A property that must stay true across iterations (e.g., "target, if it exists, is in `[lo, hi]`")
- **Midpoint**: `mid = lo + (hi - lo) / 2` — avoids integer overflow vs `(lo + hi) / 2`
- **Lower Bound**: Smallest index `i` such that `arr[i] >= target`
- **Upper Bound**: Smallest index `i` such that `arr[i] > target`
- **Monotonic Predicate**: A function `f(x)` that transitions from false to true (or true to false) exactly once across the search space
- **Binary Search on Answer (Parametric Search)**: Binary search over the *value range* of a possible answer, using a feasibility check
- **Rotated Sorted Array**: A sorted array rotated at an unknown pivot (e.g., `[4,5,6,7,0,1,2]`)

#### Time and Space Complexity Analysis

| Operation | Time | Space (Iterative) | Space (Recursive) |
| --- | --- | --- | --- |
| Search in sorted array | O(log n) | O(1) | O(log n) stack |
| Lower / upper bound | O(log n) | O(1) | O(log n) |
| Rotated array search | O(log n) | O(1) | O(log n) |
| Search in m×n sorted matrix (each row sorted, first of row > last of previous) | O(log(m·n)) | O(1) | — |
| Search in m×n row-&-column sorted matrix (staircase) | O(m + n) | O(1) | — |
| Binary search on answer | O(log(range) · f(n)) where f(n) is feasibility cost | O(1) | — |

### Implementation

#### 1. Standard Binary Search (Exact Match)

**Pseudocode:**

```
1. lo = 0, hi = n - 1
2. While lo <= hi:
   a. mid = lo + (hi - lo) / 2
   b. If arr[mid] == target: return mid
   c. If arr[mid] <  target: lo = mid + 1
   d. Else:                  hi = mid - 1
3. Return -1 (not found)
```

```java
public int binarySearch(int[] arr, int target) {
    int lo = 0, hi = arr.length - 1;
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        if (arr[mid] == target) return mid;
        else if (arr[mid] < target) lo = mid + 1;
        else hi = mid - 1;
    }
    return -1;
}
```

**Worked Example:** arr = [3, 6, 9, 10, 12, 14, 20, 23, 25, 27]. Searching for k = 12 narrows to index 4. Searching for k = 5 exhausts the search space (lo > hi) and returns -1.

#### 2. Lower Bound (First Index with `arr[i] >= target`)

**Pseudocode:**

```
1. lo = 0, hi = n   (note: hi = n, half-open interval)
2. While lo < hi:
   a. mid = lo + (hi - lo) / 2
   b. If arr[mid] < target: lo = mid + 1
   c. Else:                 hi = mid
3. Return lo   (insertion point; may equal n if target > all)
```

```java
public int lowerBound(int[] arr, int target) {
    int lo = 0, hi = arr.length;
    while (lo < hi) {
        int mid = lo + (hi - lo) / 2;
        if (arr[mid] < target) lo = mid + 1;
        else hi = mid;
    }
    return lo;
}
```

#### 3. Upper Bound (First Index with `arr[i] > target`)

**Pseudocode:**

```
Same as lower_bound, but use arr[mid] <= target on the left branch.
Count of target in sorted array = upper_bound(t) - lower_bound(t).
```

```java
public int upperBound(int[] arr, int target) {
    int lo = 0, hi = arr.length;
    while (lo < hi) {
        int mid = lo + (hi - lo) / 2;
        if (arr[mid] <= target) lo = mid + 1;
        else hi = mid;
    }
    return lo;
}
```

#### 4. Search in Rotated Sorted Array (No Duplicates)

**Pseudocode:**

```
1. lo = 0, hi = n - 1
2. While lo <= hi:
   a. mid = lo + (hi - lo) / 2
   b. If arr[mid] == target: return mid
   c. Decide which half is sorted by comparing arr[lo] and arr[mid]:
      - If arr[lo] <= arr[mid]:           # left half is sorted
          if arr[lo] <= target < arr[mid]: hi = mid - 1
          else:                             lo = mid + 1
      - Else:                               # right half is sorted
          if arr[mid] < target <= arr[hi]: lo = mid + 1
          else:                             hi = mid - 1
3. Return -1
```

```java
public int searchRotated(int[] arr, int target) {
    int lo = 0, hi = arr.length - 1;
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        if (arr[mid] == target) return mid;
        if (arr[lo] <= arr[mid]) {
            if (arr[lo] <= target && target < arr[mid]) hi = mid - 1;
            else lo = mid + 1;
        } else {
            if (arr[mid] < target && target <= arr[hi]) lo = mid + 1;
            else hi = mid - 1;
        }
    }
    return -1;
}
```

#### 5. Find Peak Element

**Pseudocode:**

```
Array where arr[i] != arr[i+1]; -inf on both outer sides.
1. lo = 0, hi = n - 1
2. While lo < hi:
   a. mid = lo + (hi - lo) / 2
   b. If arr[mid] > arr[mid + 1]: hi = mid       # peak on left (inclusive)
      Else:                       lo = mid + 1   # peak on right
3. Return lo
```

```java
public int findPeak(int[] arr) {
    int lo = 0, hi = arr.length - 1;
    while (lo < hi) {
        int mid = lo + (hi - lo) / 2;
        if (arr[mid] > arr[mid + 1]) hi = mid;
        else lo = mid + 1;
    }
    return lo;
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `Arrays.binarySearch(arr, key)` | Built-in exact-match search; returns the index if found, or `-(insertion point) - 1` if not — only correct on already-sorted input |
| `Collections.binarySearch(list, key)` | Same idea for a sorted `List` |
| `Arrays.binarySearch(arr, from, to, key)` | Search only within a sub-range |

Custom lower/upper-bound and search-on-answer logic (this topic's main content) has no built-in equivalent — `Arrays.binarySearch` only finds one exact match, so hand-rolled loops are still needed for boundaries and monotonic-predicate problems.

### Common Techniques

#### 1. Binary Search on the Answer (Parametric Search)

**Pseudocode:**

```
Use when:
  - Answer is a number in [lo_val, hi_val]
  - feasible(x) is monotonic (e.g., false ... false true ... true)
  - You want the smallest / largest x for which feasible(x) is true

1. lo = lo_val, hi = hi_val
2. While lo < hi:
   a. mid = lo + (hi - lo) / 2
   b. If feasible(mid): hi = mid       # try to tighten toward smaller
      Else:             lo = mid + 1
3. Return lo

(For "largest x such that feasible(x)": mirror the comparisons.)
```

**Example: Koko Eating Bananas (LC #875)** — find the smallest eating speed `k` so Koko finishes in ≤ `h` hours.

```java
public int minEatingSpeed(int[] piles, int h) {
    int lo = 1, hi = 0;
    for (int p : piles) hi = Math.max(hi, p);
    while (lo < hi) {
        int mid = lo + (hi - lo) / 2;
        long hours = 0;
        for (int p : piles) hours += (p + mid - 1) / mid;
        if (hours <= h) hi = mid;
        else lo = mid + 1;
    }
    return lo;
}
```

**Example: Aggressive Cows** (classic BS on answer, mirrored direction) — given stall positions and N cows, place them to **maximize the minimum distance** between any two cows. This mirrors Koko's template: instead of shrinking toward the smallest feasible value, it grows toward the largest feasible value.

Binary search over the candidate distance, from 0 to (max stall − min stall). For each candidate distance, greedily place cows as far apart as possible and check whether all N cows fit; if feasible, try a larger distance, otherwise try a smaller one.

```java
public int maxMinDistance(int[] stalls, int cows) {
    Arrays.sort(stalls);
    int lo = 0, hi = stalls[stalls.length - 1] - stalls[0];
    int result = 0;
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        if (canPlaceCows(stalls, cows, mid)) {
            result = mid;
            lo = mid + 1;
        } else {
            hi = mid - 1;
        }
    }
    return result;
}

private boolean canPlaceCows(int[] stalls, int cows, int minDistance) {
    int count = 1;
    int prevPos = stalls[0];
    for (int i = 1; i < stalls.length; i++) {
        if (stalls[i] - prevPos >= minDistance) {
            count++;
            prevPos = stalls[i];
        }
        if (count == cows) return true;
    }
    return false;
}
```

**Time Complexity:** O(N log(maxDistance)) **Space Complexity:** O(1)

#### 2. Integer Square Root

**Pseudocode:**

```
Find largest x such that x*x <= n.
1. lo = 0, hi = n
2. While lo < hi:
   a. mid = lo + (hi - lo + 1) / 2   # upper mid to avoid infinite loop
   b. If mid*mid <= n: lo = mid
      Else:            hi = mid - 1
3. Return lo
```

```java
public int intSqrt(int n) {
    if (n < 2) return n;
    long lo = 0, hi = n;
    while (lo < hi) {
        long mid = lo + (hi - lo + 1) / 2;
        if (mid * mid <= n) lo = mid;
        else hi = mid - 1;
    }
    return (int) lo;
}
```

#### 3. Search in a 2D Sorted Matrix (Each Row Sorted, First-of-Row > Last-of-Previous)

**Pseudocode:**

```
Treat the m x n matrix as a flattened sorted array of length m*n.
Index i maps to (i / n, i % n).
Run standard binary search on [0, m*n - 1].
```

```java
public boolean searchMatrix(int[][] matrix, int target) {
    int m = matrix.length, n = matrix[0].length;
    int lo = 0, hi = m * n - 1;
    while (lo <= hi) {
        int mid = lo + (hi - lo) / 2;
        int val = matrix[mid / n][mid % n];
        if (val == target) return true;
        else if (val < target) lo = mid + 1;
        else hi = mid - 1;
    }
    return false;
}
```

### Edge Cases to Consider

1. Empty array → return `-1` / `0` / `false` immediately
2. Single-element array (check both equal and not-equal paths)
3. Target smaller than all elements (lower_bound returns `0`)
4. Target larger than all elements (lower_bound returns `n`)
5. Target equal to first or last element
6. Array with duplicates — do you want *any*, *first*, or *last* index?
7. Rotated array where rotation = 0 (fully sorted) or rotation = n (same as sorted)
8. Rotated array with duplicates → worst case O(n)
9. Negative numbers and zero in the search range
10. For "binary search on answer": ensure the predicate is actually monotonic
11. For integer square root / integer division: watch out for overflow in `mid * mid`
12. Floating-point binary search: use iteration count (e.g., 100 iters) or epsilon, not `lo < hi`

### Common Pitfalls

1. **Using `(lo + hi) / 2`**: can overflow for large `lo`, `hi`. Use `lo + (hi - lo) / 2`.
2. **Infinite loop from wrong mid rounding**: when you use `lo = mid` (instead of `mid + 1`), you must use the upper mid `lo + (hi - lo + 1) / 2` — otherwise `lo == hi - 1` loops forever.
3. **Inconsistent interval convention**: mixing inclusive `[lo, hi]` and half-open `[lo, hi)`. Pick one and keep the invariant consistent.
4. **Wrong loop condition**: `lo <= hi` vs `lo < hi` must match your interval convention and update rule.
5. **Off-by-one after the loop**: returning `lo` vs `lo - 1` for lower-bound-style searches.
6. **Non-monotonic predicate** in binary search on answer → silently incorrect results. Always prove or spot-check monotonicity.
7. **Forgetting unsorted input**: binary search requires the data to be sorted (or monotonic) on the axis you search.
8. **Rotated array with equal endpoints** (`arr[lo] == arr[mid] == arr[hi]`): cannot decide the sorted half — shrink with `lo++`, `hi--`, giving O(n) worst case.
9. **Using recursion on very large ranges**: O(log n) stack is fine, but iterative is usually cleaner and stack-safe.
10. **Assuming `bisect_left` == "first occurrence"**: it returns the insertion point; verify `arr[idx] == target` afterward.

### Practice Problems by Difficulty

#### Easy

1. Binary Search (LC #704)
2. First Bad Version (LC #278)
3. Sqrt(x) (LC #69)
4. Search Insert Position (LC #35)
5. Valid Perfect Square (LC #367)
6. Guess Number Higher or Lower (LC #374)

#### Medium

1. Search in Rotated Sorted Array (LC #33)
2. Find First and Last Position of Element in Sorted Array (LC #34)
3. Find Peak Element (LC #162)
4. Find Minimum in Rotated Sorted Array (LC #153)
5. Search a 2D Matrix (LC #74)
6. Koko Eating Bananas (LC #875)
7. Capacity To Ship Packages Within D Days (LC #1011)
8. Time Based Key-Value Store (LC #981)
9. Find the Duplicate Number (LC #287)
10. Successful Pairs of Spells and Potions (LC #2300)

#### Hard

1. Median of Two Sorted Arrays (LC #4)
2. Split Array Largest Sum (LC #410)
3. Find in Mountain Array (LC #1095)
4. Search in Rotated Sorted Array II (LC #81) (with duplicates)
5. Kth Smallest Element in a Sorted Matrix (LC #378)
6. Aggressive Cows (classic BS on answer)
7. Minimize Max Distance to Gas Station (LC #774)

### Real-World Applications

1. **Database indexes**: B-tree / B+ tree search uses binary search at each node
2. **Version control**: `git bisect` uses binary search over commit history to locate a bug
3. **Autocomplete / dictionaries**: locate prefix boundaries with lower/upper bound
4. **Scheduling & capacity planning**: binary search on a feasible parameter (workers, machines, rate limits)
5. **Numerical methods**: bisection method for root finding on continuous monotonic functions
6. **Memory allocators**: buddy systems and best-fit lookups
7. **Networking**: longest-prefix-match in routing tables
8. **Game AI / timing**: finding earliest / latest safe frame for an action

### Advanced Topics

1. **Ternary search**: for unimodal (strictly increasing then decreasing) functions
2. **Exponential (galloping) search**: useful when size is unknown or unbounded — grow `hi` exponentially, then binary search
3. **Fractional cascading**: speeds up repeated searches across multiple sorted lists
4. **Binary search on floating-point answers**: use fixed iteration counts (~60–100) for numeric stability
5. **Binary indexed tree / segment tree + binary search**: find the k-th element / first prefix exceeding a threshold in O(log n)
6. **Order statistic tree**: balanced BST augmented with subtree sizes; enables "rank-of" and "k-th smallest"
7. **Binary search on sorted streams**: combined with two-pointers or sliding window
8. **Parallel binary search**: answer many offline queries by binary-searching over a shared timeline

### FAQ Section

**Q: When should I pick the `lo <= hi` template vs the `lo < hi` template?** A: Use `lo <= hi` with inclusive `[lo, hi]` when you search for an **exact match** and return as soon as you find it. Use `lo < hi` with half-open `[lo, hi)` when you search for a **boundary** (first-true / last-true, lower/upper bound) — it converges to a single index without special-casing.

**Q: Why `mid = lo + (hi - lo) / 2` instead of `(lo + hi) / 2`?** A: To avoid integer overflow when `lo + hi` exceeds the integer range. In Python it doesn't matter (arbitrary precision), but it's a safe habit across languages.

**Q: How do I know if "binary search on the answer" applies?** A: Two conditions must hold: (1) the answer is a number in a bounded range, and (2) the feasibility predicate `canDo(x)` is **monotonic** — if `canDo(x)` is true, then `canDo(x')` is true for all `x' > x` (or all `x' < x`). If both hold, binary search the value range and call `canDo(mid)` at each step.

**Q: What's the difference between lower_bound and upper_bound?** A: `lower_bound(t)` returns the first index `i` where `arr[i] >= t`. `upper_bound(t)` returns the first index `i` where `arr[i] > t`. The count of `t` in a sorted array is `upper_bound(t) - lower_bound(t)`. For the "first occurrence" of `t`, check `lower_bound(t)` and verify `arr[i] == t`.

**Q: How do I binary-search a rotated sorted array with duplicates?** A: When `arr[lo] == arr[mid] == arr[hi]`, you can't tell which half is sorted — shrink with `lo++` and `hi--` and continue. Worst case becomes O(n), but the average case stays O(log n).

**Q: Is recursive or iterative binary search better?** A: Iterative. It avoids O(log n) stack frames, is easier to reason about with loop invariants, and is typically faster due to less call overhead. Use recursion only when it makes the problem (e.g., tree/divide-and-conquer variants) clearer.

**Q: Can I use binary search on a linked list?** A: Not directly — no random access → midpoint is O(n). For sorted linked lists, other strategies (two pointers, converting to an array, skip list) are better.

### Interview Tips

1. **State the invariant out loud**: "`target`, if present, is in `[lo, hi]`." This catches off-by-one bugs early.
2. **Pick one template and stick with it.** Most interviewers accept either `lo <= hi` with `[lo, hi]` or `lo < hi` with `[lo, hi)` — pick the one you've drilled and be consistent.
3. **Confirm monotonicity before writing code** when doing binary search on the answer — verbalize *why* `canDo(x) => canDo(x+1)` (or the reverse).
4. **Dry-run with tiny inputs**: size 0, 1, 2; target at boundaries and missing. This surfaces the classic `lo = mid` infinite-loop bug.
5. **Prefer iterative** unless the problem structure is inherently recursive.
6. **Watch for overflow** on `mid` and on intermediate computations like `mid * mid` — promote to `long` when needed.
7. **Clarify duplicates** with the interviewer: any index, first, or last?
8. **Don't forget to return the right thing** when the target isn't found — `-1`, insertion index, or `false` depending on the problem statement.

---

## 15. Greedy Algorithms

*Algorithmic Techniques*

### Introduction

A greedy algorithm makes the locally optimal choice at each step, hoping to find a global optimum. While not always yielding the optimal solution, greedy algorithms are often used for optimization problems and can be both efficient and effective when the problem has optimal substructure and the greedy choice property.

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (for storing and processing data)
- Sorting (many greedy algorithms require sorted input)
- Heap/Priority Queue (for efficient selection of optimal choices)

#### Related Topics

- **Compare with**: Dynamic Programming (use DP when greedy doesn't work)
- **Often used in**: Intervals (scheduling), Graph (MST, shortest paths)
- **Builds on**: Sorting (sort-first strategy)

### Pattern Recognition Guide

#### When to Use Greedy

**Keywords in problem**: "minimum/maximum", "optimal", "most/least", "earliest/latest", "schedule"

**Use Greedy when you see**:

- Local optimal choice leads to global optimum
- Problem has optimal substructure
- Making irrevocable decisions is acceptable
- Interval scheduling or activity selection
- Huffman-style encoding problems

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Interval Scheduling | "maximum meetings", "non-overlapping", "minimum rooms" | Meeting Rooms, Non-overlapping Intervals |
| Activity Selection | "select maximum activities", "earliest finish" | Activity Selection, Minimum Platforms |
| Fractional Selection | "maximize value", "can take fractions" | Fractional Knapsack |
| Two Pointers Greedy | "container", "maximize area", "two ends" | Container With Most Water |
| Huffman-style | "encoding", "merge cost", "minimum total" | Minimum Cost to Connect Sticks |
| Jump/Reach | "can reach end", "minimum jumps", "farthest" | Jump Game, Jump Game II |

#### When NOT to Use

- Local optimal doesn't guarantee global optimal → use DP
- 0/1 decisions without fractional option (often) → consider DP
- Need to explore all possibilities → use Backtracking
- Problem requires revisiting decisions

#### Greedy vs DP Decision

Ask: "If I make the locally best choice now, will I always get the globally best answer?"

- **Yes** → Greedy works
- **No/Unsure** → Use DP or prove greedy property first

### Core Concepts

#### Important Terminologies

- **Greedy Choice Property**: Local optimal choice leads to global optimum
- **Optimal Substructure**: Problem's optimal solution contains optimal sub-solutions
- **Local Optimum**: Best choice at current step
- **Global Optimum**: Best overall solution
- **Feasible Solution**: Solution satisfying all constraints
- **Candidate Solution**: Potential solution being considered
- **Selection Function**: Chooses best candidate
- **Feasibility Function**: Checks if choice is valid
- **Objective Function**: Value to be optimized
- **Solution Space**: Set of all possible solutions

#### Properties of Greedy Algorithms

1. **Makes Irrevocable Choices**: Decisions once made are final
2. **No Backtracking**: Never reconsiders choices
3. **Locally Optimal**: Best choice at each step
4. **Hope for Global Optimum**: May or may not achieve it
5. **Polynomial Time**: Usually efficient

#### Time Complexity Analysis

| Problem Type | Time Complexity | Space Complexity |
| --- | --- | --- |
| Activity Selection | O(n log n) | O(1) |
| Huffman Coding | O(n log n) | O(n) |
| Fractional Knapsack | O(n log n) | O(1) |
| Minimum Spanning Tree | O(E log V) | O(V) |
| Dijkstra's Algorithm | O(V² + E) | O(V) |
| Job Scheduling | O(n log n) | O(1) |

### Implementation Patterns

#### 1. Activity Selection

**Pseudocode:**

```
1. Sort activities by finish time (ascending)
2. Select first activity, set last_finish = its finish time
3. For each remaining activity:
   a. If activity's start >= last_finish:
      - Select this activity
      - Update last_finish to this activity's finish time
4. Return selected activities (maximum non-overlapping)
```

```java
public int activitySelection(int[][] activities) {
    Arrays.sort(activities, (a, b) -> a[1] - b[1]);
    int count = 1, lastFinish = activities[0][1];
    for (int i = 1; i < activities.length; i++) {
        if (activities[i][0] >= lastFinish) {
            count++;
            lastFinish = activities[i][1];
        }
    }
    return count;
}
```

#### 2. Fractional Knapsack

**Pseudocode:**

```
1. Calculate value-to-weight ratio for each item
2. Sort items by ratio in descending order
3. For each item (in sorted order):
   a. If remaining capacity >= item weight:
      - Take entire item, reduce capacity
   b. Else:
      - Take fraction: add (ratio × remaining_capacity)
      - Break (knapsack full)
4. Return total value
```

```java
public double fractionalKnapsack(int[] values, int[] weights, int capacity) {
    int n = values.length;
    double[][] items = new double[n][2]; // {ratio, weight}
    for (int i = 0; i < n; i++) items[i] = new double[]{(double)values[i]/weights[i], weights[i]};
    Arrays.sort(items, (a, b) -> Double.compare(b[0], a[0]));
    double totalValue = 0, remaining = capacity;
    for (double[] item : items) {
        if (remaining >= item[1]) { totalValue += item[0] * item[1]; remaining -= item[1]; }
        else { totalValue += item[0] * remaining; break; }
    }
    return totalValue;
}
```

#### 3. Huffman Coding

**Pseudocode:**

```
1. Create leaf node for each character with its frequency
2. Add all nodes to min-heap (priority = frequency)
3. While heap has more than one node:
   a. Pop two nodes with lowest frequencies (left, right)
   b. Create internal node with frequency = left.freq + right.freq
   c. Set internal node's children to left and right
   d. Push internal node back to heap
4. Return root of heap (Huffman tree root)
```

```java
class HuffmanNode implements Comparable<HuffmanNode> {
    char ch; int freq;
    HuffmanNode left, right;
    HuffmanNode(char ch, int freq) { this.ch = ch; this.freq = freq; }
    public int compareTo(HuffmanNode o) { return this.freq - o.freq; }
}
public HuffmanNode huffmanCoding(char[] chars, int[] freqs) {
    PriorityQueue<HuffmanNode> pq = new PriorityQueue<>();
    for (int i = 0; i < chars.length; i++) pq.offer(new HuffmanNode(chars[i], freqs[i]));
    while (pq.size() > 1) {
        HuffmanNode left = pq.poll(), right = pq.poll();
        HuffmanNode internal = new HuffmanNode('\0', left.freq + right.freq);
        internal.left = left; internal.right = right;
        pq.offer(internal);
    }
    return pq.poll();
}
```

#### 4. Interval Scheduling

**Pseudocode:**

```
Maximum non-overlapping intervals:
1. Sort intervals by end time
2. Select first interval, track current_end
3. Count = 1
4. For each interval:
   a. If interval start >= current_end:
      - Select it, update current_end, increment count
5. Return count (or intervals.length - count for minimum removals)
```

```java
public int eraseOverlapIntervals(int[][] intervals) {
    if (intervals.length == 0) return 0;
    Arrays.sort(intervals, (a, b) -> a[1] - b[1]);
    int count = 1, end = intervals[0][1];
    for (int i = 1; i < intervals.length; i++) {
        if (intervals[i][0] >= end) { count++; end = intervals[i][1]; }
    }
    return intervals.length - count;
}
```

#### 5. Job Sequencing with Deadlines

**Pseudocode:**

```
1. Sort jobs by profit in descending order
2. Create slot array of size max_deadline, initialized to empty
3. For each job:
   a. For slot j from (deadline-1) down to 0:
      - If slot[j] is empty:
        Assign job to slot[j], break
4. Return jobs in non-empty slots (maximizes profit)
```

```java
public int jobSequencing(int[][] jobs) { // jobs[i] = {deadline, profit}
    Arrays.sort(jobs, (a, b) -> b[1] - a[1]); // Sort by profit desc
    int maxDeadline = Arrays.stream(jobs).mapToInt(j -> j[0]).max().orElse(0);
    boolean[] slot = new boolean[maxDeadline + 1];
    int totalProfit = 0;
    for (int[] job : jobs) {
        for (int j = job[0]; j > 0; j--) {
            if (!slot[j]) { slot[j] = true; totalProfit += job[1]; break; }
        }
    }
    return totalProfit;
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `Arrays.sort(activities, (a, b) -> a[1] - b[1])` | Sort by finish time (or ratio, or deadline) — almost every greedy problem starts here |
| `Comparator.comparingInt(x -> x[1])` | Same sort, expressed as a reusable comparator |
| `PriorityQueue<int[]> pq = new PriorityQueue<>(...)` | When the "next best choice" changes dynamically instead of being fixed by a single sort (e.g. Huffman coding) |

### Common Techniques

#### 1. Sort-First Strategy

**Pseudocode:**

```
Minimum coins (greedy - works for standard denominations):
1. Sort coins in descending order
2. For each coin (largest to smallest):
   a. count += remaining / coin  (take as many as possible)
   b. remaining = remaining % coin
3. If remaining == 0: return count
   Else: return -1 (cannot make exact amount)
```

```java
public int minimumCoins(int[] coins, int amount) {
    Arrays.sort(coins);
    int count = 0, remaining = amount;
    for (int i = coins.length - 1; i >= 0 && remaining > 0; i--) {
        count += remaining / coins[i];
        remaining %= coins[i];
    }
    return remaining == 0 ? count : -1;
}
```

#### 2. Priority Queue Approach

**Pseudocode:**

```
Minimum cost to connect ropes:
1. Build min-heap from all rope lengths
2. total_cost = 0
3. While heap has more than one element:
   a. Pop two smallest ropes
   b. cost = sum of two ropes
   c. total_cost += cost
   d. Push combined rope back to heap
4. Return total_cost
```

```java
public int minimumCostRopes(int[] ropes) {
    PriorityQueue<Integer> pq = new PriorityQueue<>();
    for (int rope : ropes) pq.offer(rope);
    int totalCost = 0;
    while (pq.size() > 1) {
        int cost = pq.poll() + pq.poll();
        totalCost += cost;
        pq.offer(cost);
    }
    return totalCost;
}
```

### Edge Cases to Consider

1. Empty input
2. Single element
3. All elements same
4. Extreme values
5. Negative numbers
6. Overlapping intervals
7. Conflicting priorities
8. Ties in selection
9. Maximum capacity
10. Invalid input

### Common Pitfalls

1. Assuming greedy always works
2. Not proving greedy property
3. Incorrect sorting criteria
4. Missing edge cases
5. Not handling ties properly
6. Overflow/underflow
7. Incorrect priority assignment
8. Not considering constraints

### Practice Problems by Difficulty

#### Easy

1. Assign Cookies (LC #455)
2. Lemonade Change (LC #860)
3. Maximum Units on a Truck (LC #1710)

#### Medium

1. Jump Game (LC #55)
2. Partition Labels (LC #763)
3. Task Scheduler (LC #621)
4. Gas Station (LC #134)

#### Hard

1. Candy (LC #135)
2. Course Schedule III (LC #630)
3. Split Array into Consecutive Subsequences (LC #659)

### Real-World Applications

1. **Networking**:
  - Routing protocols
  - Channel allocation
2. **Operating Systems**:
  - Process scheduling
  - Memory allocation
3. **Data Compression**:
  - Huffman coding
  - Run-length encoding
4. **Financial Markets**:
  - Trading strategies
  - Portfolio optimization
5. **Resource Management**:
  - Task scheduling
  - Load balancing
6. **Logistics**:
  - Vehicle routing
  - Warehouse optimization

### Advanced Topics

1. **Approximation Algorithms**:
  - Set cover
  - Traveling salesman
2. **Online Algorithms**:
  - Competitive analysis
  - Stream processing
3. **Randomized Greedy**:
  - Probabilistic choices
  - Monte Carlo methods
4. **Multi-objective Greedy**:
  - Pareto optimality
  - Trade-off analysis

### FAQ Section

**Q: How do I know if a greedy approach will work?** A: Check for (1) Greedy choice property: locally optimal choice leads to globally optimal solution, (2) Optimal substructure: optimal solution contains optimal sub-solutions. Try to find a counter-example; if you can't and it feels intuitive, greedy likely works.

**Q: What's the difference between greedy and dynamic programming?** A: Greedy makes one choice and never reconsiders (faster, simpler). DP considers all choices and picks the best (always correct when applicable). If greedy works, prefer it. Use DP when greedy fails or you're unsure.

**Q: How do I prove a greedy algorithm is correct?** A: Common proof techniques: (1) Greedy stays ahead - show greedy solution is at least as good at each step, (2) Exchange argument - show you can transform any optimal solution to greedy without losing quality, (3) Contradiction.

**Q: Why do many greedy problems require sorting first?** A: Sorting reveals structure that enables greedy choices. For intervals, sorting by end time ensures we always pick the activity that leaves maximum room. For fractional knapsack, sorting by value/weight ratio ensures we pick highest value items first.

**Q: What are common greedy problem patterns?** A: (1) Interval scheduling - sort by end time, pick non-overlapping, (2) Fractional selection - sort by ratio, take greedily, (3) Huffman-style - always merge smallest, (4) Activity selection - earliest finish first, (5) Jump game - track farthest reachable.

### Interview Tips

1. Prove greedy choice property
2. Consider counter-examples
3. Compare with dynamic programming
4. Analyze time complexity
5. Handle edge cases
6. Consider sorting first
7. Use priority queues when needed
8. Test with small examples
9. Optimize space usage
10. Discuss trade-offs

---

## 16. Recursion in Programming

*Algorithmic Techniques*

### Introduction

Recursion is a programming concept where a function solves a problem by calling itself with smaller instances of the same problem. It's a powerful technique for solving problems that can be broken down into smaller, similar sub-problems.

### Prerequisites & Related Topics

#### Prerequisites

- Functions (function calls, parameters, return values)
- Stack concept (understanding call stack)
- Base case and termination conditions

#### Related Topics

- **Foundation for**: Backtracking, Dynamic Programming (memoization)
- **Essential for**: Tree traversals, Graph (DFS)
- **Can convert to**: Stack (iterative with explicit stack)

### Pattern Recognition Guide

#### When to Use Recursion

**Keywords in problem**: "nested", "tree", "divide", "subproblem", "self-similar"

**Use Recursion when you see**:

- Problem can be broken into smaller identical subproblems
- Tree or hierarchical data structures
- Divide and conquer opportunities
- Nested structures (parentheses, directories)
- Mathematical sequences defined recursively

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Tree Traversal | "traverse tree", "tree operations" | All tree traversals, Tree Height |
| Divide & Conquer | "merge sort", "quick sort", "binary search" | Merge Sort, Quick Sort |
| Mathematical | "factorial", "fibonacci", "power" | Climbing Stairs, Pow(x,n) |
| Nested Structures | "nested lists", "flatten", "calculator" | Nested List Iterator, Basic Calculator |
| Generate All | "combinations", "permutations", "subsets" | Subsets, Permutations |
| Linked List | "reverse recursively", "merge recursively" | Reverse Linked List (recursive) |

#### When NOT to Use

- Simple iteration works → avoid recursion overhead
- Very deep recursion possible → use iteration with Stack
- Overlapping subproblems → add memoization or use DP
- Tail recursion in non-optimizing language → convert to iteration

#### Recursion Checklist

1. Define clear base case(s)
2. Ensure progress toward base case
3. Trust the recursive call works for smaller input
4. Consider memoization if subproblems repeat

### Core Concepts

#### Important Terminologies

- **Base Case**: Condition where recursion stops
- **Recursive Case**: Function calling itself
- **Call Stack**: Memory storing function calls
- **Stack Frame**: Memory for single function call
- **Recursion Depth**: Number of recursive calls
- **Direct Recursion**: Function calls itself directly
- **Indirect Recursion**: Function A calls B, B calls A
- **Tail Recursion**: Recursive call is last operation
- **Tree Recursion**: Multiple recursive calls
- **Nested Recursion**: Recursive parameter is recursive

#### Types of Recursion

1. **Linear Recursion**: One recursive call per function
2. **Binary Recursion**: Two recursive calls per function
3. **Multiple Recursion**: Multiple recursive calls
4. **Mutual Recursion**: Functions calling each other
5. **Nested Recursion**: Parameter is recursive call

#### Time and Space Complexity Analysis

| Type | Time Complexity | Space Complexity |
| --- | --- | --- |
| Linear | O(n) | O(n) |
| Binary | O(2^n) | O(n) |
| Tail | O(n) | O(1)* |
| Tree | O(branches^depth) | O(depth) |
| Nested | Varies | O(depth) |

*Note: O(1) space for tail recursion only with proper optimization (not available in Python)

### Implementation Patterns

#### 1. Basic Linear Recursion

**Pseudocode:**

```
Factorial:
1. Base case: if n <= 1, return 1
2. Recursive case: return n × factorial(n - 1)

Fibonacci:
1. Base case: if n <= 1, return n
2. Recursive case: return fib(n-1) + fib(n-2)
```

```java
public int factorial(int n) {
    if (n <= 1) return 1;
    return n * factorial(n - 1);
}
public int fibonacci(int n) {
    if (n <= 1) return n;
    return fibonacci(n - 1) + fibonacci(n - 2);
}
```

#### 2. Tail Recursion

**Pseudocode:**

```
Tail-recursive factorial (uses accumulator):
1. Base case: if n <= 1, return accumulator
2. Recursive case: return factorial(n-1, n × accumulator)
(Recursive call is last operation - enables optimization)

Tail-recursive fibonacci:
1. Base case: if n == 0, return a
2. Recursive case: return fib(n-1, b, a+b)
```

```java
public long factorialTail(int n, long accumulator) {
    if (n <= 1) return accumulator;
    return factorialTail(n - 1, n * accumulator);
}

public int fibonacciTail(int n, int a, int b) {
    if (n == 0) return a;
    return fibonacciTail(n - 1, b, a + b);
}
```

#### 3. Binary Recursion (Divide and Conquer)

**Pseudocode:**

```
Merge Sort:
1. Base case: if length <= 1, return array
2. Split array into two halves at midpoint
3. Recursively sort left half and right half
4. Merge two sorted halves:
   a. Compare elements from both, take smaller
   b. Append remaining elements from non-empty half
```

```java
public int[] mergeSort(int[] arr) {
    if (arr.length <= 1) return arr;
    int mid = arr.length / 2;
    int[] left = mergeSort(Arrays.copyOfRange(arr, 0, mid));
    int[] right = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));
    return merge(left, right);
}
private int[] merge(int[] left, int[] right) {
    int[] result = new int[left.length + right.length];
    int i = 0, j = 0, k = 0;
    while (i < left.length && j < right.length)
        result[k++] = left[i] <= right[j] ? left[i++] : right[j++];
    while (i < left.length) result[k++] = left[i++];
    while (j < right.length) result[k++] = right[j++];
    return result;
}
```

#### 4. Tree Recursion

**Pseudocode:**

```
Generate all binary strings of length n:
1. Base case: if string length == n, output string
2. Recursive case: 
   - Recurse with string + "0"
   - Recurse with string + "1"

Generate permutations:
1. Base case: if string empty, output prefix
2. For each character in string:
   - Remove character, recurse with remaining and prefix + char
```

```java
void printBinaryStrings(int n, String s) {
    if (s.length() == n) { System.out.println(s); return; }
    printBinaryStrings(n, s + "0");
    printBinaryStrings(n, s + "1");
}

void generatePermutations(String str, String prefix) {
    if (str.isEmpty()) { System.out.println(prefix); return; }
    for (int i = 0; i < str.length(); i++) {
        String rem = str.substring(0, i) + str.substring(i + 1);
        generatePermutations(rem, prefix + str.charAt(i));
    }
}
```

#### 5. Memoization with Recursion

**Pseudocode:**

```
Fibonacci with memoization:
1. If n in memo, return memo[n]
2. Base case: if n <= 1, return n
3. Compute: memo[n] = fib(n-1, memo) + fib(n-2, memo)
4. Return memo[n]
(Transforms O(2^n) to O(n) by caching results)
```

```java
Map<Integer, Integer> memo = new HashMap<>();
int fibonacciMemo(int n) {
    if (n <= 1) return n;
    if (memo.containsKey(n)) return memo.get(n);
    int result = fibonacciMemo(n - 1) + fibonacciMemo(n - 2);
    memo.put(n, result);
    return result;
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `Map<Integer, Integer> memo = new HashMap<>()` | The standard cache for adding memoization on top of plain recursion |
| `memo.containsKey(n)` / `memo.get(n)` | Check-then-return-cached pattern at the top of a memoized function |
| `memo.put(n, result)` | Store a freshly computed result before returning it |

Recursion itself has no dedicated built-in API — it's a control-flow technique, not a data structure. The methods above are for the memoization layer typically added on top of it.

### Common Techniques

#### 1. Backtracking Template

**Pseudocode:**

```
Backtracking with target sum:
1. If target < 0: return (overshot, prune this path)
2. If target == 0: add current path to results (found valid combination)
3. For each candidate starting from current position:
   a. Add candidate to path
   b. Recurse with reduced target and same/next start position
   c. Remove candidate from path (backtrack)
```

```java
void backtrack(int[] candidates, int target, int start, List<Integer> path, List<List<Integer>> results) {
    if (target < 0) return;
    if (target == 0) { results.add(new ArrayList<>(path)); return; }
    for (int i = start; i < candidates.length; i++) {
        path.add(candidates[i]);
        backtrack(candidates, target - candidates[i], i, path, results);
        path.remove(path.size() - 1);
    }
}
```

#### 2. Tree Traversal

**Pseudocode:**

```
Pre-order traversal:
1. If node is null, return
2. Process node (print value)
3. Recurse on left subtree
4. Recurse on right subtree
(In-order: left, process, right; Post-order: left, right, process)
```

```java
void treeTraversal(TreeNode root) {
    if (root == null) return;
    // Pre-order
    System.out.println(root.val);
    treeTraversal(root.left);
    treeTraversal(root.right);
}
```

### Edge Cases to Consider

1. Base case not reached
2. Stack overflow
3. Negative or zero input
4. Empty input
5. Single element input
6. Maximum recursion depth
7. Circular dependencies
8. Duplicate calculations
9. Large input causing deep recursion
10. Memory constraints

### Common Pitfalls

1. Missing base case
2. Incorrect base case
3. Infinite recursion
4. Not handling edge cases
5. Inefficient recursive solution
6. Stack overflow
7. Redundant calculations
8. Memory leaks

### Practice Problems by Difficulty

#### Easy

1. Power of Three (LC #326)
2. Fibonacci Number (LC #509)
3. Reverse String (LC #344)

#### Medium

1. Generate Parentheses (LC #22)
2. Pow(x, n) (LC #50)
3. Subsets (LC #78)
4. Letter Combinations of a Phone Number (LC #17)

#### Hard

1. N-Queens (LC #51)
2. Regular Expression Matching (LC #10)
3. Sudoku Solver (LC #37)

### Real-World Applications

1. **File Systems**: Directory traversal
2. **Compilers**: Expression parsing
3. **Graphics**: Fractal generation
4. **AI/ML**: Tree-based algorithms
5. **Games**: Game tree exploration
6. **Mathematics**: Mathematical induction
7. **Data Processing**: XML/JSON parsing

### Advanced Topics

1. **Tail Call Optimization**:
  - Implementation
  - Language support
  - Limitations
2. **Recursion to Iteration**:
  - Stack simulation
  - State machines
3. **Memory Management**:
  - Stack vs Heap
  - Memory optimization
4. **Parallel Recursion**:
  - Task parallelization
  - Work stealing

### FAQ Section

**Q: How do I identify the base case for recursion?** A: Ask "What's the smallest/simplest input where I know the answer immediately?" For arrays: empty array or single element. For trees: null node or leaf. For numbers: 0 or 1. The base case should not require further recursion.

**Q: How do I avoid stack overflow in recursion?** A: (1) Convert to iteration using explicit stack, (2) Use tail recursion (if language supports optimization), (3) Increase stack size, (4) Ensure base case is reachable and correct. Python has a default recursion limit of ~1000.

**Q: When should I use recursion vs iteration?** A: Use recursion for tree/graph traversals, divide-and-conquer, and problems with natural recursive structure. Use iteration for simple loops, when stack space is a concern, or when performance is critical. Any recursion can be converted to iteration.

**Q: What is tail recursion and why does it matter?** A: Tail recursion is when the recursive call is the last operation in the function. Some languages (not Python/Java) optimize this to avoid stack growth, making it as efficient as iteration. Structure your recursion this way when possible.

**Q: How do I convert recursion to iteration?** A: Use an explicit stack to simulate the call stack. Push initial state, loop while stack not empty: pop state, process it, push new states for "recursive calls". For tree traversal, this is standard iterative DFS.

### Interview Tips

1. Always identify base cases first
2. Consider time/space complexity
3. Look for recursive patterns
4. Consider iterative alternatives
5. Handle edge cases explicitly
6. Use visualization for complex cases
7. Consider memoization
8. Test with small examples
9. Discuss optimization possibilities
10. Consider stack limitations

---

## 17. Dynamic Programming

*Algorithmic Techniques*

### Introduction

Dynamic Programming (DP) is a method for solving complex problems by breaking them down into simpler subproblems. It is applicable when subproblems overlap and have optimal substructure. DP combines the solutions to subproblems to solve the original problem.

### Prerequisites & Related Topics

#### Prerequisites

- Recursion (essential for top-down/memoization approach)
- Arrays (for tabulation and state storage)
- Math (for understanding recurrence relations)

#### Related Topics

- **Builds on**: Recursion (memoization), Math (optimal substructure)
- **Compare with**: Greedy (when greedy choice property doesn't hold)
- **Often combined with**: Strings (LCS, edit distance), Graph (shortest paths), Tree (tree DP), Binary Search (LIS in O(n log n))

### Pattern Recognition Guide

#### When to Use Dynamic Programming

**Keywords in problem**: "minimum/maximum", "count ways", "longest/shortest", "is it possible", "optimal"

**Use DP when you see**:

- Overlapping subproblems (same computation repeated)
- Optimal substructure (optimal solution uses optimal sub-solutions)
- Counting problems (number of ways to...)
- Optimization problems (min/max cost, length, etc.)
- Decision problems (can we achieve X?)

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Linear DP | "climbing stairs", "house robber", "sequence" | Climbing Stairs, House Robber |
| 2D Grid DP | "grid path", "minimum path sum", "unique paths" | Unique Paths, Minimum Path Sum |
| String DP | "edit distance", "longest common", "palindrome" | Edit Distance, LCS, Longest Palindrome |
| Knapsack | "capacity", "weight limit", "select items", "subset sum" | 0/1 Knapsack, Coin Change |
| Interval DP | "merge", "burst", "range", "partition" | Burst Balloons, Matrix Chain |
| State Machine | "buy/sell stock", "states", "cooldown" | Best Time to Buy and Sell Stock |

#### When NOT to Use

- Problem has greedy choice property → use Greedy (simpler)
- No overlapping subproblems → use Recursion or Backtracking
- Need all solutions, not just count/optimal → use Backtracking
- State space is too large even with memoization

### Core Concepts

#### Important Terminologies

- **Overlapping Subproblems**: Same subproblems occur repeatedly
- **Optimal Substructure**: Optimal solution contains optimal subsolutions
- **State**: Variables needed to uniquely identify subproblem
- **Transition**: Way to move from one state to another
- **Base Case**: Smallest subproblem with known solution
- **Memoization**: Top-down approach with recursion + caching
- **Tabulation**: Bottom-up approach with iteration
- **State Space**: Set of all possible states
- **Recurrence Relation**: Formula relating states
- **Subproblem Graph**: Dependencies between subproblems

#### Approaches to DP

1. **Top-Down (Memoization)**:
  - Recursive approach
  - Cache results
  - Natural to implement
  - Stack space overhead
2. **Bottom-Up (Tabulation)**:
  - Iterative approach
  - Build table
  - More space efficient
  - Order of computation important

| Top-Down Approach | Bottom-Up Approach |
| --- | --- |
| Easier to think through first | A little more complicated to think through at first |
| Extra stack space needed (recursion) | No extra stack space needed |
| No control over the order states are computed | More control over computation order, enabling more optimization |

#### Problem-Solving Framework

A repeatable four-step process for approaching any DP problem:

1. **Element of choice:** Confirm a choice exists at each step (e.g., include/exclude, take k steps). If there's a choice, a recursive solution exists.
2. **State representation:** Decide what a state (e.g., `dp[i]`) actually represents — the information needed to uniquely describe a subproblem.
3. **Recurrence relation:** Express a state in terms of smaller states, using choices that are mutually exclusive and mutually exhaustive (they don't overlap, and together cover every case).
4. **Final answer state:** Identify which state (or combination of states, e.g., the max over the whole dp array) holds the answer — it isn't always the last computed state.

**Example (Staircase):** count the ways to reach stair N taking 1 or 2 steps at a time. Choice: take 1 step or 2 steps. State: `steps(i)` = ways to reach stair i. Recurrence: `steps(i) = steps(i-1) + steps(i-2)` — identical to the Fibonacci recurrence above. Final answer: `steps(n)`.

#### Time and Space Complexity Analysis

| Pattern | Time Complexity | Space Complexity |
| --- | --- | --- |
| Linear DP | O(n) | O(n) |
| Matrix Chain | O(n³) | O(n²) |
| 0/1 Knapsack | O(nW) | O(nW) |
| LCS | O(mn) | O(mn) |
| Edit Distance | O(mn) | O(mn) |
| Matrix Path | O(mn) | O(mn) |
| Coin Change | O(nA) | O(A) |
| Longest Increasing Seq | O(n²) | O(n) |

Where:

- n, m = input sizes
- W = weight capacity
- A = target amount

### Implementation Patterns

#### 1. Fibonacci with Both Approaches

**Pseudocode:**

```
Top-down (Memoization):
1. If n is in memo, return memo[n]
2. Base case: if n <= 1, return n
3. memo[n] = fib(n-1) + fib(n-2)
4. Return memo[n]

Bottom-up (Tabulation):
1. Create dp array of size n+1, set dp[1] = 1
2. For i from 2 to n: dp[i] = dp[i-1] + dp[i-2]
3. Return dp[n]
```

```java
// Bottom-up (Tabulation)
public int fib(int n) {
    if (n <= 1) return n;
    int[] dp = new int[n + 1];
    dp[1] = 1;
    for (int i = 2; i <= n; i++) {
        dp[i] = dp[i-1] + dp[i-2];
    }
    return dp[n];
}
```

#### 2. 0/1 Knapsack

**Pseudocode:**

```
1. Create 2D dp table: dp[i][w] = max value using first i items with capacity w
2. For each item i from 1 to n:
   a. For each capacity w from 0 to max_capacity:
      - If weight[i-1] <= w:
        dp[i][w] = max(take item: value[i-1] + dp[i-1][w-weight[i-1]], 
                       skip item: dp[i-1][w])
      - Else: dp[i][w] = dp[i-1][w] (can't take item)
3. Return dp[n][capacity]
```

```java
public int knapsack(int[] values, int[] weights, int capacity) {
    int n = values.length;
    int[][] dp = new int[n + 1][capacity + 1];
    for (int i = 1; i <= n; i++) {
        for (int w = 0; w <= capacity; w++) {
            if (weights[i-1] <= w)
                dp[i][w] = Math.max(values[i-1] + dp[i-1][w - weights[i-1]], dp[i-1][w]);
            else
                dp[i][w] = dp[i-1][w];
        }
    }
    return dp[n][capacity];
}
```

#### 3. Longest Common Subsequence

**Pseudocode:**

```
1. Create 2D dp table: dp[i][j] = LCS length of text1[0:i] and text2[0:j]
2. For i from 1 to m, for j from 1 to n:
   a. If text1[i-1] == text2[j-1]:
      dp[i][j] = dp[i-1][j-1] + 1  (extend LCS)
   b. Else:
      dp[i][j] = max(dp[i-1][j], dp[i][j-1])  (take best without one char)
3. Return dp[m][n]
```

```java
public int longestCommonSubsequence(String text1, String text2) {
    int m = text1.length(), n = text2.length();
    int[][] dp = new int[m + 1][n + 1];
    for (int i = 1; i <= m; i++) {
        for (int j = 1; j <= n; j++) {
            if (text1.charAt(i-1) == text2.charAt(j-1))
                dp[i][j] = dp[i-1][j-1] + 1;
            else
                dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
        }
    }
    return dp[m][n];
}
```

#### 4. Matrix Path Problems

**Pseudocode:**

```
Minimum Path Sum:
1. Create dp table, set dp[0][0] = grid[0][0]
2. Fill first row: dp[0][j] = dp[0][j-1] + grid[0][j]
3. Fill first column: dp[i][0] = dp[i-1][0] + grid[i][0]
4. For each cell (i,j): dp[i][j] = min(dp[i-1][j], dp[i][j-1]) + grid[i][j]
5. Return dp[m-1][n-1]
```

```java
public int minPathSum(int[][] grid) {
    int m = grid.length, n = grid[0].length;
    int[][] dp = new int[m][n];
    dp[0][0] = grid[0][0];
    for (int j = 1; j < n; j++) dp[0][j] = dp[0][j-1] + grid[0][j];
    for (int i = 1; i < m; i++) dp[i][0] = dp[i-1][0] + grid[i][0];
    for (int i = 1; i < m; i++)
        for (int j = 1; j < n; j++)
            dp[i][j] = Math.min(dp[i-1][j], dp[i][j-1]) + grid[i][j];
    return dp[m-1][n-1];
}
```

#### 5. State Compression DP

**Pseudocode:**

```
Partition Equal Subset Sum:
1. Calculate total sum; if odd, return false
2. Target = total / 2
3. Use boolean dp array where dp[j] = can we make sum j?
4. Initialize dp[0] = true
5. For each number: traverse j from target down to num
   a. dp[j] = dp[j] OR dp[j - num]
6. Return dp[target]
```

```java
public boolean canPartition(int[] nums) {
    int total = Arrays.stream(nums).sum();
    if (total % 2 != 0) return false;
    int target = total / 2;
    boolean[] dp = new boolean[target + 1];
    dp[0] = true;
    for (int num : nums)
        for (int j = target; j >= num; j--)
            dp[j] = dp[j] || dp[j - num];
    return dp[target];
}
```

#### 6. Longest Increasing Subsequence

Find the length of the longest strictly increasing subsequence of a given array.

**Brute Force:** Generate every subsequence and check if it's increasing.

**Time Complexity:** O(n · 2^n)

**Dynamic Programming:** Let `dp[i]` be the length of the longest increasing subsequence ending exactly at index i. For each i, check every earlier index j: if `nums[i] > nums[j]`, index i can extend that subsequence, so `dp[i] = max(dp[i], dp[j] + 1)`. The answer is the maximum value across the whole dp array (not necessarily dp[n-1]).

```
function lengthOfLIS(nums):
    n = length(nums)
    if n == 0: return 0
    dp = array of size n, all initialized to 1
    for i from 1 to n - 1:
        for j from 0 to i - 1:
            if nums[i] > nums[j]:
                dp[i] = max(dp[i], dp[j] + 1)
    return maximum value in dp
```

```java
public int lengthOfLIS(int[] nums) {
    int n = nums.length;
    if (n == 0) return 0;
    int[] dp = new int[n];
    Arrays.fill(dp, 1);
    int maxLength = 1;
    for (int i = 1; i < n; i++) {
        for (int j = 0; j < i; j++) {
            if (nums[i] > nums[j]) {
                dp[i] = Math.max(dp[i], dp[j] + 1);
            }
        }
        maxLength = Math.max(maxLength, dp[i]);
    }
    return maxLength;
}
```

**Time Complexity:** O(n&sup2;) **Space Complexity:** O(n)

#### 7. 2D DP: Minimum Health to Reach the Destination (Dungeon Game)

A knight starts at the top-left of an M×N grid and must reach the bottom-right, moving only right or down. Each cell either damages (negative) or heals (positive/zero) his health. His health must stay above 0 at every step. Find the minimum starting health needed to guarantee survival along some path.

**Key insight:** Working forward from the start doesn't tell you how much health you'll need later, so instead work **backward from the destination**: `dp[i][j]` = minimum health required upon entering cell (i, j) to survive the rest of the path. From the destination cell, the required health propagates back toward the start.

```
function calculateMinimumHP(dungeon):
    m, n = rows, cols of dungeon
    dp = 2D table of size m x n
    dp[m-1][n-1] = max(1, 1 - dungeon[m-1][n-1])
    for i from m-1 down to 0:
        for j from n-1 down to 0:
            if i == m-1 and j == n-1: continue
            right = (j == n-1) ? infinity : dp[i][j+1]
            down  = (i == m-1) ? infinity : dp[i+1][j]
            nextHealth = min(right, down)
            dp[i][j] = max(1, nextHealth - dungeon[i][j])
    return dp[0][0]
```

```java
public int calculateMinimumHP(int[][] dungeon) {
    int m = dungeon.length, n = dungeon[0].length;
    int[][] dp = new int[m][n];
    dp[m - 1][n - 1] = Math.max(1, 1 - dungeon[m - 1][n - 1]);

    for (int i = m - 1; i >= 0; i--) {
        for (int j = n - 1; j >= 0; j--) {
            if (i == m - 1 && j == n - 1) continue;
            int right = (j == n - 1) ? Integer.MAX_VALUE : dp[i][j + 1];
            int down = (i == m - 1) ? Integer.MAX_VALUE : dp[i + 1][j];
            int nextHealth = Math.min(right, down);
            dp[i][j] = Math.max(1, nextHealth - dungeon[i][j]);
        }
    }
    return dp[0][0];
}
```

**Time Complexity:** O(M × N) **Space Complexity:** O(M × N)

### Common Java Methods

| Method | What it does |
| --- | --- |
| `Arrays.fill(dp, -1)` | Initialize a memo array to a sentinel meaning "not computed yet" (0 often collides with a valid answer) |
| `int[][] dp = new int[m+1][n+1]` | 2D table sized with a +1 padding row/column for a clean base case at index 0 |
| `Map<String, Integer> memo = new HashMap<>()` | Memoize on a composite key (e.g. concatenated indices) when state doesn't fit a plain array |
| `Math.max(a, b)` / `min(a, b)` | The comparison at the heart of almost every optimization recurrence |

### Common DP Patterns

#### 1. Linear DP

- One-dimensional state
- Linear state transition
- Example: Fibonacci, Climbing Stairs

#### 2. Matrix DP

- Two-dimensional state
- Grid-based problems
- Example: Unique Paths, Minimum Path Sum

#### 3. Interval DP

- State represents interval
- Usually O(n²) or O(n³)
- Example: Matrix Chain Multiplication

#### 4. Decision Making

- Choose or not choose at each step
- Example: House Robber, 0/1 Knapsack

#### 5. String DP

- States based on string indices
- Example: Edit Distance, LCS

### Edge Cases to Consider

1. Empty input
2. Single element input
3. Negative numbers
4. Integer overflow
5. Maximum recursion depth
6. Large input size
7. Equal values
8. Boundary conditions
9. Invalid input
10. Memory constraints

### Common Pitfalls

1. Incorrect base cases
2. Missing state variables
3. Wrong recurrence relation
4. Not handling edge cases
5. Inefficient state representation
6. Memory limit exceeded
7. Stack overflow in recursion
8. Incorrect initialization

### Practice Problems by Difficulty

#### Easy

1. Climbing Stairs (LC #70)
2. House Robber (LC #198)
3. Best Time to Buy and Sell Stock (LC #121)

#### Medium

1. Unique Paths (LC #62)
2. Coin Change (LC #322)
3. Longest Increasing Subsequence (LC #300)
4. Target Sum (LC #494)

#### Hard

1. Regular Expression Matching (LC #10)
2. Edit Distance (LC #72)
3. Burst Balloons (LC #312)

### Real-World Applications

1. **Resource Allocation**:
  - Job scheduling
  - Memory management
2. **Financial Planning**:
  - Investment strategies
  - Portfolio optimization
3. **Bioinformatics**:
  - Sequence alignment
  - Protein folding
4. **Game Theory**:
  - Optimal strategies
  - Decision making
5. **Computer Graphics**:
  - Image processing
  - Path finding
6. **Natural Language Processing**:
  - Text similarity
  - Speech recognition

### Advanced Topics

1. **Probability DP**:
  - Expected value
  - State probability
2. **Tree DP**:
  - Tree diameter
  - Tree coloring
3. **Bitmask DP**:
  - State compression
  - Subset problems
4. **Digit DP**:
  - Number range problems
  - Digit counting
5. **Connection with Other Techniques**:
  - DP with Binary Search (e.g., LIS in O(n log n))
  - DP with segment trees

### FAQ Section

**Q: How do I know if a problem can be solved with DP?** A: Look for two properties: (1) Overlapping subproblems - same subproblems are solved multiple times, (2) Optimal substructure - optimal solution can be built from optimal solutions of subproblems. Keywords: "minimum", "maximum", "count ways", "longest", "shortest".

**Q: When should I use top-down (memoization) vs bottom-up (tabulation)?** A: Top-down is easier to write (just add caching to recursion) and only computes needed states. Bottom-up is more efficient (no recursion overhead), avoids stack overflow, and is easier to optimize for space. Start with top-down, convert to bottom-up if needed.

**Q: How do I define the DP state?** A: Ask "What information do I need to uniquely identify a subproblem?" Common states: current index, remaining capacity, previous choice, substring indices. State should capture everything needed to make the next decision.

**Q: How can I optimize DP space complexity?** A: If current state only depends on previous row/state, use rolling arrays. For 2D DP that only uses dp[i-1], use two 1D arrays or a single array traversed carefully. For Fibonacci-like, use just 2-3 variables.

**Q: What's the difference between DP and Greedy?** A: Greedy makes locally optimal choices hoping for global optimum (faster but may not work). DP explores all options and combines optimal subproblems (always works when applicable but slower). If greedy works, prefer it; otherwise use DP.

### Interview Tips

1. Identify overlapping subproblems
2. Define clear state representation
3. Write recurrence relation
4. Consider space optimization
5. Handle base cases properly
6. Draw state transition diagram
7. Test with small examples
8. Analyze time/space complexity
9. Consider both approaches
10. Optimize final solution

---

## 18. Backtracking Algorithm

*Algorithmic Techniques*

### Introduction

Backtracking is an algorithmic technique that considers searching every possible combination in order to solve a computational problem. It builds candidates to the solution incrementally and abandons candidates ("backtracks") when it determines that the candidate cannot lead to a valid solution.

### Prerequisites & Related Topics

#### Prerequisites

- Recursion (essential - backtracking is built on recursive calls)
- Arrays (for storing candidates and results)
- Basic understanding of tree structures (state space tree)

#### Related Topics

- **Builds on**: Recursion, Tree traversal concepts
- **Alternative approach**: Dynamic Programming (when subproblems overlap)
- **Used in**: Graph problems (DFS-based), constraint satisfaction problems

### Pattern Recognition Guide

#### When to Use Backtracking

**Keywords in problem**: "all combinations", "all permutations", "all possible", "generate all", "find all solutions"

**Use Backtracking when you see**:

- Need to explore ALL possible solutions
- Problems asking for permutations, combinations, or subsets
- Constraint satisfaction (Sudoku, N-Queens)
- Path finding with multiple valid paths
- Decision trees where choices can be undone

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Subsets | "all subsets", "power set", "all combinations of size k" | Subsets, Combination Sum |
| Permutations | "all arrangements", "all orderings", "permute" | Permutations, Letter Case Permutation |
| Constraint Satisfaction | "valid placement", "no conflicts", "satisfy rules" | N-Queens, Sudoku Solver |
| Path Finding | "all paths", "find path from...to", "maze" | Word Search, Path Sum II |
| Partitioning | "divide into groups", "split array", "partition" | Palindrome Partitioning |

#### When NOT to Use

- Only need ONE solution or optimal solution → consider Greedy or DP
- Subproblems overlap significantly → use Dynamic Programming
- Problem has greedy choice property → use Greedy
- Solution space is too large without pruning opportunities

### Core Concepts

#### Important Terminologies

- **Backtracking**: Algorithmic technique to find all solutions by incrementally building candidates
- **State Space Tree**: Tree representing all possible states
- **Pruning**: Eliminating branches that can't lead to solution
- **Constraint**: Condition that must be satisfied
- **Choice Point**: Point where decision is made
- **Dead End**: State that can't lead to solution
- **Solution Space**: Set of all possible solutions
- **Feasible Solution**: Solution satisfying all constraints
- **Optimal Solution**: Best solution among feasible ones
- **Decision Tree**: Tree showing all possible choices

#### Time Complexity Analysis

| Problem Type | Time Complexity | Space Complexity |
| --- | --- | --- |
| Subsets | O(2ⁿ) | O(n) |
| Permutations | O(n!) | O(n) |
| N-Queens | O(n!) | O(n) |
| Sudoku | O(9^(n*n)) | O(n*n) |
| Word Search | O(4^(n*m)) | O(n*m) |
| Combination Sum | O(2^n) | O(n) |

Where n is the input size or board dimension

### Implementation Patterns

#### 1. Basic Backtracking Template

**Pseudocode:**

```
1. Define base case: if current_state is a complete solution
   a. Add copy of current_state to results
   b. Return
2. For each possible choice from available options:
   a. If choice is valid for current_state:
      - Make the choice (add to current_state)
      - Recursively call backtrack with updated state
      - Undo the choice (remove from current_state) - BACKTRACK
```

```java
void backtrack(int[] input, List<Integer> currentState, List<List<Integer>> result) {
    if (isSolution(currentState)) {
        result.add(new ArrayList<>(currentState));
        return;
    }
    for (int choice : getChoices(input, currentState)) {
        if (isValid(choice, currentState)) {
            currentState.add(choice);  // make choice
            backtrack(input, currentState, result);
            currentState.remove(currentState.size() - 1);  // undo choice
        }
    }
}
```

#### 2. Subset Generation

**Pseudocode:**

```
1. Start with empty path and index 0
2. At each step, add current path to result (every path is a valid subset)
3. For each element from start index to end:
   a. Include current element in path
   b. Recursively generate subsets starting from next index
   c. Remove current element from path (backtrack)
```

```java
public List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    backtrack(nums, 0, new ArrayList<>(), result);
    return result;
}
private void backtrack(int[] nums, int start, List<Integer> path, List<List<Integer>> result) {
    result.add(new ArrayList<>(path));
    for (int i = start; i < nums.length; i++) {
        path.add(nums[i]);
        backtrack(nums, i + 1, path, result);
        path.remove(path.size() - 1);
    }
}
```

#### 3. Permutation Generation

**Pseudocode:**

```
1. Track which elements are used with a boolean array
2. Base case: if path length equals input length, add path to results
3. For each element in input:
   a. If element not used:
      - Mark as used, add to path
      - Recursively generate remaining permutation
      - Unmark as used, remove from path (backtrack)
```

```java
public List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    backtrack(nums, new ArrayList<>(), new boolean[nums.length], result);
    return result;
}
private void backtrack(int[] nums, List<Integer> path, boolean[] used, List<List<Integer>> result) {
    if (path.size() == nums.length) {
        result.add(new ArrayList<>(path));
        return;
    }
    for (int i = 0; i < nums.length; i++) {
        if (!used[i]) {
            used[i] = true;
            path.add(nums[i]);
            backtrack(nums, path, used, result);
            path.remove(path.size() - 1);
            used[i] = false;
        }
    }
}
```

#### 4. N-Queens Problem

**Pseudocode:**

```
1. Create n×n board initialized with '.'
2. Process row by row:
   a. Base case: if row == n, found valid solution, add to results
   b. For each column in current row:
      - Check if position is safe (no queen in same column, diagonals)
      - If safe: place queen ('Q'), recurse to next row, remove queen (backtrack)
3. Safety check: scan upward in column and both diagonals
```

```java
public List<List<String>> solveNQueens(int n) {
    List<List<String>> result = new ArrayList<>();
    char[][] board = new char[n][n];
    for (char[] row : board) Arrays.fill(row, '.');
    backtrack(board, 0, result);
    return result;
}
private void backtrack(char[][] board, int row, List<List<String>> result) {
    if (row == board.length) {
        result.add(Arrays.stream(board).map(String::new).collect(Collectors.toList()));
        return;
    }
    for (int col = 0; col < board.length; col++) {
        if (isSafe(board, row, col)) {
            board[row][col] = 'Q';
            backtrack(board, row + 1, result);
            board[row][col] = '.';
        }
    }
}
private boolean isSafe(char[][] board, int row, int col) {
    for (int i = 0; i < row; i++) if (board[i][col] == 'Q') return false;
    for (int i = row-1, j = col-1; i >= 0 && j >= 0; i--, j--) if (board[i][j] == 'Q') return false;
    for (int i = row-1, j = col+1; i >= 0 && j < board.length; i--, j++) if (board[i][j] == 'Q') return false;
    return true;
}
```

#### 5. Combination Sum

**Pseudocode:**

```
1. Sort candidates (optional optimization)
2. Base case: if target < 0, return; if target == 0, add path to results
3. For each candidate from start index:
   a. Add candidate to path
   b. Recurse with same start index (allows reuse) and reduced target
   c. Remove candidate from path (backtrack)
4. Optimization: break early if candidate > target (requires sorted input)
```

```java
public List<List<Integer>> combinationSum(int[] candidates, int target) {
    List<List<Integer>> result = new ArrayList<>();
    Arrays.sort(candidates);
    backtrack(candidates, target, 0, new ArrayList<>(), result);
    return result;
}
private void backtrack(int[] candidates, int target, int start, List<Integer> path, List<List<Integer>> result) {
    if (target == 0) { result.add(new ArrayList<>(path)); return; }
    for (int i = start; i < candidates.length && candidates[i] <= target; i++) {
        path.add(candidates[i]);
        backtrack(candidates, target - candidates[i], i, path, result);
        path.remove(path.size() - 1);
    }
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `path.add(x)` | Make a choice — append to the current candidate |
| `path.remove(path.size() - 1)` | Undo the last choice — the actual "backtrack" step |
| `new ArrayList<>(path)` | Snapshot `path` before adding it to `result` — without this copy, later mutations to `path` silently corrupt every stored result |
| `Collections.sort(candidates)` | Sorting first makes duplicate-skipping and early-termination pruning possible |
| `boolean[] used = new boolean[n]` | Tracks which indices are already in the current path (permutations) |

### Common Techniques

#### 1. State Management

**Pseudocode:**

```
1. Create State class with: choices list, used set
2. make_choice(choice): add to choices list, add to used set
3. undo_choice(): remove last from choices, remove from used set
4. is_valid(choice): return true if choice not in used set
```

```java
class State {
    List<Integer> choices = new ArrayList<>();
    Set<Integer> used = new HashSet<>();
    
    void makeChoice(int choice) { choices.add(choice); used.add(choice); }
    void undoChoice() { int choice = choices.remove(choices.size() - 1); used.remove(choice); }
    boolean isValid(int choice) { return !used.contains(choice); }
}
```

#### 2. Pruning Optimization

**Pseudocode:**

```
1. Early termination: if target < 0, return immediately
2. Success: if target == 0, add current path to results
3. For each candidate from start:
   a. Skip duplicates: if i > start AND candidate[i] == candidate[i-1], continue
   b. Prune: if candidate > target, break (requires sorted input)
   c. Add candidate, recurse with i+1 and reduced target, remove (backtrack)
```

```java
void backtrackWithPruning(int[] candidates, int target, int start, List<Integer> path, List<List<Integer>> result) {
    if (target < 0) return;
    if (target == 0) { result.add(new ArrayList<>(path)); return; }
    for (int i = start; i < candidates.length; i++) {
        if (i > start && candidates[i] == candidates[i-1]) continue; // Skip duplicates
        if (candidates[i] > target) break; // Pruning
        path.add(candidates[i]);
        backtrackWithPruning(candidates, target - candidates[i], i + 1, path, result);
        path.remove(path.size() - 1);
    }
}
```

### Edge Cases to Consider

1. Empty input
2. Single element input
3. Duplicate elements
4. No solution exists
5. Multiple solutions
6. Maximum recursion depth
7. Large input size
8. All elements same
9. Negative numbers
10. Boundary conditions

### Common Pitfalls

1. Not handling base cases
2. Incorrect state management
3. Missing pruning opportunities
4. Infinite recursion
5. Memory overflow
6. Not copying state properly
7. Incorrect constraint checking
8. Inefficient pruning

### Practice Problems by Difficulty

#### Easy

1. Letter Case Permutation (LC #784)
2. Binary Watch (LC #401)
3. Find Mode in Binary Search Tree (LC #501)

#### Medium

1. Subsets (LC #78)
2. Permutations (LC #46)
3. Combination Sum (LC #39)
4. Word Search (LC #79)

#### Hard

1. N-Queens (LC #51)
2. Sudoku Solver (LC #37)
3. Word Search II (LC #212)

### Real-World Applications

1. **Constraint Satisfaction**:
  - Scheduling problems
  - Resource allocation
2. **Game Playing**:
  - Chess engines
  - Puzzle solvers
3. **Circuit Design**:
  - VLSI design
  - Path routing
4. **AI and Machine Learning**:
  - Decision trees
  - Neural architecture search
5. **Operations Research**:
  - Vehicle routing
  - Facility location
6. **Bioinformatics**:
  - Protein folding
  - Gene sequencing

### Advanced Topics

1. **Parallel Backtracking**:
  - Task parallelization
  - Load balancing
2. **Hybrid Approaches**:
  - Backtracking with DP
  - Backtracking with Branch & Bound
3. **Optimization Techniques**:
  - Forward checking
  - Constraint propagation
4. **Heuristic Functions**:
  - State ordering
  - Variable ordering

### FAQ Section

**Q: What's the difference between backtracking and brute force?** A: Backtracking is an optimized brute force that abandons partial solutions as soon as it determines they can't lead to valid complete solutions (pruning). Brute force checks all possibilities. Backtracking can be exponentially faster with good pruning.

**Q: When should I use backtracking vs DP?** A: Use backtracking when you need to generate ALL solutions (permutations, combinations, subsets) or find ANY valid solution. Use DP when you need to count solutions or find the OPTIMAL solution. Sometimes they can be combined.

**Q: How do I implement the "undo" step in backtracking?** A: After the recursive call returns, reverse whatever changes you made before the call. If you added to a list, remove. If you marked as visited, unmark. The state should be identical before and after exploring a branch.

**Q: How do I prune effectively in backtracking?** A: (1) Sort input to enable early termination, (2) Track running sum/count to stop when target is exceeded, (3) Skip duplicates by checking if current equals previous, (4) Use constraints to eliminate invalid branches early.

**Q: What's the time complexity of backtracking?** A: Usually O(k^n) or O(n!) where k is the branching factor and n is depth. For subsets: O(2^n), permutations: O(n!), combinations: O(C(n,k)). Pruning can significantly reduce the actual runtime but doesn't change worst-case complexity.

### Interview Tips

1. Identify problem constraints
2. Draw state space tree
3. Consider pruning opportunities
4. Handle base cases properly
5. Manage state carefully
6. Consider optimization techniques
7. Test with small examples
8. Analyze time complexity
9. Consider space optimization
10. Discuss trade-offs

---

## 19. Cyclic Sort Algorithm

*Algorithmic Techniques*

### Introduction

Cyclic Sort is a pattern used to solve array problems where the array contains numbers in a given range. It's particularly efficient for problems involving arrays containing numbers from 1 to n, as it sorts the array in O(n) time without using extra space.

### Prerequisites & Related Topics

#### Prerequisites

- Arrays (array manipulation and indexing)
- Basic understanding of in-place algorithms

#### Related Topics

- **Builds on**: Arrays, index-value relationship concepts
- **Alternative to**: Hashing (for finding missing/duplicate numbers)
- **Related algorithms**: Sorting (comparison with other sorting methods)

### Pattern Recognition Guide

#### When to Use Cyclic Sort

**Keywords in problem**: "numbers from 1 to n", "missing number", "duplicate number", "in range [1, n]"

**Use Cyclic Sort when you see**:

- Array contains numbers in range 1 to n (or 0 to n-1)
- Need to find missing or duplicate numbers
- O(1) space requirement with O(n) time
- Each number should appear at specific index

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Missing Number | "find missing", "one number missing", "disappeared" | Missing Number, Find Disappeared Numbers |
| Duplicate Number | "find duplicate", "one number repeats" | Find the Duplicate Number |
| Multiple Missing/Duplicates | "find all missing", "find all duplicates" | Find All Duplicates in Array |
| Corrupt Pair | "one missing, one duplicate", "set mismatch" | Set Mismatch |
| First Missing Positive | "first positive missing", "smallest positive" | First Missing Positive |

#### When NOT to Use

- Numbers NOT in a continuous range → use Hashing
- Array contains negative numbers or zeros outside expected range
- Need to preserve original array (cyclic sort modifies in-place)
- Numbers can repeat more than once (except specific duplicate problems)

### Core Concepts

#### Important Terminologies

- **Cyclic Sort**: Algorithm for sorting numbers in range 1 to n
- **In-place Swap**: Exchange elements without extra space
- **Index Matching**: Element value equals index + 1
- **Range Constraint**: Numbers limited to specific range
- **Missing Number**: Value absent from sequence
- **Duplicate Number**: Value appearing multiple times
- **Corruption**: When array violates range property
- **Natural Number**: Positive integers (1 to n)
- **Zero-based**: Array indices start from 0
- **One-based**: Numbers start from 1

#### Properties of Cyclic Sort

1. **Time Efficiency**: O(n) for all cases
2. **Space Efficiency**: O(1) extra space
3. **Stability**: Not stable
4. **In-Place**: Yes
5. **Adaptive**: No
6. **Comparison-Based**: No

#### Time Complexity Analysis

| Operation | Time Complexity | Space Complexity |
| --- | --- | --- |
| Sorting | O(n) | O(1) |
| Finding Duplicate | O(n) | O(1) |
| Finding Missing | O(n) | O(1) |
| Finding Multiple | O(n) | O(1) |
| Corruption Check | O(n) | O(1) |

### Implementation Patterns

#### 1. Basic Cyclic Sort

**Pseudocode:**

```
1. Start at index i = 0
2. While i < array length:
   a. Calculate correct position: nums[i] - 1
   b. If nums[i] is in valid range AND nums[i] != nums[correct_pos]:
      - Swap nums[i] with nums[correct_pos]
   c. Else: move to next index (i++)
3. Each number ends up at index (value - 1)
```

```java
public void cyclicSort(int[] nums) {
    int i = 0;
    while (i < nums.length) {
        int correctPos = nums[i] - 1;
        if (nums[i] > 0 && nums[i] <= nums.length && nums[i] != nums[correctPos]) {
            int temp = nums[i]; nums[i] = nums[correctPos]; nums[correctPos] = temp;
        } else i++;
    }
}
```

#### 2. Find Missing Number

**Pseudocode:**

```
1. Apply cyclic sort: place each number at its correct index
2. After sorting, scan array:
   a. For each index i: if nums[i] != i, return i
3. If all positions correct, missing number is n (array length)
```

```java
public int missingNumber(int[] nums) {
    int i = 0;
    while (i < nums.length) {
        if (nums[i] < nums.length && nums[i] != nums[nums[i]])
            { int t = nums[i]; nums[i] = nums[t]; nums[t] = t; }
        else i++;
    }
    for (i = 0; i < nums.length; i++) if (nums[i] != i) return i;
    return nums.length;
}
```

#### 3. Find Duplicate Number

**Pseudocode:**

```
1. Start at index i = 0
2. While i < array length:
   a. If nums[i] != i + 1:
      - Calculate correct position = nums[i] - 1
      - If nums[i] != nums[correct_pos]: swap them
      - Else: found duplicate, return nums[i]
   b. Else: move to next index (i++)
3. Return -1 if no duplicate found
```

```java
public int findDuplicate(int[] nums) {
    int i = 0;
    while (i < nums.length) {
        if (nums[i] != i + 1) {
            int correct = nums[i] - 1;
            if (nums[i] != nums[correct]) { int t = nums[i]; nums[i] = nums[correct]; nums[correct] = t; }
            else return nums[i];
        } else i++;
    }
    return -1;
}
```

#### 4. Find All Missing Numbers

**Pseudocode:**

```
1. Apply cyclic sort to place numbers at correct positions
2. Create empty list for missing numbers
3. Scan array: for each index i:
   a. If nums[i] != i + 1: add (i + 1) to missing list
4. Return missing numbers list
```

```java
public List<Integer> findDisappearedNumbers(int[] nums) {
    int i = 0;
    while (i < nums.length) {
        int correct = nums[i] - 1;
        if (nums[i] != nums[correct]) { int t = nums[i]; nums[i] = nums[correct]; nums[correct] = t; }
        else i++;
    }
    List<Integer> missing = new ArrayList<>();
    for (i = 0; i < nums.length; i++) if (nums[i] != i + 1) missing.add(i + 1);
    return missing;
}
```

#### 5. Find First Missing Positive

**Pseudocode:**

```
1. Apply cyclic sort (only for positive numbers in range 1 to n):
   a. If 0 < nums[i] <= n AND nums[i] != nums[correct_pos]: swap
2. Scan array: for each index i:
   a. If nums[i] != i + 1: return i + 1 (first missing positive)
3. If all positions correct, return n + 1
```

```java
public int firstMissingPositive(int[] nums) {
    int i = 0;
    while (i < nums.length) {
        int correct = nums[i] - 1;
        if (nums[i] > 0 && nums[i] <= nums.length && nums[i] != nums[correct]) {
            int t = nums[i]; nums[i] = nums[correct]; nums[correct] = t;
        } else i++;
    }
    for (i = 0; i < nums.length; i++) if (nums[i] != i + 1) return i + 1;
    return nums.length + 1;
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `int t = a[i]; a[i] = a[j]; a[j] = t;` | The manual swap cyclic sort is built on — there's no array-swap method on primitive arrays |
| `Collections.swap(list, i, j)` | Built-in swap, but only if working with a `List<Integer>` instead of `int[]` |
| `arr.length` | Used constantly as both the array size and the expected value range (1 to n) |

### Common Techniques

#### 1. Index Mapping

**Pseudocode:**

```
1. For each index i:
   a. While nums[i] != i + 1 AND nums[i] is in valid range:
      - Calculate correct position = nums[i] - 1
      - If nums[i] != nums[correct_pos]: swap them
      - Else: break (duplicate detected)
```

```java
public void indexMappingSort(int[] nums) {
    for (int i = 0; i < nums.length; i++) {
        while (nums[i] != i + 1 && nums[i] >= 1 && nums[i] <= nums.length) {
            int correct = nums[i] - 1;
            if (nums[i] != nums[correct]) { int t = nums[i]; nums[i] = nums[correct]; nums[correct] = t; }
            else break;
        }
    }
}
```

#### 2. Corruption Detection

**Pseudocode:**

```
Find duplicate and missing number:
1. Apply cyclic sort to place numbers at correct positions
2. Scan array: for each index i:
   a. If nums[i] != i + 1:
      - Duplicate = nums[i] (number at wrong position)
      - Missing = i + 1 (number that should be here)
      - Return [duplicate, missing]
```

```java
public int[] findCorruptPair(int[] nums) {
    int i = 0;
    while (i < nums.length) {
        int correct = nums[i] - 1;
        if (nums[i] != nums[correct]) { int t = nums[i]; nums[i] = nums[correct]; nums[correct] = t; }
        else i++;
    }
    for (i = 0; i < nums.length; i++) {
        if (nums[i] != i + 1) return new int[]{nums[i], i + 1};
    }
    return new int[]{-1, -1};
}
```

### Edge Cases to Consider

1. Empty array
2. Single element array
3. All elements same
4. Already sorted array
5. Reverse sorted array
6. Array with duplicates
7. Array with missing numbers
8. Numbers out of range
9. Negative numbers
10. Maximum value scenarios

### Common Pitfalls

1. Infinite loop in swapping
2. Not handling duplicates
3. Off-by-one errors
4. Not checking array bounds
5. Incorrect position calculation
6. Modifying input when not allowed
7. Not handling out-of-range values
8. Incorrect range assumptions

### Practice Problems by Difficulty

#### Easy

1. Missing Number (LC #268)
2. Find All Numbers Disappeared in an Array (LC #448)
3. Set Mismatch (LC #645)

#### Medium

1. Find the Duplicate Number (LC #287)
2. Find All Duplicates in an Array (LC #442)
3. First Missing Positive (LC #41)

#### Hard

1. Couples Holding Hands (LC #765)
2. First Missing Positive (LC #41)
3. N-Queens (LC #51)

### Real-World Applications

1. **Error Detection**:
  - Finding corrupted data
  - Validating sequences
2. **Data Validation**:
  - Checking completeness
  - Identifying duplicates
3. **Resource Management**:
  - Memory allocation
  - Process scheduling
4. **Database Systems**:
  - Record deduplication
  - Data integrity checks
5. **Network Protocols**:
  - Packet sequence validation
  - Missing packet detection

### Advanced Topics

1. **Variants of Cyclic Sort**:
  - Multi-range sort
  - Negative number handling
2. **Optimization Techniques**:
  - Cache efficiency
  - Branch reduction
3. **Related Algorithms**:
  - Counting sort
  - Radix sort
4. **Applications in Other Algorithms**:
  - Graph cycle detection
  - Linked list cycle finding

### FAQ Section

**Q: When should I use cyclic sort?** A: Use cyclic sort when: (1) Array contains numbers in range [1, n] or [0, n-1], (2) You need O(1) space, (3) Problem asks for missing/duplicate numbers. Keywords: "numbers in range 1 to n", "missing number", "duplicate in array".

**Q: What's the key insight of cyclic sort?** A: Each number should be at its "correct" index (number i at index i-1, or number i at index i). Swap each number to its correct position. After sorting, any number at wrong position reveals the missing/duplicate.

**Q: How do I handle duplicates in cyclic sort?** A: When swapping, if the number at the target position equals the current number, it's a duplicate - skip the swap and move to the next index. The duplicate will be detected when we find misplaced elements.

**Q: What's the time complexity of cyclic sort?** A: O(n). Although there's a nested while loop, each number is swapped at most once to its correct position. Total swaps ≤ n, so overall O(n) despite the nested loop appearance.

**Q: Can cyclic sort work for numbers outside [1,n] range?** A: Partially. For finding first missing positive, ignore numbers ≤ 0 or > n (they can't be the answer). Place valid numbers at correct positions. First position with wrong number gives the answer.

### Interview Tips

1. Identify range constraints
2. Consider space requirements
3. Handle edge cases explicitly
4. Draw array state changes
5. Test with small examples
6. Consider optimization opportunities
7. Discuss time/space trade-offs
8. Handle invalid inputs
9. Consider follow-up questions
10. Think about scalability

---

## 20. Bit Manipulation Techniques

*Algorithmic Techniques*

### Introduction

Bit manipulation involves working with individual bits in numbers. It's essential for optimizing space usage, performing fast arithmetic operations, and solving various algorithmic problems efficiently.

#### Number Systems

A number system is a way of representing numbers; computers work internally in the **binary (base-2) system**, using only the digits 0 and 1. To convert a decimal number to binary, repeatedly divide by 2 until the quotient is 0, then read the remainders in reverse order — e.g., decimal `14` becomes `1110` in binary.

### Prerequisites & Related Topics

#### Prerequisites

- Binary number system (base-2 representation)
- Basic programming concepts (integers, operators)
- Understanding of signed vs unsigned integers

#### Related Topics

- **Builds on**: Math (number theory basics)
- **Used in**: Dynamic Programming (bitmask DP), Backtracking (subset generation)
- **Optimizes**: Arrays operations, space-efficient data storage

### Pattern Recognition Guide

#### When to Use Bit Manipulation

**Keywords in problem**: "binary", "bits", "XOR", "single number", "power of two", "bitmask"

**Use Bit Manipulation when you see**:

- Problems involving binary representations
- Finding unique elements (XOR properties)
- Subset generation with bitmasks
- Space optimization (flags, states)
- Problems with exactly two states per element

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| XOR Properties | "single number", "appears once", "missing number" | Single Number, Missing Number |
| Power of Two | "power of 2", "binary representation", "count 1s" | Power of Two, Number of 1 Bits |
| Bitmask DP | "subset states", "visit states", "all combinations" | Traveling Salesman, Subsets |
| Bit Flags | "toggle", "on/off", "binary states" | Counting Bits, Reverse Bits |
| Fast Operations | "multiply by 2", "divide by 2", "modulo 2" | Any arithmetic optimization |

#### When NOT to Use

- Working with floating-point numbers
- Problem doesn't involve discrete/binary states
- Simpler arithmetic solution exists
- Language doesn't handle bit operations well for large integers

### Core Concepts

#### Important Terminologies

- **Bit**: Binary digit (0 or 1)
- **Bitwise AND (&)**: 1 if both bits are 1
- **Bitwise OR (|)**: 1 if either bit is 1
- **Bitwise XOR (^)**: 1 if bits are different
- **Bitwise NOT (~)**: Inverts all bits
- **Left Shift (<<)**: Shifts bits left
- **Right Shift (>>)**: Shifts bits right
- **Bit Mask**: Pattern for selecting bits
- **Set Bit**: Bit with value 1
- **Clear Bit**: Bit with value 0

#### Basic Operations

| Operation | Description | Example |
| --- | --- | --- |
| AND (&) | Both 1 | 1100 & 1010 = 1000 |
| OR (\|) | Either 1 | 1100 \| 1010 = 1110 |
| XOR (^) | Different | 1100 ^ 1010 = 0110 |
| NOT (~) | Invert | ~1100 = 0011 |
| Left Shift | Multiply by 2 | 0011 << 1 = 0110 |
| Right Shift | Divide by 2 | 0110 >> 1 = 0011 |

#### Bitwise Operator Properties

| Operator | Property |
| --- | --- |
| AND | `A & 1` = A's last bit; `A & 0 = 0`; `A & A = A` |
| OR | `A \| 0 = A`; `A \| A = A` |
| XOR | `A ^ 0 = A`; `A ^ A = 0` |

#### Time Complexity Analysis

| Operation | Time Complexity |
| --- | --- |
| Basic Operations | O(1) |
| Counting Bits | O(1) or O(k)* |
| Bit Traversal | O(log n) |
| Power of 2 Check | O(1) |
| Subset Generation | O(2^n) |

*k = number of set bits (for Brian Kernighan's algorithm)

### Implementation Patterns

#### 1. Basic Bit Operations

**Pseudocode:**

```
1. Get bit at position i: shift num right by i, AND with 1
2. Set bit at position i: OR num with (1 shifted left by i)
3. Clear bit at position i: AND num with NOT(1 shifted left by i)
4. Update bit at position i: clear bit first, then OR with (value shifted left by i)
```

```java
// Basic Bit Operations
public int getBit(int num, int i) { return (num >> i) & 1; }
public int setBit(int num, int i) { return num | (1 << i); }
public int clearBit(int num, int i) { return num & ~(1 << i); }
```

#### 2. Counting Set Bits

**Pseudocode:**

```
Brian Kernighan's Algorithm:
1. Initialize count = 0
2. While n is not zero:
   a. n = n AND (n - 1)  // This clears the rightmost set bit
   b. Increment count
3. Return count
(Each iteration removes exactly one set bit)
```

```java
public int countSetBits(int n) {
    int count = 0;
    while (n != 0) {
        n &= (n - 1);
        count++;
    }
    return count;
}
```

#### 3. Power of Two

**Pseudocode:**

```
Check if power of 2:
1. A power of 2 has exactly one bit set (e.g., 8 = 1000)
2. n - 1 flips all bits after that single bit (e.g., 7 = 0111)
3. n AND (n - 1) will be 0 only for powers of 2
4. Return: n > 0 AND (n AND (n - 1)) == 0
```

```java
public boolean isPowerOfTwo(int n) {
    return n > 0 && (n & (n - 1)) == 0;
}
```

#### 4. Subset Generation

**Pseudocode:**

```
1. For i from 0 to 2^n - 1 (each i represents a subset):
   a. Create empty subset
   b. For j from 0 to n-1:
      - If bit j is set in i (i AND (1 << j) is non-zero):
        Add nums[j] to subset
   c. Add subset to results
2. Return all subsets
(Each bit position decides include/exclude for that element)
```

```java
public List<List<Integer>> subsets(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    int n = nums.length;
    for (int i = 0; i < (1 << n); i++) {
        List<Integer> subset = new ArrayList<>();
        for (int j = 0; j < n; j++)
            if ((i & (1 << j)) != 0) subset.add(nums[j]);
        result.add(subset);
    }
    return result;
}
```

#### 5. Bit Manipulation Tricks

**Pseudocode:**

```
Common tricks:
- Check if even: (n AND 1) == 0
- Multiply by 2: n << 1 (left shift)
- Divide by 2: n >> 1 (right shift)
- Clear rightmost set bit: n AND (n - 1)
- Get rightmost set bit: n AND (-n)
- Swap without temp: a ^= b; b ^= a; a ^= b
```

```java
// Bit Manipulation Tricks
boolean isEven(int n) { return (n & 1) == 0; }
int multiplyBy2(int n) { return n << 1; }
int divideBy2(int n) { return n >> 1; }
int clearRightmostSetBit(int n) { return n & (n - 1); }
int getRightmostSetBit(int n) { return n & (-n); }
void swap(int[] arr, int i, int j) { arr[i] ^= arr[j]; arr[j] ^= arr[i]; arr[i] ^= arr[j]; }
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `Integer.bitCount(n)` | Number of set bits (population count) |
| `Integer.toBinaryString(n)` | Binary representation as a string, for debugging |
| `Integer.numberOfTrailingZeros(n)` | Index of the lowest set bit |
| `Integer.numberOfLeadingZeros(n)` | Leading zero count — useful for finding the highest set bit |
| `Integer.highestOneBit(n)` | Isolates the most significant set bit |
| `Long.bitCount(n)` / `toBinaryString(n)` | Same operations, 64-bit |

### Common Techniques

#### 1. XOR Properties

**Pseudocode:**

```
Find single number (all others appear twice):
1. Initialize result = 0
2. For each number in array:
   a. result = result XOR number
3. Return result
(XOR properties: a^a=0, a^0=a, commutative - pairs cancel out)
```

```java
public int singleNumber(int[] nums) {
    int result = 0;
    for (int num : nums) result ^= num;
    return result;
}
```

#### 2. Bit Masking

**Pseudocode:**

```
- Create mask with n rightmost 1s: (1 << n) - 1
- Clear rightmost n bits: x AND (-1 << n)
- Clear bits from MSB to position i: x AND ((1 << i) - 1)
- Extract bits: x AND mask
```

```java
// Bit Masking Operations
int createMask(int n) { return (1 << n) - 1; }
int clearRightmostBits(int x, int n) { return x & (-1 << n); }
int clearMsbToI(int x, int i) { return x & ((1 << i) - 1); }
```

#### 3. Single Number II (Element Appearing Once, Rest Thrice)

Given an array where every element appears exactly three times except one which appears once, find that element.

**Observation:** For each bit position, count how many numbers have that bit set. If the count is a multiple of 3, the unique element's bit is 0; if the count is one more than a multiple of 3, the bit is 1.

```
function findSingleThrice(A):
    ans = 0
    for bit from 0 to 31:
        count = 0
        for element in A:
            if ((element >> bit) & 1) > 0:
                count += 1
        if count % 3 == 1:
            ans = ans | (1 << bit)
    return ans
```

```java
public int singleNumberII(int[] nums) {
    int ans = 0;
    for (int bit = 0; bit < 32; bit++) {
        int count = 0;
        for (int num : nums) {
            if (((num >> bit) & 1) != 0) count++;
        }
        if (count % 3 == 1) ans |= (1 << bit);
    }
    return ans;
}
```

**Time Complexity:** O(32N) ≈ O(N) **Space Complexity:** O(1)

#### 4. Two Single Numbers (Two Elements Appear Once, Rest Twice)

Given an array where every element appears exactly twice except two elements which appear once, find both.

**Observation:** XOR-ing all elements cancels every pair, leaving X ^ Y (the XOR of the two unique elements). Find any set bit in that result — the two unique elements must differ at that bit. Partition the array by whether that bit is set, and XOR each partition separately to isolate X and Y.

```java
public int[] twoSingleNumbers(int[] nums) {
    int xorAll = 0;
    for (int num : nums) xorAll ^= num;

    int setBit = 0;
    for (int i = 0; i < 32; i++) {
        if (((xorAll >> i) & 1) != 0) {
            setBit = i;
            break;
        }
    }

    int x = 0, y = 0;
    for (int num : nums) {
        if (((num >> setBit) & 1) != 0) x ^= num;
        else y ^= num;
    }
    return new int[]{x, y};
}
```

**Time Complexity:** O(N) **Space Complexity:** O(1)

### Edge Cases to Consider

1. Zero input
2. Negative numbers
3. Integer overflow
4. All bits set
5. All bits clear
6. Alternating bits
7. Single bit set
8. Maximum integer
9. Minimum integer
10. Power of two values

### Common Pitfalls

1. Sign bit handling
2. Integer overflow
3. Negative shifts
4. Language-specific behavior
5. Operator precedence
6. Unsigned vs signed
7. Off-by-one errors
8. Assuming 32/64 bits

### Practice Problems by Difficulty

#### Easy

1. Single Number (LC #136)
2. Number of 1 Bits (LC #191)
3. Power of Two (LC #231)

#### Medium

1. Single Number III (LC #260)
2. Counting Bits (LC #338)
3. Subsets (LC #78)
4. Reverse Bits (LC #190)

#### Hard

1. Maximum XOR of Two Numbers in an Array (LC #421)
2. Minimum Number of Flips to Convert Binary Matrix to Zero Matrix (LC #1284)
3. Find XOR Sum of All Pairs Bitwise AND (LC #1835)

### Real-World Applications

1. **Low-Level Programming**:
  - Device drivers
  - Hardware interfaces
2. **Network Programming**:
  - IP address manipulation
  - Network masks
3. **Graphics Programming**:
  - Color manipulation
  - Pixel operations
4. **Cryptography**:
  - Hash functions
  - Encryption
5. **Data Compression**:
  - Run-length encoding
  - Huffman coding
6. **Performance Optimization**:
  - Fast arithmetic
  - Memory efficiency

### Advanced Topics

1. **Advanced Bit Techniques**:
  - Gray code
  - Hamming distance
2. **Bit-Level Parallelism**:
  - SIMD operations
  - Parallel bit counting
3. **Error Detection/Correction**:
  - Parity bits
  - Hamming codes
4. **Specialized Algorithms**:
  - Population count
  - Bit reversal
5. **Hardware Aspects**:
  - CPU flags
  - Cache alignment

### FAQ Section

**Q: How do I check if a number is a power of 2?** A: Use `n > 0 && (n & (n-1)) == 0`. Powers of 2 have exactly one bit set. Subtracting 1 flips all bits after that bit, so AND gives 0. Example: 8 (1000) & 7 (0111) = 0.

**Q: What does n & (n-1) do?** A: It clears the rightmost set bit. This is useful for counting set bits (Brian Kernighan's algorithm: count how many times you can do this before n becomes 0).

**Q: How do I get/set/clear a specific bit?** A: Get bit i: `(n >> i) & 1`. Set bit i: `n | (1 << i)`. Clear bit i: `n & ~(1 << i)`. Toggle bit i: `n ^ (1 << i)`. These are the fundamental operations for bit manipulation.

**Q: When should I use bit manipulation in interviews?** A: For problems involving: subsets (2^n possibilities), single number among duplicates (XOR), checking powers of 2, compact state representation, or when the problem explicitly involves binary/bits.

**Q: How does XOR help find the single number?** A: XOR properties: a^a=0, a^0=a, XOR is commutative and associative. If all numbers appear twice except one, XOR all of them - pairs cancel out (a^a=0), leaving the single number.

### Interview Tips

1. Draw bit patterns
2. Test with small numbers
3. Consider edge cases
4. Use built-in functions
5. Explain bit operations
6. Consider optimization
7. Handle negative numbers
8. Test boundary conditions
9. Consider portability
10. Think about scalability

---

## 21. Mathematical Algorithms and Concepts

*Algorithmic Techniques*

### Introduction

Mathematical algorithms form the foundation of many computer science problems. Understanding these concepts is crucial for solving problems efficiently and handling numerical computations correctly.

### Prerequisites & Related Topics

#### Prerequisites

- Basic arithmetic operations
- Understanding of number systems (decimal, binary)
- Basic algebra concepts

#### Related Topics

- **Builds on**: Fundamental mathematics
- **Used in**: Dynamic Programming (combinatorics, recurrences), Bit Manipulation (binary operations)
- **Supports**: Hashing (modular arithmetic), Graph (shortest paths)

### Pattern Recognition Guide

#### When to Use Mathematical Approaches

**Keywords in problem**: "prime", "factorial", "GCD", "LCM", "modulo", "combinations", "power"

**Use Math techniques when you see**:

- Number theory problems (primes, divisors, GCD)
- Combinatorics (permutations, combinations)
- Modular arithmetic (large numbers, cryptography)
- Geometric calculations
- Probability or expected value

#### Problem Indicators

| Pattern | Keywords/Clues | Example Problems |
| --- | --- | --- |
| Prime Numbers | "prime", "sieve", "factorization" | Count Primes, Prime Factorization |
| GCD/LCM | "greatest common", "least common", "simplify fraction" | GCD of Strings, Fraction to Decimal |
| Modular Arithmetic | "mod 10^9+7", "large numbers", "overflow" | Pow(x,n), Super Pow |
| Combinatorics | "number of ways", "combinations", "arrangements" | Unique Paths, Pascal's Triangle |
| Geometry | "distance", "area", "points on line", "rectangle" | Max Points on Line, Rectangle Area |
| Sequences | "fibonacci", "arithmetic/geometric", "pattern" | Fibonacci Number, Nth Digit |

#### When NOT to Use

- Problem can be solved with simpler data structures
- No clear mathematical pattern or formula
- Input involves non-numeric relationships → consider Graph or String

#### Common Math Optimizations

- **Fast exponentiation**: O(log n) instead of O(n)
- **Sieve of Eratosthenes**: Find all primes up to n efficiently
- **Euclidean algorithm**: GCD in O(log min(a,b))
- **Modular inverse**: For division under modulo

### Core Concepts

#### Important Terminologies

- **GCD**: Greatest Common Divisor
- **LCM**: Least Common Multiple
- **Prime Number**: Number divisible only by 1 and itself
- **Modulo**: Remainder after division
- **Factorial**: Product of all positive integers ≤ n
- **Fibonacci**: Sequence where each number is sum of previous two
- **Permutation**: Arrangement of items
- **Combination**: Selection of items
- **Exponentiation**: Power operation
- **Divisor**: Number that divides another number exactly

#### Mathematical Properties

1. **Number Theory**:
  - Divisibility rules
  - Prime factorization
  - Modular arithmetic
2. **Combinatorics**:
  - Permutations
  - Combinations
  - Pascal's triangle
3. **Series and Sequences**:
  - Arithmetic
  - Geometric
  - Fibonacci

#### Time Complexity Analysis

| Operation | Time Complexity | Space Complexity |
| --- | --- | --- |
| GCD (Euclidean) | O(log min(a,b)) | O(1) |
| Prime Check | O(√n) | O(1) |
| Sieve of Eratosthenes | O(n log log n) | O(n) |
| Fast Exponentiation | O(log n) | O(1) |
| Prime Factorization | O(√n) | O(log n) |
| Factorial | O(n) | O(1) |
| Fibonacci (Matrix) | O(log n) | O(1) |

### Implementation Patterns

#### 1. GCD and LCM

**Pseudocode:**

```
GCD (Euclidean Algorithm):
1. While b != 0:
   a. temp = b
   b. b = a mod b
   c. a = temp
2. Return a

LCM: return |a × b| / gcd(a, b)
```

```java
public int gcd(int a, int b) {
    while (b != 0) {
        int temp = b;
        b = a % b;
        a = temp;
    }
    return a;
}
public int lcm(int a, int b) {
    return Math.abs(a * b) / gcd(a, b);
}
```

#### 2. Prime Numbers

**Pseudocode:**

```
Is Prime:
1. If n < 2: return false
2. For i from 2 to sqrt(n):
   If n mod i == 0: return false
3. Return true

Sieve of Eratosthenes (all primes up to n):
1. Create boolean array sieve[0..n] = true
2. Set sieve[0] = sieve[1] = false
3. For i from 2 to sqrt(n):
   If sieve[i]: mark all multiples i², i²+i, i²+2i... as false
4. Return indices where sieve[i] is true
```

```java
public boolean isPrime(int n) {
    if (n < 2) return false;
    for (int i = 2; i <= Math.sqrt(n); i++)
        if (n % i == 0) return false;
    return true;
}
public List<Integer> sieveOfEratosthenes(int n) {
    boolean[] sieve = new boolean[n + 1];
    Arrays.fill(sieve, true);
    sieve[0] = sieve[1] = false;
    for (int i = 2; i * i <= n; i++)
        if (sieve[i])
            for (int j = i * i; j <= n; j += i) sieve[j] = false;
    List<Integer> primes = new ArrayList<>();
    for (int i = 2; i <= n; i++) if (sieve[i]) primes.add(i);
    return primes;
}
```

**Pseudocode (Prime Factorization):**

```
1. Initialize empty factors list
2. Start with divisor d = 2
3. While n > 1:
   a. While n mod d == 0: add d to factors, n = n / d
   b. d++
   c. If d² > n and n > 1: add n to factors, break
4. Return factors
```

```java
public List<Integer> primeFactors(int n) {
    List<Integer> factors = new ArrayList<>();
    for (int d = 2; d * d <= n; d++) {
        while (n % d == 0) { factors.add(d); n /= d; }
    }
    if (n > 1) factors.add(n);
    return factors;
}
```

#### 3. Fast Exponentiation

**Pseudocode:**

```
Power(base, exp, mod):
1. result = 1, base = base mod modulus
2. While exp > 0:
   a. If exp is odd: result = (result × base) mod modulus
   b. base = (base × base) mod modulus
   c. exp = exp / 2 (integer division)
3. Return result
(Uses: x^n = (x^(n/2))² if even, x × x^(n-1) if odd)
```

```java
public long powerMod(long base, long exp, long mod) {
    long result = 1;
    base %= mod;
    while (exp > 0) {
        if ((exp & 1) == 1) result = (result * base) % mod;
        base = (base * base) % mod;
        exp >>= 1;
    }
    return result;
}
```

**Pseudocode (Matrix Exponentiation):**

```
1. If n == 0: return identity matrix
2. If n == 1: return matrix
3. half = matrix_power(matrix, n/2)
4. If n is even: return half × half
5. Else: return matrix × half × half
```

```java
public long[][] matrixPower(long[][] matrix, int n, long mod) {
    int size = matrix.length;
    long[][] result = new long[size][size];
    for (int i = 0; i < size; i++) result[i][i] = 1; // Identity matrix
    while (n > 0) {
        if ((n & 1) == 1) result = matrixMultiply(result, matrix, mod);
        matrix = matrixMultiply(matrix, matrix, mod);
        n >>= 1;
    }
    return result;
}
private long[][] matrixMultiply(long[][] A, long[][] B, long mod) {
    int n = A.length;
    long[][] result = new long[n][n];
    for (int i = 0; i < n; i++)
        for (int j = 0; j < n; j++)
            for (int k = 0; k < n; k++)
                result[i][j] = (result[i][j] + A[i][k] * B[k][j]) % mod;
    return result;
}
```

#### 4. Combinatorics

**Pseudocode:**

```
Factorial(n): return 1 × 2 × 3 × ... × n

Permutations P(n,r) = n! / (n-r)!

Combinations C(n,r):
1. r = min(r, n-r)  // optimization
2. numerator = n × (n-1) × ... × (n-r+1)
3. denominator = r!
4. Return numerator / denominator

Pascal's Triangle row i: C(i,0), C(i,1), ..., C(i,i)
```

```java
public long factorial(int n) {
    long result = 1;
    for (int i = 2; i <= n; i++) result *= i;
    return result;
}
public long permutations(int n, int r) { return factorial(n) / factorial(n - r); }
public long combinations(int n, int r) {
    r = Math.min(r, n - r);
    long num = 1, den = 1;
    for (int i = 0; i < r; i++) { num *= (n - i); den *= (i + 1); }
    return num / den;
}
public List<List<Integer>> pascalTriangle(int n) {
    List<List<Integer>> triangle = new ArrayList<>();
    for (int i = 0; i < n; i++) {
        List<Integer> row = new ArrayList<>();
        for (int j = 0; j <= i; j++)
            row.add(j == 0 || j == i ? 1 : triangle.get(i-1).get(j-1) + triangle.get(i-1).get(j));
        triangle.add(row);
    }
    return triangle;
}
```

#### 5. Number Theory Utilities

**Pseudocode:**

```
Euler's Totient φ(n) - count of numbers coprime to n:
1. result = n
2. For each prime factor p of n:
   result = result - result/p
3. Return result

Modular Inverse (a^(-1) mod m):
Use Extended Euclidean: find x where ax + my = gcd(a,m)
If gcd = 1, x mod m is the inverse
```

```java
public int eulerTotient(int n) {
    int result = n;
    for (int i = 2; i * i <= n; i++) {
        if (n % i == 0) {
            while (n % i == 0) n /= i;
            result -= result / i;
        }
    }
    if (n > 1) result -= result / n;
    return result;
}
public long modularInverse(long a, long m) {
    long[] ext = extendedGcd(a, m);
    if (ext[0] != 1) throw new RuntimeException("Inverse doesn't exist");
    return (ext[1] % m + m) % m;
}
private long[] extendedGcd(long a, long b) {
    if (a == 0) return new long[]{b, 0, 1};
    long[] res = extendedGcd(b % a, a);
    return new long[]{res[0], res[2] - (b / a) * res[1], res[1]};
}
```

### Common Java Methods

| Method | What it does |
| --- | --- |
| `Math.max(a, b)` / `min(a, b)` | Larger/smaller of two values (overloaded for int, long, double) |
| `Math.abs(x)` | Absolute value |
| `Math.pow(base, exp)` | Exponentiation — returns a `double`, so cast/round for integer results |
| `Math.sqrt(x)` | Square root as a `double` |
| `Math.floor(x)` / `ceil(x)` / `round(x)` | Round down / up / to nearest |
| `Math.floorMod(a, b)` | Modulo that stays non-negative for negative `a`, unlike `%` |
| `BigInteger` | Arbitrary-precision integers when values overflow `long`; has its own `gcd()`, `modPow()`, `multiply()` |

### Common Techniques

#### 1. Modular Arithmetic Properties

#### 2. Chinese Remainder Theorem

**Pseudocode:**

```
Solve: x ≡ r₁ (mod m₁), x ≡ r₂ (mod m₂), ...
1. Compute M = product of all moduli
2. For each equation i:
   a. Mᵢ = M / mᵢ
   b. yᵢ = modular_inverse(Mᵢ, mᵢ)
   c. x += rᵢ × Mᵢ × yᵢ
3. Return x mod M
```

```java
public long chineseRemainder(int[] remainders, int[] moduli) {
    long product = 1, total = 0;
    for (int m : moduli) product *= m;
    for (int i = 0; i < remainders.length; i++) {
        long p = product / moduli[i];
        total += remainders[i] * modularInverse(p, moduli[i]) * p;
    }
    return total % product;
}
```

### Edge Cases to Consider

1. Zero input
2. Negative numbers
3. Large numbers (overflow)
4. Prime numbers
5. Perfect squares
6. Power of two
7. Integer limits
8. Floating point precision
9. Division by zero
10. Modulo with negative numbers

### Common Pitfalls

1. Integer overflow
2. Division by zero
3. Floating point precision
4. Negative number handling
5. Modulo sign issues
6. Large number computation
7. Recursive depth
8. Memory constraints

### Practice Problems by Difficulty

#### Easy

1. Count Primes (LC #204)
2. Power of Three (LC #326)
3. Fibonacci Number (LC #509)

#### Medium

1. Pow(x, n) (LC #50)
2. Unique Paths (LC #62)
3. Fraction to Recurring Decimal (LC #166)
4. Basic Calculator II (LC #227)

#### Hard

1. Basic Calculator (LC #224)
2. Max Points on a Line (LC #149)
3. Number of Digit One (LC #233)

### Real-World Applications

1. **Cryptography**:
  - RSA algorithm
  - Prime factorization
2. **Financial Systems**:
  - Interest calculations
  - Currency conversion
3. **Graphics**:
  - Geometric computations
  - Transformations
4. **Scientific Computing**:
  - Numerical methods
  - Statistical analysis
5. **Game Development**:
  - Physics calculations
  - Probability systems
6. **Data Analysis**:
  - Statistical computations
  - Trend analysis

### Advanced Topics

1. **Number Theory**:
  - Euler's totient
  - Quadratic residues
2. **Combinatorics**:
  - Burnside's lemma
  - Inclusion-exclusion
3. **Linear Algebra**:
  - Matrix operations
  - Eigenvalues
4. **Probability**:
  - Expected value
  - Variance
5. **Numerical Methods**:
  - Newton's method
  - Numerical integration

### FAQ Section

**Q: How do I handle integer overflow in math problems?** A: (1) Use modular arithmetic: `(a * b) % MOD`, (2) Use larger data types (long long in C++, BigInteger in Java), (3) Check before operations: if `a > MAX/b` then `a*b` will overflow, (4) Rearrange formula to avoid large intermediates.

**Q: When should I use modular arithmetic?** A: When the problem says "return answer modulo 10^9+7" (or similar). Apply mod after each operation: `(a + b) % MOD`, `(a * b) % MOD`. For division, use modular inverse instead of direct division.

**Q: How do I find GCD of two numbers quickly?** A: Use Euclidean algorithm: `gcd(a, b) = gcd(b, a % b)`, base case `gcd(a, 0) = a`. Time complexity: O(log(min(a,b))). LCM can be found as `lcm(a, b) = (a * b) / gcd(a, b)`.

**Q: How do I check if a number is prime efficiently?** A: Check divisibility only up to √n. For multiple queries, use Sieve of Eratosthenes to precompute all primes up to n in O(n log log n). For very large numbers, use Miller-Rabin primality test.

**Q: What is fast exponentiation and when do I use it?** A: Compute a^n in O(log n) by squaring: if n is even, a^n = (a^(n/2))^2; if odd, a^n = a * a^(n-1). Use for large exponents, especially with modular arithmetic (modular exponentiation).

### Interview Tips

1. Verify input constraints
2. Consider edge cases
3. Handle overflow
4. Use built-in functions wisely
5. Consider optimization
6. Test with examples
7. Explain mathematical intuition
8. Consider space-time trade-offs
9. Handle precision issues
10. Think about scalability