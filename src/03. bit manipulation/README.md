# 03. Bit Manipulation

## Key Concepts

| Operation | Syntax | Use Case |
|---|---|---|
| AND | `a & b` | Check/clear bit |
| OR | `a \| b` | Set bit |
| XOR | `a ^ b` | Toggle bit, find unique |
| NOT | `~a` | Invert bits |
| Left shift | `a << n` | Multiply by 2ⁿ |
| Right shift | `a >> n` | Divide by 2ⁿ |

## Common Tricks

```java
// Check if n is even
(n & 1) == 0

// Check if bit i is set
(n >> i) & 1

// Set bit i
n | (1 << i)

// Clear bit i
n & ~(1 << i)

// XOR: a ^ a = 0, a ^ 0 = a  (find the unique number)

// Check power of 2
n > 0 && (n & (n - 1)) == 0
```

## Problems

| # | Problem | LeetCode | Difficulty | File |
|---|---|---|---|---|
| 1 | Single Number | LC 136 | Easy | [Q01_SingleNumber.java](Q01_SingleNumber.java) |
| 2 | Single Number III | LC 260 | Medium | [Q02_SingleNumberIII.java](Q02_SingleNumberIII.java) |
| 3 | Number of 1 Bits | LC 191 | Easy | [Q03_CountSetBits.java](Q03_CountSetBits.java) |
| 4 | Power of Two | LC 231 | Easy | [Q04_PowerOfTwo.java](Q04_PowerOfTwo.java) |

## Reference

[DSA-Java-Revision-Guide.md § 20. Bit Manipulation Techniques](../../DSA-Java-Revision-Guide.md#20-bit-manipulation-techniques)
