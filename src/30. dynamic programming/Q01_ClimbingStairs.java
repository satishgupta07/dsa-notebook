package dsa.dp;

/**
 * LeetCode 70 - Climbing Stairs.
 *
 * Problem: You can climb 1 or 2 steps at a time. Count the distinct ways
 * to reach the top of an n-step staircase.
 *
 * Approach: Linear DP — dp[i] = ways to reach step i.
 *   dp[i] = dp[i - 1] + dp[i - 2]
 * because the last move is either a single step from i-1 or a double
 * step from i-2. Recognise the Fibonacci shape.
 *
 * Space optimisation: only the last two values are needed → O(1) memory.
 *
 * Time: O(n). Space: O(1).
 */
public class Q01_ClimbingStairs {

    public static int climbStairs(int n) {
        if (n <= 2) return n;

        // Two rolling variables instead of a full dp array.
        // prev2 = dp[i-2], prev1 = dp[i-1].
        int prev2 = 1;
        int prev1 = 2;

        for (int i = 3; i <= n; i++) {
            int curr = prev1 + prev2;   // dp[i]
            prev2 = prev1;              // shift the window
            prev1 = curr;
        }

        return prev1;
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(2));   // 2
        System.out.println(climbStairs(3));   // 3
        System.out.println(climbStairs(10));  // 89
    }
}
