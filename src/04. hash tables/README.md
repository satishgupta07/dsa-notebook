# 04. Hash Tables

## Key Concepts

- O(1) average insert, lookup, delete
- Java: `HashMap<K, V>`, `HashSet<V>`, `LinkedHashMap` (insertion order), `TreeMap` (sorted)
- Collisions handled by chaining or open addressing

## Common Patterns

- **Frequency count** — `map.getOrDefault(key, 0) + 1`
- **Two sum** — store complement in map
- **Grouping** — group by key (e.g., anagrams by sorted string)
- **Deduplication** — use `HashSet`

## Java Snippets

```java
Map<Integer, Integer> freq = new HashMap<>();
freq.put(x, freq.getOrDefault(x, 0) + 1);

Set<Integer> seen = new HashSet<>();
seen.add(x);
seen.contains(x);
```

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Majority Element (Boyer-Moore) | LC 169 | Easy | [Q01_MajorityElement.java](Q01_MajorityElement.java) |
| 2 | Contains Duplicate | LC 217 | Easy | [Q02_ContainsDuplicate.java](Q02_ContainsDuplicate.java) |
| 3 | Group Anagrams | LC 49 | Medium | [Q03_GroupAnagrams.java](Q03_GroupAnagrams.java) |

## Reference

[DSA-Java-Revision-Guide.md § 6. Hashing and Hash Tables](../../DSA-Java-Revision-Guide.md#6-hashing-and-hash-tables)
