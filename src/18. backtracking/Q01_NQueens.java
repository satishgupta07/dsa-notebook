package dsa.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * LeetCode 51 - N-Queens.
 *
 * Problem: Place n queens on an n x n chessboard so that no two attack each
 * other (no two share the same row, column, or diagonal). Return all
 * distinct solutions.
 *
 * Approach: Row-by-row backtracking.
 *   - Try every column as a candidate for the queen on row r.
 *   - Track three sets of "attacked" axes:
 *       cols       — columns already occupied
 *       diag1      — the "/" diagonals, identified by (row + col)
 *       diag2      — the "\" diagonals, identified by (row - col)
 *     A column c is safe for row r iff none of the three sets currently
 *     mark it.
 *   - When the queen on row r is placed, recurse on row r + 1; on return,
 *     undo the marks (classic choose / explore / unchoose).
 *
 * Time: O(n!) — bounded by the number of valid permutations of column
 * choices. Space: O(n) recursion + O(n) per board snapshot.
 */
public class Q01_NQueens {

    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> res = new ArrayList<>();
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');

        // queenCol[r] is the column of the queen on row r — used to render
        // the board cheaply when a solution is found.
        boolean[] cols = new boolean[n];
        boolean[] diag1 = new boolean[2 * n];   // r + c keys
        boolean[] diag2 = new boolean[2 * n];   // r - c + n keys (offset to avoid negatives)

        backtrack(0, n, board, cols, diag1, diag2, res);
        return res;
    }

    private static void backtrack(int row, int n, char[][] board,
                                  boolean[] cols, boolean[] diag1, boolean[] diag2,
                                  List<List<String>> res) {
        if (row == n) {
            // Reached the bottom: snapshot the board into the result list.
            List<String> snapshot = new ArrayList<>();
            for (char[] r : board) snapshot.add(new String(r));
            res.add(snapshot);
            return;
        }

        for (int col = 0; col < n; col++) {
            // Skip any column / diagonal under attack.
            if (cols[col] || diag1[row + col] || diag2[row - col + n]) continue;

            // Choose: place the queen and mark the three axes.
            board[row][col] = 'Q';
            cols[col] = diag1[row + col] = diag2[row - col + n] = true;

            // Explore the next row.
            backtrack(row + 1, n, board, cols, diag1, diag2, res);

            // Unchoose: remove the queen and clear the marks.
            board[row][col] = '.';
            cols[col] = diag1[row + col] = diag2[row - col + n] = false;
        }
    }

    public static void main(String[] args) {
        for (List<String> solution : solveNQueens(4)) {
            for (String row : solution) System.out.println(row);
            System.out.println();
        }
        // .Q..      ..Q.
        // ...Q      Q...
        // Q...      ...Q
        // ..Q.      .Q..
    }
}
