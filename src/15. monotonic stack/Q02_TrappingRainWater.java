package dsa.monotonicstack;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 42 - Trapping Rain Water.
 *
 * Problem: Given height[] representing an elevation map (each bar 1 unit
 * wide), compute how much water it can trap after raining.
 *
 * Approach: Decreasing monotonic stack of INDICES.
 *   While walking left-to-right, every time the new bar height[i] is
 *   taller than the bar at the stack's top, that top is a "valley" with
 *   walls on both sides (left wall = the new top after we pop, right
 *   wall = i). Water above the valley is bounded by min(leftWall, i)
 *   minus the valley's own height, multiplied by the width between the
 *   walls.
 *
 * The stack stays decreasing from bottom-to-top in heights. When we hit a
 * taller bar, we drain valleys repeatedly until either the stack is
 * empty (no left wall — nothing to trap) or the new bar is no longer
 * taller than the top.
 *
 * Time: O(n) — each index is pushed and popped at most once.
 * Space: O(n) for the stack.
 *
 * (LC 42 also has an elegant O(1)-space two-pointer solution; this one
 * showcases the monotonic-stack pattern this folder is about.)
 */
public class Q02_TrappingRainWater {

    public static int trap(int[] height) {
        Deque<Integer> stack = new ArrayDeque<>();
        int water = 0;

        for (int i = 0; i < height.length; i++) {
            // Each iteration of this inner loop drains one valley.
            while (!stack.isEmpty() && height[i] > height[stack.peek()]) {
                int valley = stack.pop();              // valley to be filled
                if (stack.isEmpty()) break;            // no left wall → cannot trap

                int left = stack.peek();               // left wall index
                int width = i - left - 1;              // bars BETWEEN the walls
                int bounded = Math.min(height[left], height[i]) - height[valley];
                water += width * bounded;
            }
            stack.push(i);
        }

        return water;
    }

    public static void main(String[] args) {
        System.out.println(trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));  // 6
        System.out.println(trap(new int[]{4, 2, 0, 3, 2, 5}));                    // 9
    }
}
