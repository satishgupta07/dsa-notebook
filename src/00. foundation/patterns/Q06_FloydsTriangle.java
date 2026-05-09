package dsa.foundation.patterns;

/**
 * Floyd's Triangle — natural numbers laid out in a triangle.
 *
 * For n = 5:
 *   1
 *   2 3
 *   4 5 6
 *   7 8 9 10
 *   11 12 13 14 15
 *
 * Approach: a single counter that just keeps incrementing across the
 * whole grid. Outer loop = row, inner loop = how many numbers go on
 * this row (which equals the row number).
 */
public class Q06_FloydsTriangle {

    public static void print(int n) {
        // Single running counter — never resets.
        int count = 1;

        for (int row = 1; row <= n; row++) {
            // Row r holds r numbers (1, then 2, then 3, ...).
            for (int col = 1; col <= row; col++) {
                System.out.print(count + " ");
                count++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        print(5);
    }
}
