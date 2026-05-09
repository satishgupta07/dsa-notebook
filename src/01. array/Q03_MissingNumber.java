package dsa.arrays;

/**
 * LeetCode 268 - Missing Number.
 *
 * Problem: nums contains n distinct values from the range [0, n] (so one
 * value in that range is missing). Return the missing value.
 *
 * Approach: Sum of 0..n is n*(n+1)/2 by Gauss's formula. Subtract the
 * actual sum of the array to recover the gap.
 * Alternative: XOR all values 0..n with all elements; pairs cancel, leaving
 * the missing number. Both are O(n) time / O(1) space and accepted on LC.
 *
 * Time: O(n). Space: O(1).
 */
public class Q03_MissingNumber {

    public static int missingNumber(int[] nums) {
        int n = nums.length;
        // Expected sum if no number were missing: 0 + 1 + ... + n.
        // Safe in int because LC caps n at 10^4 → expected ≤ ~5*10^7.
        int expected = n * (n + 1) / 2;

        // Actual sum of the array (which is missing exactly one term).
        int actual = 0;
        for (int x : nums) actual += x;

        // Difference is the missing value.
        return expected - actual;
    }

    public static void main(String[] args) {
        System.out.println(missingNumber(new int[]{3, 0, 1}));        // 2
        System.out.println(missingNumber(new int[]{0, 1}));           // 2
        System.out.println(missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1}));  // 8
    }
}
