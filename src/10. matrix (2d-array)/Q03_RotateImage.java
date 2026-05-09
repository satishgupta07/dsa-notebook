package dsa.matrix;

import java.util.Arrays;

/**
 * LeetCode 48 - Rotate Image.
 *
 * Problem: Rotate an n x n 2D matrix 90 degrees clockwise IN PLACE.
 * No allocating a new matrix.
 *
 * Approach: Two reflections compose to a rotation.
 *   1. Transpose along the main diagonal: swap matrix[i][j] with matrix[j][i].
 *      This turns rows into columns (a 90° rotation followed by a
 *      horizontal flip).
 *   2. Reverse each row left-to-right. This undoes the horizontal flip
 *      from step 1, leaving exactly a 90° clockwise rotation.
 *
 * Why j starts at i + 1 in the transpose: pairs (i, j) and (j, i) describe
 * the same swap; we only need to visit each pair once. j == i is the
 * diagonal — swapping a cell with itself is a no-op, so we start at i + 1.
 *
 * Time: O(n^2). Space: O(1).
 */
public class Q03_RotateImage {

    public static void rotate(int[][] matrix) {
        int n = matrix.length;

        // Step 1: in-place transpose. Swap upper-triangle with lower-triangle.
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int t = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = t;
            }
        }

        // Step 2: reverse each row left-to-right.
        for (int[] row : matrix) {
            for (int i = 0, j = n - 1; i < j; i++, j--) {
                int t = row[i];
                row[i] = row[j];
                row[j] = t;
            }
        }
    }

    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        rotate(m);
        for (int[] row : m) System.out.println(Arrays.toString(row));
        // [7, 4, 1]
        // [8, 5, 2]
        // [9, 6, 3]
    }
}
