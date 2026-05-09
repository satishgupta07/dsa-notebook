package dsa.dp;

/**
 * LeetCode 1143 - Longest Common Subsequence.
 *
 * Problem: Given two strings, return the length of their longest common
 * subsequence (characters in same relative order, not necessarily
 * contiguous).
 *
 * Approach: 2D DP — the canonical "two-string" DP shape.
 *   dp[i][j] = LCS length of text1[0..i-1] and text2[0..j-1].
 *
 *   If text1[i-1] == text2[j-1]:
 *     dp[i][j] = 1 + dp[i-1][j-1]      // consume the matched char on both sides
 *   Otherwise:
 *     dp[i][j] = max(dp[i-1][j], dp[i][j-1])   // drop one char from one side
 *
 * Bottom row (i = 0) and left column (j = 0) are zero — empty string has
 * LCS 0 with anything.
 *
 * Time: O(m * n). Space: O(m * n) (can be reduced to O(min(m, n)) with rolling rows).
 */
public class Q04_LongestCommonSubsequence {

    public static int longestCommonSubsequence(String text1, String text2) {
        int m = text1.length();
        int n = text2.length();
        int[][] dp = new int[m + 1][n + 1];   // dp[0][*] and dp[*][0] are 0 by default

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                    // Characters match — extend the LCS by one.
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    // Mismatch — drop either text1's char or text2's, take the better.
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        return dp[m][n];
    }

    public static void main(String[] args) {
        System.out.println(longestCommonSubsequence("abcde", "ace"));   // 3   ("ace")
        System.out.println(longestCommonSubsequence("abc", "abc"));     // 3
        System.out.println(longestCommonSubsequence("abc", "def"));     // 0
    }
}
