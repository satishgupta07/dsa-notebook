package dsa.slidingwindowdynamic;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 3 - Longest Substring Without Repeating Characters.
 *
 * Problem: Given a string, find the length of the longest substring whose
 * characters are all distinct.
 *
 * Approach: Variable-size sliding window with a "last seen index" map.
 *   - Expand by moving `right` forward one character at a time.
 *   - When the new character was seen at some index ≥ `left`, that means
 *     the duplicate is inside the current window. Jump `left` to one past
 *     the previous occurrence — eliminating the duplicate from the window.
 *   - The window is always valid (no repeats), so update the answer with
 *     its current length each step.
 *
 * Why we don't need to "shrink one at a time": the previous-occurrence
 * jump relocates `left` directly past the offender, which is correct and
 * keeps the algorithm O(n).
 *
 * Time: O(n). Space: O(min(n, alphabet)).
 */
public class Q01_LongestSubstringWithoutRepeating {

    public static int lengthOfLongestSubstring(String s) {
        // Last index at which each character was seen.
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;       // current window start
        int max = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            // If we've seen this character within the current window,
            // collapse the window so its previous occurrence is excluded.
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= left) {
                left = lastSeen.get(c) + 1;
            }

            // Record (or refresh) this character's index.
            lastSeen.put(c, right);

            // The window [left, right] is unique — measure it.
            int len = right - left + 1;
            if (len > max) max = len;
        }

        return max;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb"));  // 3 ("abc")
        System.out.println(lengthOfLongestSubstring("bbbbb"));     // 1
        System.out.println(lengthOfLongestSubstring("pwwkew"));    // 3 ("wke")
    }
}
