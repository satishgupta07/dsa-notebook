package dsa.greedy;

import java.util.Arrays;

/**
 * LeetCode 435 - Non-overlapping Intervals.
 *
 * Problem: Given a collection of intervals, return the minimum number you
 * must remove so the remaining intervals don't overlap.
 *
 * Approach: Greedy — sort by END time. Walk through; whenever an interval
 * starts BEFORE the last kept interval's end, it overlaps and we must
 * remove ONE of the two. Removing the current one (the later-ending) is
 * always at least as good as removing the previous, because keeping the
 * earlier-ending interval leaves more room for future intervals.
 *
 * This is the classic "Activity Selection" / "Earliest Deadline First"
 * greedy proof.
 *
 * Time: O(n log n) sort. Space: O(1) extra (in-place sort).
 */
public class Q03_NonOverlappingIntervals {

    public static int eraseOverlapIntervals(int[][] intervals) {
        if (intervals.length == 0) return 0;

        // Sort by ending time. Earliest-finishing intervals first.
        // Use Integer.compare to avoid overflow — a[1] - b[1] silently
        // wraps when both are near Integer.MAX/MIN_VALUE.
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));

        int removed = 0;
        int lastEnd = intervals[0][1];

        // Skip i = 0 since we just took it as the first kept interval.
        for (int i = 1; i < intervals.length; i++) {
            if (intervals[i][0] < lastEnd) {
                // Overlaps with the last kept interval — must remove one.
                // Greedy choice: drop the current (later-ending) one.
                removed++;
            } else {
                // No overlap — keep this one and update lastEnd.
                lastEnd = intervals[i][1];
            }
        }

        return removed;
    }

    public static void main(String[] args) {
        System.out.println(eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}, {3, 4}, {1, 3}}));  // 1
        System.out.println(eraseOverlapIntervals(new int[][]{{1, 2}, {1, 2}, {1, 2}}));          // 2
        System.out.println(eraseOverlapIntervals(new int[][]{{1, 2}, {2, 3}}));                  // 0
    }
}
