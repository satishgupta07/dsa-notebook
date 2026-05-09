package dsa.foundation.patterns;

/**
 * Butterfly Pattern.
 *
 * For n = 4:
 *   *               *
 *   * *           * *
 *   * * *       * * *
 *   * * * *   * * * *
 *   * * * *   * * * *
 *   * * *       * * *
 *   * *           * *
 *   *               *
 *
 * Approach: 2n rows. Each row has three sections:
 *   1. Left wing: `count` stars (count = row in upper half, 2n - row + 1 in lower)
 *   2. Middle gap: 2 * (n - count) spaces
 *   3. Right wing: `count` stars
 *
 * The middle gap shrinks as the wings grow, vanishing at the two midline
 * rows where count == n.
 */
public class Q08_ButterflyPattern {

    public static void print(int n) {
        for (int row = 1; row <= 2 * n; row++) {
            // Wing length grows then shrinks symmetrically around the midline.
            int count = (row <= n) ? row : 2 * n - row + 1;

            // Left wing.
            for (int c = 1; c <= count; c++) System.out.print("* ");

            // Middle gap: enough spaces to push the right wing to the
            // outer edge. Each "* " is 2 chars wide, so we use double
            // spaces to keep alignment.
            for (int s = 1; s <= 2 * (n - count); s++) System.out.print("  ");

            // Right wing.
            for (int c = 1; c <= count; c++) System.out.print("* ");

            System.out.println();
        }
    }

    public static void main(String[] args) {
        print(4);
    }
}
