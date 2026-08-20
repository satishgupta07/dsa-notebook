# 02. String

## Key Concepts

- Strings in Java are **immutable** — use `StringBuilder` for mutations
- `char[]` conversion: `s.toCharArray()`
- Common methods: `charAt()`, `substring()`, `indexOf()`, `split()`, `trim()`

## When to Use

- Character frequency counting → HashMap or `int[26]`
- Palindrome checks → two pointers
- Anagram checks → sorted strings or frequency map

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Valid Palindrome | LC 125 | Easy | [Q01_ValidPalindrome.java](Q01_ValidPalindrome.java) |
| 2 | Reverse Words in a String | LC 151 | Medium | [Q02_ReverseWords.java](Q02_ReverseWords.java) |
| 3 | String Compression | LC 443 | Medium | [Q03_StringCompression.java](Q03_StringCompression.java) |
| 4 | Valid Anagram | LC 242 | Easy | [Q04_ValidAnagram.java](Q04_ValidAnagram.java) |
| 5 | Longest Common Prefix | LC 14 | Easy | [Q05_LongestCommonPrefix.java](Q05_LongestCommonPrefix.java) |

## Reference

[DSA-Java-Revision-Guide.md § 2. String Algorithms and Techniques](../../DSA-Java-Revision-Guide.md#2-string-algorithms-and-techniques)
