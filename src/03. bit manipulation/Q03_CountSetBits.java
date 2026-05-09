package dsa.bitmanipulation;

/**
 * LeetCode 191 - Number of 1 Bits (Hamming weight).
 *
 * Problem: Take an unsigned integer's binary representation and return how
 * many bits are set to 1.
 *
 * Approach: Brian Kernighan's algorithm. The expression n & (n - 1) clears
 * exactly the lowest set bit of n. Loop until n is zero — the iteration
 * count is the number of set bits. This is faster than checking each of
 * 32 bit positions because it runs once per set bit.
 *
 * Time: O(k) where k = number of set bits (≤ 32 for int). Space: O(1).
 *
 * Note: Java's int is signed 32-bit. The LC problem treats the input as
 * unsigned, but in Java we can still use n != 0 as the loop condition
 * because n & (n - 1) eventually drives any int to zero.
 */
public class Q03_CountSetBits {

    public static int hammingWeight(int n) {
        int count = 0;

        while (n != 0) {
            // Drop the lowest set bit. Example: n = 0b10110 → n - 1 = 0b10101
            // → n & (n - 1) = 0b10100 (the rightmost 1 has been cleared).
            n &= (n - 1);
            count++;
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(hammingWeight(11));   // 3  (1011)
        System.out.println(hammingWeight(128));  // 1  (10000000)
        System.out.println(hammingWeight(-1));   // 32 (all bits set in signed int)
    }
}
