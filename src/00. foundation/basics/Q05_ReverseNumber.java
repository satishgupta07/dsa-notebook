package dsa.foundation.basics;

/**
 * Reverse the digits of an integer (related to LeetCode 7 - Reverse Integer,
 * which additionally requires returning 0 on int-overflow; we use long here
 * for clarity).
 *
 * Approach: Repeatedly peel off the last digit using % 10, append it to a
 * running result by multiplying the result by 10 and adding the digit.
 * This grows the result digit-by-digit from the most-significant side.
 *
 * Time: O(d) where d = number of digits. Space: O(1).
 */
public class Q05_ReverseNumber {

    public static long reverse(int n) {
        // Capture the sign so we can apply it at the end. Work on the
        // absolute value to keep the % / / behavior simple.
        int sign = n < 0 ? -1 : 1;
        long x = Math.abs((long) n);
        long reversed = 0;

        while (x > 0) {
            long digit = x % 10;          // last digit
            reversed = reversed * 10 + digit;  // shift result left and append
            x /= 10;                       // drop the digit we just consumed
        }

        return sign * reversed;
    }

    public static void main(String[] args) {
        System.out.println(reverse(12345));    // 54321
        System.out.println(reverse(-1234));    // -4321
        System.out.println(reverse(1200));     // 21 (leading zeros vanish)
    }
}
