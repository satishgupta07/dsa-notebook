package dsa.graphbfs;

import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 200 - Number of Islands.
 *
 * Problem: A 2D grid contains '1' (land) and '0' (water). An island is a
 * connected component of '1's joined horizontally or vertically. Count
 * the number of islands.
 *
 * Approach: Scan the grid. Whenever we find an unvisited '1', that's a
 * new island — increment the count and BFS-flood the entire component,
 * marking every visited cell as '0' so we don't re-count it later.
 *
 * Time: O(m * n) — each cell is enqueued and dequeued at most once.
 * Space: O(min(m, n)) for the queue at peak (frontier of a BFS level).
 */
public class Q01_NumberOfIslands {

    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public static int numIslands(char[][] grid) {
        if (grid.length == 0) return 0;
        int m = grid.length;
        int n = grid[0].length;
        int count = 0;

        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == '1') {
                    // Found a new island — bfs-flood it and bump the counter.
                    bfsFlood(grid, r, c);
                    count++;
                }
            }
        }
        return count;
    }

    private static void bfsFlood(char[][] grid, int sr, int sc) {
        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{sr, sc});
        // Sink the starting cell immediately. Marking on enqueue (not on
        // dequeue) prevents the same cell from being added multiple times
        // by different neighbours.
        grid[sr][sc] = '0';

        while (!q.isEmpty()) {
            int[] cell = q.poll();

            for (int[] d : DIRS) {
                int nr = cell[0] + d[0];
                int nc = cell[1] + d[1];

                // In bounds AND still land → enqueue and sink.
                if (nr >= 0 && nr < grid.length
                        && nc >= 0 && nc < grid[0].length
                        && grid[nr][nc] == '1') {
                    grid[nr][nc] = '0';
                    q.offer(new int[]{nr, nc});
                }
            }
        }
    }

    public static void main(String[] args) {
        char[][] g1 = {
            {'1', '1', '1', '1', '0'},
            {'1', '1', '0', '1', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '0', '0', '0'}
        };
        System.out.println(numIslands(g1));  // 1

        char[][] g2 = {
            {'1', '1', '0', '0', '0'},
            {'1', '1', '0', '0', '0'},
            {'0', '0', '1', '0', '0'},
            {'0', '0', '0', '1', '1'}
        };
        System.out.println(numIslands(g2));  // 3
    }
}
