package dsa.foundation.basics;

/**
 * Greatest Common Divisor via Euclidean algorithm.
 *
 * Approach: gcd(a, b) == gcd(b, a mod b). Repeatedly replace the larger
 * value with the remainder until one of them is zero — the other one is the
 * gcd. Intuition: any divisor of (a, b) also divides (a - b), and by
 * extension (a mod b).
 *
 * Time: O(log min(a, b)). Space: O(1).
 */
public class Q03_GCD {

    public static int gcd(int a, int b) {
        // Loop until b reaches 0. At that point a holds gcd of the original
        // pair, because the invariant gcd(a, b) is preserved each iteration.
        while (b != 0) {
            int remainder = a % b;
            a = b;            // shift the smaller into a's slot
            b = remainder;    // and the remainder into b's slot
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(gcd(12, 18));   // 6
        System.out.println(gcd(100, 75));  // 25
        System.out.println(gcd(17, 13));   // 1 (coprime)
    }
}
