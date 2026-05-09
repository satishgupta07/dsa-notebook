package dsa.foundation.patterns;

/**
 * Hollow Diamond.
 *
 * For n = 4 (8 lines total — upper 4, then mirrored lower 4):
 *           *
 *         *   *
 *       *       *
 *     *           *
 *     *           *
 *       *       *
 *         *   *
 *           *
 *
 * Approach: same shape as a diamond, but only the borders are stars.
 * Interior is spaces. Conceptually:
 *   - Print the top half by walking row 1..n
 *   - Print the bottom half by walking row n..1
 * On any row:
 *   - Leading spaces : n - row
 *   - Stars at edges : exactly two — one at the start and one at the
 *                       far right of the row's "width" (2 * row - 1).
 *   - First and last rows are degenerate (single star, no interior).
 */
public class Q05_HollowDiamond {

    public static void print(int n) {
        // Upper half — row grows from 1 to n.
        for (int row = 1; row <= n; row++) {
            printRow(row, n);
        }
        // Lower half — row shrinks from n to 1 (mirror image).
        for (int row = n; row >= 1; row--) {
            printRow(row, n);
        }
    }

    private static void printRow(int row, int n) {
        // Leading spaces center the diamond.
        for (int s = 1; s <= n - row; s++) System.out.print(" ");

        // Width of the star segment at this level.
        int width = 2 * row - 1;
        for (int c = 1; c <= width; c++) {
            // Print a star only at the left and right edges. Interior is
            // a single space. (The degenerate first/last row has width 1
            // so c == 1 and c == width are the same — one star, fine.)
            if (c == 1 || c == width) {
                System.out.print("*");
            } else {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        print(4);
    }
}
