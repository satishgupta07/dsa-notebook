package dsa.foundation.patterns;

/**
 * Pascal's Triangle (related to LeetCode 118 - Pascal's Triangle).
 *
 * For n = 5:
 *   1
 *   1 1
 *   1 2 1
 *   1 3 3 1
 *   1 4 6 4 1
 *
 * Approach: each row is computed in O(row) using the binomial-coefficient
 * recurrence:
 *   c(line, 0) = 1
 *   c(line, i) = c(line, i - 1) * (line - i) / i
 * which derives directly from C(n, k) = C(n, k-1) * (n - k + 1) / k.
 *
 * No 2D buffer needed — we generate the row inline.
 */
public class Q07_PascalTriangle {

    public static void print(int n) {
        for (int line = 1; line <= n; line++) {
            // Each row starts at C(line-1, 0) = 1.
            int c = 1;
            for (int i = 1; i <= line; i++) {
                System.out.print(c + " ");
                // Update c to the next binomial coefficient on this row.
                // For row r, C(r, k) = C(r, k-1) * (r - k + 1) / k. Here
                // `line - i` and `i` reflect that recurrence.
                c = c * (line - i) / i;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        print(5);
    }
}
