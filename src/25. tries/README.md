# 25. Tries (Prefix Trees)

A tree where each path from root to a terminal node spells out a string.
Nodes typically have one child per alphabet letter (often `Node[26]` for
lowercase English).

## Strengths

- **Prefix queries** in O(L) regardless of dictionary size
- **Autocomplete** — once you reach the prefix node, DFS to enumerate words
- **Spell-checking with wildcards / edit distance**
- **Word puzzles** (Boggle, Word Search II, Crossword)

## Weakness

Memory: a trie with N words of average length L can use O(N * L) nodes
in the worst case. Compressed (radix) tries trade some implementation
complexity for better space.

## Java skeleton

```java
class Node {
    Node[] children = new Node[26];
    boolean isWord;
}
```

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Implement Trie | LC 208 | Medium | [Q01_Trie.java](Q01_Trie.java) |
| 2 | Design Add & Search Words (with `.` wildcard) | LC 211 | Medium | [Q02_WordDictionary.java](Q02_WordDictionary.java) |

## Reference

[DSA-Java-Revision-Guide.md § 8. Trie (Prefix Tree) Data Structure](../../DSA-Java-Revision-Guide.md#8-trie-prefix-tree-data-structure)
