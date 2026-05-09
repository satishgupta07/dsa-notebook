package dsa.arrays;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Problem: An element is a "leader" if it is greater than (or equal to)
 * every element to its right. The rightmost element is always a leader.
 * Return all leaders in their original order.
 *
 * The right-to-left running-max pattern shown here also powers problems
 * like LeetCode 1475 - Final Prices With a Special Discount.
 *
 * Approach: Walk the array right-to-left. Maintain the running maximum of
 * the suffix processed so far. Any element ≥ running max is a leader.
 * Because we collected them right-to-left, reverse before returning to
 * restore original order.
 *
 * Time: O(n). Space: O(n) for the output list (O(1) extra otherwise).
 */
public class Q08_LeadersInArray {

    public static List<Integer> leaders(int[] arr) {
        List<Integer> res = new ArrayList<>();
        // Largest value seen so far when scanning right-to-left.
        int max = Integer.MIN_VALUE;

        for (int i = arr.length - 1; i >= 0; i--) {
            if (arr[i] >= max) {
                // This element dominates everything to its right → leader.
                res.add(arr[i]);
                max = arr[i];   // and updates the running suffix max
            }
        }

        // We collected leaders in reverse order; flip to original order.
        Collections.reverse(res);
        return res;
    }

    public static void main(String[] args) {
        System.out.println(leaders(new int[]{16, 17, 4, 3, 5, 2}));  // [17, 5, 2]
        System.out.println(leaders(new int[]{1, 2, 3, 4, 0}));       // [4, 0]
    }
}
