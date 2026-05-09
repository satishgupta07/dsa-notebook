package dsa.twopointers;

/**
 * LeetCode 11 - Container With Most Water.
 *
 * Problem: Given heights[i], each value is a vertical line at x = i. Pick
 * two lines that, together with the x-axis, form a container holding the
 * maximum amount of water. Return that amount.
 *
 * Approach: Two pointers from the ends. The water area between two lines
 * is bounded by the SHORTER of the two lines × the distance between them.
 * Each step, advance the side that is currently shorter — keeping the
 * taller side can never increase area (width strictly decreases, and the
 * height ceiling is still capped by the shorter side or worse).
 *
 * Why the greedy step is optimal: when the shorter side is fixed, every
 * pair we'd form by moving the taller side has both narrower width and a
 * height ≤ current shorter, so we can never improve. Discarding the
 * shorter side is therefore safe — we lose nothing optimal.
 *
 * Time: O(n) — single pass with two converging pointers. Space: O(1).
 */
public class Q03_ContainerWithMostWater {

    public static int maxArea(int[] height) {
        int lo = 0;
        int hi = height.length - 1;
        int max = 0;

        while (lo < hi) {
            // The water level is capped by the shorter line.
            int h = Math.min(height[lo], height[hi]);
            // Area = capped height × width.
            int area = h * (hi - lo);
            if (area > max) max = area;

            // Greedy: move the shorter side inward in hopes of finding a
            // taller line that compensates for the lost width.
            if (height[lo] < height[hi]) {
                lo++;
            } else {
                hi--;
            }
        }

        return max;
    }

    public static void main(String[] args) {
        System.out.println(maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));  // 49
        System.out.println(maxArea(new int[]{1, 1}));                       // 1
    }
}
