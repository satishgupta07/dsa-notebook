package dsa.foundation.basics;

/**
 * Least Common Multiple.
 *
 * Approach: For positive a, b — lcm(a, b) * gcd(a, b) == a * b. So
 * lcm(a, b) = a / gcd(a, b) * b. We divide before multiplying to reduce
 * the chance of overflow when a and b are large.
 *
 * Time: O(log min(a, b)) (dominated by gcd). Space: O(1).
 */
public class Q04_LCM {

    public static long lcm(int a, int b) {
        if (a == 0 || b == 0) return 0;  // lcm with 0 is conventionally 0
        // (long) cast prevents overflow for the multiplication step.
        return (long) a / gcd(a, b) * b;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return a;
    }

    public static void main(String[] args) {
        System.out.println(lcm(4, 6));     // 12
        System.out.println(lcm(12, 18));   // 36
        System.out.println(lcm(7, 5));     // 35 (coprime → product)
    }
}
