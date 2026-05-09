package dsa.foundation.patterns;

/**
 * Full Pyramid (centered).
 *
 * For n = 5:
 *           *
 *         * * *
 *       * * * * *
 *     * * * * * * *
 *   * * * * * * * * *
 *
 * Approach: each row has two parts.
 *   - Leading spaces: (n - row) groups of two spaces, so the pyramid
 *     stays centered horizontally as it widens.
 *   - Stars: (2 * row - 1) stars (1, 3, 5, ...), separated by a space.
 */
public class Q03_FullPyramid {

    public static void print(int n) {
        for (int row = 1; row <= n; row++) {
            // Leading spaces shrink as rows grow → keeps the pyramid centered.
            for (int s = 1; s <= n - row; s++) {
                System.out.print("  ");
            }

            // Stars: row 1 has 1, row 2 has 3, row 3 has 5, ... row r has 2r-1.
            for (int c = 1; c <= 2 * row - 1; c++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        print(5);
    }
}
