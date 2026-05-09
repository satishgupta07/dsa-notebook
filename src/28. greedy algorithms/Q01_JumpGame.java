package dsa.greedy;

/**
 * LeetCode 55 - Jump Game.
 *
 * Problem: Each element nums[i] gives the maximum jump length from index
 * i. Return true if you can reach the last index starting from index 0.
 *
 * Approach: Greedy — track the furthest index reachable so far.
 *   - Walk i from 0 upward.
 *   - If i > maxReach, no path leads here → fail.
 *   - Otherwise extend maxReach to max(maxReach, i + nums[i]).
 * If we ever cover the last index, return true.
 *
 * Why greedy works: at each index we can either reach it or we can't.
 * If we can, the local jump value contributes to maxReach independently
 * of how we got here. There's never a benefit to delaying a jump.
 *
 * Time: O(n). Space: O(1).
 */
public class Q01_JumpGame {

    public static boolean canJump(int[] nums) {
        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {
            // If maxReach hasn't even reached i, every later index is
            // unreachable — fail fast.
            if (i > maxReach) return false;

            // Extend the reach with what jumping from here would give us.
            if (i + nums[i] > maxReach) maxReach = i + nums[i];

            // Optional early exit: maxReach already covers the last index.
            if (maxReach >= nums.length - 1) return true;
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println(canJump(new int[]{2, 3, 1, 1, 4}));  // true
        System.out.println(canJump(new int[]{3, 2, 1, 0, 4}));  // false (stuck at index 3)
    }
}
