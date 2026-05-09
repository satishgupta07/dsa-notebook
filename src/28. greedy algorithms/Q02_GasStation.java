package dsa.greedy;

/**
 * LeetCode 134 - Gas Station.
 *
 * Problem: A circular route with n gas stations. gas[i] is fuel available;
 * cost[i] is fuel needed to drive from station i to station i+1. Return
 * the starting station index that lets you complete the loop, or -1 if
 * impossible. Solution is unique when one exists.
 *
 * Approach: Two greedy observations.
 *   1. If sum(gas) < sum(cost), no station can complete the loop.
 *   2. If we begin at some `start` and the running tank goes negative
 *      while at index i, then NO station in [start, i] could have been
 *      the answer — every prefix sum of (gas - cost) starting from those
 *      stations is at least as low as the one we just observed. So jump
 *      `start` to i + 1 and reset the tank.
 *
 * One pass over the array. Time: O(n). Space: O(1).
 */
public class Q02_GasStation {

    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int totalDiff = 0;     // sum of gas - cost across the whole array
        int tank = 0;          // running tank for the current candidate start
        int start = 0;

        for (int i = 0; i < gas.length; i++) {
            int diff = gas[i] - cost[i];
            totalDiff += diff;
            tank += diff;

            // If we ran out of fuel BEFORE reaching i+1, no station in
            // [start..i] can be the answer. Reset and try i+1.
            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }

        // If total gas can't cover total cost, no answer exists.
        return totalDiff >= 0 ? start : -1;
    }

    public static void main(String[] args) {
        System.out.println(canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2}));  // 3
        System.out.println(canCompleteCircuit(new int[]{2, 3, 4}, new int[]{3, 4, 3}));              // -1
    }
}
