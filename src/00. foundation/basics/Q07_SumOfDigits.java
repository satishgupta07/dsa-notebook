package dsa.foundation.basics;

/**
 * Sum the digits of a non-negative integer (foundation for LeetCode 258 -
 * Add Digits, which repeats this until a single-digit result is reached).
 *
 * Approach: Repeatedly extract the last digit with % 10, add to a running
 * total, then drop that digit with / 10. Stop when the number reaches 0.
 *
 * Time: O(d) where d = number of digits. Space: O(1).
 */
public class Q07_SumOfDigits {

    public static int sumOfDigits(int n) {
        // Negative numbers aren't meaningful for this problem; treat the
        // absolute value to make the function defensive.
        n = Math.abs(n);
        int sum = 0;

        // Each iteration peels off the rightmost digit.
        while (n > 0) {
            sum += n % 10;   // last digit → accumulate
            n /= 10;         // shift the number right by one decimal place
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println(sumOfDigits(0));     // 0
        System.out.println(sumOfDigits(38));    // 11   (3 + 8)
        System.out.println(sumOfDigits(12345)); // 15
    }
}
