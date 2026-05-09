package dsa.foundation.basics;

import java.util.ArrayList;
import java.util.List;

/**
 * Generate all primes ≤ n.
 *
 * Approach: Start with the assumption that every number from 2..n is prime.
 * For each prime p, mark all of its multiples (p*p, p*p+p, p*p+2p, ...) as
 * composite. We start at p*p because every smaller multiple of p has
 * already been marked by a smaller prime.
 *
 * Time: O(n log log n). Space: O(n).
 */
public class Q02_SieveOfEratosthenes {

    public static List<Integer> primesUpTo(int n) {
        // composite[i] == true once we know i is not prime.
        // Default false works in our favour: nothing is composite yet.
        boolean[] composite = new boolean[n + 1];

        // Outer loop only needs to run while p*p ≤ n. Larger p would have
        // p*p > n, so all of p's multiples ≤ n were already marked.
        for (int p = 2; p * p <= n; p++) {
            if (!composite[p]) {
                // p is still flagged prime → mark its multiples starting at p*p.
                // Smaller multiples (2p, 3p, ..., (p-1)p) were marked while
                // processing the smaller primes 2, 3, ..., p-1.
                for (int multiple = p * p; multiple <= n; multiple += p) {
                    composite[multiple] = true;
                }
            }
        }

        // Collect everything that survived the sieve.
        List<Integer> primes = new ArrayList<>();
        for (int i = 2; i <= n; i++) {
            if (!composite[i]) primes.add(i);
        }
        return primes;
    }

    public static void main(String[] args) {
        System.out.println(primesUpTo(30));
        // [2, 3, 5, 7, 11, 13, 17, 19, 23, 29]
    }
}
