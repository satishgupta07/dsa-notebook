package dsa.recursion;

/**
 * Problem: Compute n! recursively for n ≥ 0. The canonical "first
 * recursion" exercise.
 *
 * Approach: Recursive definition.
 *   factorial(0) = 1
 *   factorial(n) = n * factorial(n - 1) for n ≥ 1
 * Each call peels off one factor and delegates the rest.
 *
 * Time: O(n) — n recursive calls, each doing O(1) work.
 * Space: O(n) call-stack depth.
 *
 * Note: returns long because 21! already overflows int. For very large n
 * use BigInteger.
 */
public class Q01_Factorial {

    public static long factorial(int n) {
        // Base case: 0! = 1! = 1.
        if (n <= 1) return 1;

        // Recursive case: n * (n-1)!
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        System.out.println(factorial(5));   // 120
        System.out.println(factorial(10));  // 3628800
        System.out.println(factorial(20));  // 2432902008176640000
    }
}
