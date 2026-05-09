package dsa.graphdfs;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 207 - Course Schedule.
 *
 * Problem: numCourses courses (labelled 0..n-1) with prerequisite pairs
 * [a, b] meaning "to take a you must first take b". Return true if all
 * courses can be finished — i.e. the prerequisite graph has NO cycles.
 *
 * Approach: DFS-based cycle detection (3-colour algorithm).
 *   state[v] = 0 unvisited, 1 visiting (on the current DFS path),
 *              2 done   (fully explored, no cycles found through it).
 * If we encounter a "visiting" node during DFS, we've found a back edge —
 * therefore a cycle — so the schedule is impossible.
 *
 * (Kahn's algorithm with BFS + in-degrees is the topological-sort-based
 * alternative; both are O(V + E).)
 *
 * Time: O(V + E). Space: O(V + E) for the adjacency list + recursion.
 */
public class Q02_CourseSchedule {

    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        // Build adjacency list. Edge "must do b before a" → b → a.
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) adj.add(new ArrayList<>());
        for (int[] p : prerequisites) {
            adj.get(p[1]).add(p[0]);
        }

        int[] state = new int[numCourses];   // all 0 (unvisited) initially

        // Run DFS from every unvisited node — graph may be disconnected.
        for (int v = 0; v < numCourses; v++) {
            if (state[v] == 0 && hasCycle(v, adj, state)) {
                return false;
            }
        }
        return true;
    }

    private static boolean hasCycle(int v, List<List<Integer>> adj, int[] state) {
        // Mark "currently on DFS path".
        state[v] = 1;

        for (int nei : adj.get(v)) {
            if (state[nei] == 1) {
                // Encountered a node already on the current path → back
                // edge → cycle.
                return true;
            }
            if (state[nei] == 0 && hasCycle(nei, adj, state)) {
                return true;
            }
        }

        // Done exploring v. Any path through it is cycle-free.
        state[v] = 2;
        return false;
    }

    public static void main(String[] args) {
        System.out.println(canFinish(2, new int[][]{{1, 0}}));              // true
        System.out.println(canFinish(2, new int[][]{{1, 0}, {0, 1}}));      // false (cycle)
    }
}
