package dsa.recursion;

/**
 * LeetCode 50 - Pow(x, n).
 *
 * Problem: Implement pow(x, n) — x raised to the integer power n. n may
 * be negative.
 *
 * Approach: Fast exponentiation by squaring.
 *   x^n = (x*x)^(n/2)              when n is even
 *   x^n = x * (x*x)^((n-1)/2)      when n is odd
 *   x^0 = 1
 * Halving the exponent each step reduces the work from O(n) to O(log n).
 * For negative n, recurse on -n and invert.
 *
 * Edge case: when n == Integer.MIN_VALUE, -n overflows int. We promote n
 * to long so the negation is safe.
 *
 * Time: O(log |n|) — exponent halves each recursion. Space: O(log |n|).
 */
public class Q03_PowerOfNumber {

    public static double pow(double x, int n) {
        // Promote to long so MIN_VALUE negation doesn't overflow.
        return powInternal(x, n);
    }

    private static double powInternal(double x, long n) {
        // Base case: anything to the 0th power is 1.
        if (n == 0) return 1.0;

        // Negative exponent: 1 / x^|n|. Recursing on -n is safe in long.
        if (n < 0) return 1.0 / powInternal(x, -n);

        // Compute (x * x)^(n/2) once and reuse — this is the squaring trick.
        double half = powInternal(x, n / 2);

        // For even n: (x^2)^(n/2) is the answer.
        // For odd  n: multiply one extra x to compensate for n/2 dropping
        //             the leftover 1 (integer division).
        return (n % 2 == 0) ? half * half : half * half * x;
    }

    public static void main(String[] args) {
        System.out.println(pow(2.0, 10));    // 1024.0
        System.out.println(pow(2.0, -2));    // 0.25
        System.out.println(pow(2.1, 3));     // 9.261
        System.out.println(pow(2.0, Integer.MIN_VALUE));  // 0.0 (underflow)
    }
}
