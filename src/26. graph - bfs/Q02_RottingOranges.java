package dsa.graphbfs;

import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 994 - Rotting Oranges.
 *
 * Problem: An m x n grid where each cell is 0 (empty), 1 (fresh orange),
 * or 2 (rotten orange). Every minute, any fresh orange adjacent (4-dir)
 * to a rotten one becomes rotten. Return the minimum number of minutes
 * for all fresh oranges to rot, or -1 if impossible.
 *
 * Approach: Multi-source BFS. Start from EVERY rotten orange simultaneously.
 * Each BFS level corresponds to one minute of rot spreading. Count fresh
 * oranges initially; decrement as they rot; if any remain after BFS, it's
 * impossible.
 *
 * Why multi-source BFS, not DFS: BFS naturally produces "shortest distance
 * from any source", which is what minute-counting requires.
 *
 * Time: O(m * n). Space: O(m * n) worst case.
 */
public class Q02_RottingOranges {

    private static final int[][] DIRS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public static int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        Queue<int[]> q = new LinkedList<>();
        int fresh = 0;

        // Phase 1 — gather all initially rotten oranges as BFS sources,
        // and count the fresh ones we need to rot.
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                if (grid[r][c] == 2) q.offer(new int[]{r, c});
                else if (grid[r][c] == 1) fresh++;
            }
        }

        // No fresh oranges to begin with — already done.
        if (fresh == 0) return 0;

        int minutes = 0;

        // Phase 2 — multi-source BFS. Each iteration of the outer loop
        // processes all oranges that rot during one minute.
        while (!q.isEmpty() && fresh > 0) {
            int size = q.size();
            for (int i = 0; i < size; i++) {
                int[] cell = q.poll();
                for (int[] d : DIRS) {
                    int nr = cell[0] + d[0];
                    int nc = cell[1] + d[1];
                    // Only fresh oranges (1) become rotten.
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;
                        fresh--;
                        q.offer(new int[]{nr, nc});
                    }
                }
            }
            minutes++;   // one full level → one minute elapsed
        }

        // If any fresh oranges remain, they were unreachable from rot.
        return fresh == 0 ? minutes : -1;
    }

    public static void main(String[] args) {
        int[][] g = {
            {2, 1, 1},
            {1, 1, 0},
            {0, 1, 1}
        };
        System.out.println(orangesRotting(g));  // 4
    }
}
