package dsa.bitmanipulation;

/**
 * LeetCode 231 - Power of Two.
 *
 * Problem: Given an integer n, return true if it is a power of two
 * (1, 2, 4, 8, 16, ...). Negative numbers and zero return false.
 *
 * Approach: Powers of two have exactly one set bit in their binary form
 * (e.g. 8 = 0b1000). For such n, the value n - 1 has all the bits below
 * that single 1 set (e.g. 7 = 0b0111). ANDing them together yields zero —
 * a unique signature that no other positive integer has.
 *
 * Time: O(1). Space: O(1).
 */
public class Q04_PowerOfTwo {

    public static boolean isPowerOfTwo(int n) {
        // Guard against zero and negatives — those are not powers of two.
        // For n > 0, exactly one bit set ⇔ n & (n - 1) == 0.
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) {
        System.out.println(isPowerOfTwo(1));   // true   (2^0)
        System.out.println(isPowerOfTwo(16));  // true   (2^4)
        System.out.println(isPowerOfTwo(18));  // false
        System.out.println(isPowerOfTwo(0));   // false
        System.out.println(isPowerOfTwo(-2));  // false
    }
}
