package dsa.dp;

/**
 * LeetCode 300 - Longest Increasing Subsequence.
 *
 * Problem: Given an integer array nums, return the length of the longest
 * STRICTLY INCREASING subsequence (not necessarily contiguous).
 *
 * Approach: Two solutions.
 *
 *   1. O(n^2) DP (the canonical introduction):
 *        dp[i] = length of LIS ending at index i.
 *        dp[i] = 1 + max(dp[j] for j < i with nums[j] < nums[i])  (or 1)
 *
 *   2. O(n log n) "patience sorting" trick:
 *        Maintain `tails`, where tails[k] is the SMALLEST tail value of any
 *        increasing subsequence of length k + 1 seen so far. For each
 *        new num, binary-search the leftmost tails[k] that is ≥ num and
 *        replace it (or append). Final length of `tails` is the LIS length.
 *        We don't reconstruct the subsequence, only its length.
 *
 * Time: O(n log n). Space: O(n) for `tails`.
 */
public class Q03_LongestIncreasingSubsequence {

    public static int lengthOfLIS(int[] nums) {
        // tails[k] = smallest possible tail value of a length-(k+1)
        // increasing subsequence built from nums seen so far.
        int[] tails = new int[nums.length];
        int size = 0;     // current logical length of `tails`

        for (int n : nums) {
            // Binary search for the first slot whose value is ≥ n. If
            // found, replace it (we just discovered a smaller tail at that
            // length). If not found, append (we extended the LIS).
            int lo = 0, hi = size;
            while (lo < hi) {
                int mid = lo + (hi - lo) / 2;
                if (tails[mid] < n) lo = mid + 1;
                else hi = mid;
            }
            tails[lo] = n;
            if (lo == size) size++;
        }

        return size;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18}));  // 4   (2,3,7,101)
        System.out.println(lengthOfLIS(new int[]{0, 1, 0, 3, 2, 3}));            // 4
        System.out.println(lengthOfLIS(new int[]{7, 7, 7, 7}));                  // 1
    }
}
