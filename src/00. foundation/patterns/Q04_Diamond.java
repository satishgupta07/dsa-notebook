package dsa.foundation.patterns;

/**
 * Q04_Diamond Pattern.
 *
 * For n = 3:
 *       *
 *     * * *
 *   * * * * *
 *     * * *
 *       *
 *
 * Approach: 2n-1 lines total. The "row" counter rises 1..n in the upper
 * half then falls n..1 in the lower half. On any line:
 *   - Leading spaces  : n - row
 *   - Stars            : 2 * row - 1
 * The trick is that the spaces/stars formulas are symmetric around the
 * middle row, so the same loop body works above and below.
 */
public class Q04_Diamond {

    public static void print(int n) {
        // Total lines = 2n - 1. Track an external "row" that grows then
        // shrinks at the midpoint.
        int row = 1;

        for (int line = 1; line <= 2 * n - 1; line++) {
            // Leading spaces — same formula as the full pyramid.
            for (int s = 1; s <= n - row; s++) System.out.print("  ");

            // Stars — same formula as the full pyramid.
            for (int c = 1; c <= 2 * row - 1; c++) System.out.print("* ");

            System.out.println();

            // First half (lines 1..n): row grows. Second half: row shrinks.
            if (line < n) row++;
            else row--;
        }
    }

    public static void main(String[] args) {
        print(3);
    }
}
