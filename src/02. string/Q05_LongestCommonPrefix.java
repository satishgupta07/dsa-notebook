package dsa.string;

/**
 * LeetCode 14 - Longest Common Prefix.
 *
 * Problem: Find the longest string that is a prefix of every string in the
 * input array. Return "" if there is no common prefix.
 *
 * Approach: Vertical scan. Use strs[0] as a yardstick — at each character
 * position i, verify that every other string also has that character at i.
 * The first mismatch (or short string) marks the end of the common prefix.
 *
 * Time: O(S) where S is the total characters across all strings (worst
 * case scans them all). Space: O(1) extra.
 */
public class Q05_LongestCommonPrefix {

    public static String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) return "";

        // Walk character positions of strs[0]. At position i, check every
        // other string to see if it agrees on character i.
        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);
            for (int j = 1; j < strs.length; j++) {
                // Two ways the prefix can end at position i:
                //   1. strs[j] is shorter than i+1 (i is past its end), or
                //   2. strs[j].charAt(i) doesn't match.
                if (i == strs[j].length() || strs[j].charAt(i) != c) {
                    return strs[0].substring(0, i);
                }
            }
        }

        // strs[0] itself is a prefix of every string in the input.
        return strs[0];
    }

    public static void main(String[] args) {
        System.out.println(longestCommonPrefix(new String[]{"flower", "flow", "flight"}));  // "fl"
        System.out.println(longestCommonPrefix(new String[]{"dog", "racecar", "car"}));     // ""
    }
}
