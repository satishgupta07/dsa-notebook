package dsa.prefixsum;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 560 - Subarray Sum Equals K.
 *
 * Problem: Count the number of contiguous subarrays whose sum equals k.
 *
 * Approach: Running prefix sum + frequency map.
 *
 * Key insight: a subarray nums[i..j] has sum k iff
 *   prefix[j + 1] - prefix[i] == k
 * Rearranged: for each prefix p as we sweep, the number of valid subarrays
 * ending at the current position is the count of earlier prefixes equal to
 * (p - k). Maintain a HashMap<prefixValue, frequency> as we go.
 *
 * Bootstrap with map.put(0, 1) — prefix value 0 (empty prefix) "occurs once"
 * before we start, which correctly counts subarrays that begin at index 0.
 *
 * Time: O(n). Space: O(n).
 */
public class Q02_SubarraySumEqualsK {

    public static int subarraySum(int[] nums, int k) {
        // Map: prefix-sum value → number of times it has been observed so far.
        Map<Integer, Integer> freq = new HashMap<>();
        // Seed: empty prefix sums to 0 — that "phantom" prefix lets us
        // count subarrays that begin at index 0 just like any other.
        freq.put(0, 1);

        int prefix = 0;
        int count = 0;

        for (int n : nums) {
            prefix += n;

            // Any earlier prefix equal to (prefix - k) closes a valid
            // subarray ending here. Add their frequencies.
            count += freq.getOrDefault(prefix - k, 0);

            // Record the current prefix for future iterations.
            freq.merge(prefix, 1, Integer::sum);
        }

        return count;
    }

    public static void main(String[] args) {
        System.out.println(subarraySum(new int[]{1, 1, 1}, 2));     // 2
        System.out.println(subarraySum(new int[]{1, 2, 3}, 3));     // 2
        System.out.println(subarraySum(new int[]{3, 4, 7, 2, -3, 1, 4, 2}, 7));  // 4
    }
}
