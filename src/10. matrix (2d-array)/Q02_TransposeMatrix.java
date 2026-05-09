package dsa.matrix;

import java.util.Arrays;

/**
 * LeetCode 867 - Transpose Matrix.
 *
 * Problem: Given a 2D matrix, return its transpose: out[j][i] == in[i][j].
 * The input may be non-square, so allocate the output with flipped dimensions.
 *
 * Approach: Allocate an n x m result, then copy in[i][j] → out[j][i] in a
 * standard nested loop.
 *
 * Time: O(m * n). Space: O(m * n) for the output.
 */
public class Q02_TransposeMatrix {

    public static int[][] transpose(int[][] matrix) {
        int m = matrix.length;        // rows of input
        int n = matrix[0].length;     // cols of input

        // Output is n x m — rows and columns swap.
        int[][] out = new int[n][m];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Reflect across the main diagonal: row i, col j → row j, col i.
                out[j][i] = matrix[i][j];
            }
        }

        return out;
    }

    public static void main(String[] args) {
        int[][] m = {{1, 2, 3}, {4, 5, 6}};
        for (int[] row : transpose(m)) {
            System.out.println(Arrays.toString(row));
        }
        // [1, 4]
        // [2, 5]
        // [3, 6]
    }
}
