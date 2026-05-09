package dsa.matrix;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 54 - Spiral Matrix.
 *
 * Problem: Given an m x n matrix, return all elements in spiral order
 * (start at top-left, go clockwise around the perimeter, then spiral
 * inward).
 *
 * Approach: Maintain four boundaries — top, bottom, left, right — that
 * shrink inward after each "edge" of the spiral is consumed.
 *   1. Walk left → right along the top row, then top++.
 *   2. Walk top → bottom down the right column, then right--.
 *   3. If still rows remain (top <= bottom), walk right → left along the
 *      bottom row, then bottom--.
 *   4. If still cols remain (left <= right), walk bottom → top up the
 *      left column, then left++.
 * The two extra "if" guards are crucial for non-square / single-row /
 * single-column matrices where step 3 or 4 would otherwise revisit cells.
 *
 * Time: O(m * n) — every cell visited once. Space: O(1) extra (output excluded).
 */
public class Q01_SpiralMatrix {

    public static List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            // Step 1: top row, left → right.
            for (int c = left; c <= right; c++) res.add(matrix[top][c]);
            top++;

            // Step 2: right column, top → bottom (top has already advanced).
            for (int r = top; r <= bottom; r++) res.add(matrix[r][right]);
            right--;

            // Step 3: bottom row, right → left — only if there's still a
            // distinct row to walk (otherwise we'd retrace step 1).
            if (top <= bottom) {
                for (int c = right; c >= left; c--) res.add(matrix[bottom][c]);
                bottom--;
            }

            // Step 4: left column, bottom → top — only if there's still a
            // distinct column (otherwise we'd retrace step 2).
            if (left <= right) {
                for (int r = bottom; r >= top; r--) res.add(matrix[r][left]);
                left++;
            }
        }

        return res;
    }

    public static void main(String[] args) {
        int[][] m = {{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}};
        System.out.println(spiralOrder(m));  // [1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7]
    }
}
