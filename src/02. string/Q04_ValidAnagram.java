package dsa.string;

/**
 * LeetCode 242 - Valid Anagram.
 *
 * Problem: Given two strings s and t, return true if t is an anagram of s
 * (same letters with the same multiplicities). LC constrains inputs to
 * lowercase English letters.
 *
 * Approach: Count letter frequencies with a fixed-size 26-slot array.
 * Increment for s, decrement for t — if the strings are anagrams, every
 * count ends at zero. Different lengths short-circuit immediately.
 *
 * Time: O(n). Space: O(1) — the count array is constant size (26).
 *
 * Variant: For Unicode strings, swap the int[26] for a HashMap<Character,
 * Integer>; the time/space complexity stays the same in n but space grows
 * with the alphabet.
 */
public class Q04_ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        // Different lengths can't be anagrams; cheapest possible reject.
        if (s.length() != t.length()) return false;

        // counts[c - 'a'] == (occurrences of c in s) - (occurrences in t).
        int[] counts = new int[26];

        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;   // bump for s
            counts[t.charAt(i) - 'a']--;   // dock for t
        }

        // Anagram iff every counter zeroed out.
        for (int c : counts) {
            if (c != 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("anagram", "nagaram"));  // true
        System.out.println(isAnagram("rat", "car"));          // false
    }
}
