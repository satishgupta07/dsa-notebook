package dsa.backtracking;

/**
 * LeetCode 79 - Word Search.
 *
 * Problem: Given an m x n grid of characters and a target word, return
 * true if the word can be constructed from letters of sequentially
 * adjacent cells (horizontal or vertical neighbours). Each cell may be
 * used at most once per path.
 *
 * Approach: DFS + backtracking. Try every cell as a starting point. From
 * a starting cell, walk to a neighbour if it matches the next character.
 * Mark cells as visited by mutating them to '#' (saves a separate visited
 * array); restore on the way back so other starting points and other
 * branches can still use the cell.
 *
 * Time: O(m * n * 4^L) worst case, where L = word length. Space: O(L)
 * recursion depth.
 */
public class Q03_WordSearch {

    public static boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        // Try each cell as the starting position. As soon as one DFS path
        // succeeds, propagate `true` upward.
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (dfs(board, r, c, word, 0)) return true;
            }
        }
        return false;
    }

    private static boolean dfs(char[][] board, int r, int c, String word, int i) {
        // Reached the end of the word — full match found.
        if (i == word.length()) return true;

        // Out-of-bounds or character mismatch (also catches the '#' marker
        // for cells already in the current path).
        if (r < 0 || r >= board.length || c < 0 || c >= board[0].length
                || board[r][c] != word.charAt(i)) {
            return false;
        }

        // Mark visited so the four recursive calls below cannot revisit
        // this cell within the SAME path. '#' is an arbitrary sentinel
        // that won't equal any input character.
        char saved = board[r][c];
        board[r][c] = '#';

        // Probe the four neighbours; any success short-circuits.
        boolean found = dfs(board, r + 1, c, word, i + 1)
                     || dfs(board, r - 1, c, word, i + 1)
                     || dfs(board, r, c + 1, word, i + 1)
                     || dfs(board, r, c - 1, word, i + 1);

        // Restore the cell so future starting points / branches can use it.
        board[r][c] = saved;
        return found;
    }

    public static void main(String[] args) {
        char[][] board = {
            {'A', 'B', 'C', 'E'},
            {'S', 'F', 'C', 'S'},
            {'A', 'D', 'E', 'E'}
        };
        System.out.println(exist(board, "ABCCED"));  // true
        System.out.println(exist(board, "SEE"));     // true
        System.out.println(exist(board, "ABCB"));    // false
    }
}
