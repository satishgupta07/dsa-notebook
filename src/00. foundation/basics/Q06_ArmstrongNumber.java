package dsa.foundation.basics;

/**
 * Armstrong (narcissistic) number check.
 *
 * Definition: an n-digit number is Armstrong if the sum of each digit
 * raised to the n-th power equals the number itself.
 *   153 = 1^3 + 5^3 + 3^3
 *   9474 = 9^4 + 4^4 + 7^4 + 4^4
 *
 * Approach: First count the digits to know the exponent. Then sum each
 * digit raised to that power and compare against the original number.
 *
 * Time: O(d log d) where d = number of digits (Math.pow is O(log d)).
 * Space: O(1).
 */
public class Q06_ArmstrongNumber {

    public static boolean isArmstrong(int n) {
        if (n < 0) return false;  // Armstrong is defined on non-negative ints

        int digits = countDigits(n);
        int sum = 0;
        int x = n;

        // Walk through every digit once, accumulating digit^digits.
        while (x > 0) {
            int d = x % 10;                       // current last digit
            sum += (int) Math.pow(d, digits);     // add d to the running sum
            x /= 10;                              // drop the consumed digit
        }

        return sum == n;
    }

    private static int countDigits(int n) {
        if (n == 0) return 1;
        int count = 0;
        while (n > 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println(isArmstrong(153));   // true   (1^3 + 5^3 + 3^3)
        System.out.println(isArmstrong(9474));  // true   (9^4 + 4^4 + 7^4 + 4^4)
        System.out.println(isArmstrong(123));   // false
    }
}
