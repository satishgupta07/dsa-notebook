package dsa.foundation.patterns;

/**
 * Half Pyramid (left-aligned).
 *
 * For n = 5:
 *   *
 *   * *
 *   * * *
 *   * * * *
 *   * * * * *
 *
 * Approach: row index i runs 1..n. On row i, print i stars. The shape is
 * triangular because the inner loop bound grows with the outer row.
 */
public class Q01_HalfPyramid {

    public static void print(int n) {
        // Outer loop walks rows top to bottom.
        for (int row = 1; row <= n; row++) {
            // Inner loop prints `row` stars on this line.
            for (int col = 1; col <= row; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        print(5);
    }
}
