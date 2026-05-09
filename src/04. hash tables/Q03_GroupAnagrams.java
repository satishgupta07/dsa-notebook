package dsa.hashtables;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 49 - Group Anagrams.
 *
 * Problem: Given an array of strings, group anagrams together. Anagrams are
 * strings with identical letter multisets.
 *
 * Approach: Use a canonical form as a hash key. Sorting the characters of
 * any string yields the same result for all anagrams (e.g. "eat", "tea",
 * "ate" all sort to "aet"). Bucket strings into the map by that key.
 *
 * Time: O(n * k log k) where k is the maximum string length (sorting).
 *   Alternative: build a 26-slot frequency array per string and use that
 *   (or its string form) as the key — that lowers per-string work to O(k).
 * Space: O(n * k) for the buckets.
 */
public class Q03_GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        // canonical-key (sorted chars) -> list of strings sharing that key
        Map<String, List<String>> groups = new HashMap<>();

        for (String s : strs) {
            char[] chars = s.toCharArray();
            Arrays.sort(chars);                  // canonicalise letter order
            String key = new String(chars);      // use sorted form as map key

            // computeIfAbsent allocates the bucket lazily on first hit.
            groups.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }

        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] input = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(input));
        // [[eat, tea, ate], [tan, nat], [bat]]
    }
}
