package dsa.bitmanipulation;

import java.util.Arrays;

/**
 * LeetCode 260 - Single Number III.
 *
 * Problem: An integer array contains exactly two elements that appear once;
 * every other element appears exactly twice. Find the two unique elements
 * in linear time and constant space (any order).
 *
 * Approach: Two passes of XOR.
 *   Pass 1 — XOR every element together. Duplicates cancel, leaving
 *            xor = a ^ b where a, b are the two uniques. Because a ≠ b,
 *            xor must have at least one set bit (a position where a and b
 *            differ).
 *   Pass 2 — Pick any set bit of xor (we use the lowest with `xor & -xor`).
 *            Partition every element into two buckets — "this bit is set"
 *            vs. "this bit is clear". Each bucket contains exactly one of
 *            {a, b} together with full pairs of duplicates. XOR each
 *            bucket to recover the unique value.
 *
 * Time: O(n). Space: O(1).
 */
public class Q02_SingleNumberIII {

    public static int[] singleNumber(int[] nums) {
        // Pass 1: aggregate XOR ⇒ a ^ b.
        int xor = 0;
        for (int n : nums) xor ^= n;

        // Isolate the lowest bit where a and b differ.
        // x & -x is the well-known "lowest set bit" trick:
        //   -x is two's complement of x; ANDing keeps only the lowest set bit.
        int diffBit = xor & -xor;

        // Pass 2: split values into two buckets and XOR each independently.
        int[] res = new int[2];
        for (int n : nums) {
            if ((n & diffBit) == 0) {
                res[0] ^= n;       // bucket where the diff bit is 0
            } else {
                res[1] ^= n;       // bucket where the diff bit is 1
            }
        }
        return res;
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(singleNumber(new int[]{1, 2, 1, 3, 2, 5})));
        // [3, 5] (any order)
    }
}
