package dsa.graphdfs;

/**
 * LeetCode 200 - Number of Islands (DFS variant).
 *
 * Problem: Count connected components of '1's in a 2D grid (4-directional).
 *
 * Approach: Same outer scan as the BFS solution, but the flood-fill is a
 * recursive DFS that sinks land it visits in place. DFS uses the call
 * stack instead of an explicit queue.
 *
 * (BFS counterpart lives in [`26. graph - bfs/Q01_NumberOfIslands.java`](../26.%20graph%20-%20bfs/Q01_NumberOfIslands.java).
 * Use BFS when the call stack risks blowing up on a very tall island.)
 *
 * Time: O(m * n). Space: O(m * n) worst-case recursion (snake-shaped island).
 */
public class Q01_NumberOfIslandsDFS {

    public static int numIslands(char[][] grid) {
        if (grid.length == 0) return 0;
        int count = 0;

        for (int r = 0; r < grid.length; r++) {
            for (int c = 0; c < grid[0].length; c++) {
                if (grid[r][c] == '1') {
                    sink(grid, r, c);
                    count++;
                }
            }
        }
        return count;
    }

    /** DFS flood-fill — sink the island reachable from (r, c). */
    private static void sink(char[][] grid, int r, int c) {
        // Out of bounds or already water → stop.
        if (r < 0 || r >= grid.length
                || c < 0 || c >= grid[0].length
                || grid[r][c] != '1') {
            return;
        }

        // Sink the current cell BEFORE recursing — this is what guarantees
        // we don't infinite-loop between two adjacent land cells.
        grid[r][c] = '0';

        // Recurse in four directions.
        sink(grid, r + 1, c);
        sink(grid, r - 1, c);
        sink(grid, r, c + 1);
        sink(grid, r, c - 1);
    }

    public static void main(String[] args) {
        char[][] g = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        System.out.println(numIslands(g));  // 3
    }
}
