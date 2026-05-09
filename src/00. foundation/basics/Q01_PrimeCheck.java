package dsa.foundation.basics;

/**
 * Determine whether a number is prime.
 *
 * Approach: A prime > 1 has no divisors other than 1 and itself. We only
 * need to check divisors up to sqrt(n) — if d divides n, then n/d is the
 * matching co-divisor on the other side of sqrt(n).
 *
 * Time: O(sqrt(n)). Space: O(1).
 */
public class Q01_PrimeCheck {

    public static boolean isPrime(int n) {
        // 0 and 1 are not prime by definition.
        if (n < 2) return false;
        // 2 is the only even prime — handled separately so the loop can skip evens.
        if (n == 2) return true;
        // Any other even number is composite.
        if (n % 2 == 0) return false;

        // Check only odd divisors from 3 up to sqrt(n).
        // i * i <= n avoids the cost of computing Math.sqrt repeatedly and
        // sidesteps floating-point edge cases.
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;  // found a divisor → composite
        }
        return true;  // no divisors found → prime
    }

    public static void main(String[] args) {
        System.out.println(isPrime(1));    // false
        System.out.println(isPrime(2));    // true
        System.out.println(isPrime(17));   // true
        System.out.println(isPrime(100));  // false
        System.out.println(isPrime(101));  // true
    }
}
