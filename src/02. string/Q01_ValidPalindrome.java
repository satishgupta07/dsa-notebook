package dsa.string;

/**
 * LeetCode 125 - Valid Palindrome.
 *
 * Problem: A phrase is a palindrome if, after converting all uppercase
 * letters into lowercase and removing all non-alphanumeric characters, it
 * reads the same forward and backward. Return true / false.
 *
 * Approach: Two pointers from the ends. Skip non-alphanumeric characters on
 * either side, then compare the lowercased characters at each step. If
 * they ever disagree, return false.
 *
 * Time: O(n). Space: O(1) — no copy of the string is materialised.
 */
public class Q01_ValidPalindrome {

    public static boolean isPalindrome(String s) {
        int i = 0;
        int j = s.length() - 1;

        while (i < j) {
            // Skip anything that isn't a letter or digit on the left side.
            while (i < j && !Character.isLetterOrDigit(s.charAt(i))) i++;
            // Same on the right side.
            while (i < j && !Character.isLetterOrDigit(s.charAt(j))) j--;

            // Compare lower-cased characters so the check is case-insensitive.
            if (Character.toLowerCase(s.charAt(i)) != Character.toLowerCase(s.charAt(j))) {
                return false;
            }

            i++;
            j--;
        }

        // Pointers met without finding a mismatch.
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama"));  // true
        System.out.println(isPalindrome("race a car"));                      // false
        System.out.println(isPalindrome(" "));                               // true (empty after stripping)
    }
}
