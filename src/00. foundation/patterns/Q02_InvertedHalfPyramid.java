package dsa.foundation.patterns;

/**
 * Inverted Half Pyramid (left-aligned, top-heavy).
 *
 * For n = 5:
 *   * * * * *
 *   * * * *
 *   * * *
 *   * *
 *   *
 *
 * Approach: outer loop counts down — row goes from n to 1. Inner loop
 * prints `row` stars. Equivalent to flipping HalfPyramid upside down.
 */
public class Q02_InvertedHalfPyramid {

    public static void print(int n) {
        // Walk rows from n down to 1. The number of stars equals the row
        // counter, so each successive row has one fewer.
        for (int row = n; row >= 1; row--) {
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
