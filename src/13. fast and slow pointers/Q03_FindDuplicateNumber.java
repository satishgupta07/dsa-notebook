package dsa.fastslow;

/**
 * LeetCode 287 - Find the Duplicate Number.
 *
 * Problem: An array of n + 1 integers contains values from the range
 * [1, n]. Exactly one value appears two or more times. Find the duplicate
 * WITHOUT modifying the array and using O(1) extra space.
 *
 * Approach: Floyd's cycle detection on a "function graph".
 *
 * Why this works: think of the array as a function f(i) = nums[i]. Start
 * at index 0 and repeatedly apply f. Because values are in [1, n] but
 * indices include 0, this traversal must cycle (pigeonhole). Crucially,
 * the duplicate value is the unique "entry point" of that cycle — every
 * index pointing TO the duplicate provides a second predecessor, which is
 * the only way a cycle can form.
 *
 * Two-phase Floyd:
 *   Phase 1 — Move slow by f, fast by f∘f, until they meet inside the cycle.
 *   Phase 2 — Reset one pointer to start. Walk both at speed 1; they meet
 *             at the cycle entrance, which is the duplicate value.
 *
 * Time: O(n). Space: O(1).
 */
public class Q03_FindDuplicateNumber {

    public static int findDuplicate(int[] nums) {
        // Phase 1: find a meeting point inside the cycle.
        int slow = nums[0];
        int fast = nums[0];

        // do-while because slow == fast initially (both at nums[0]).
        do {
            slow = nums[slow];          // one application of f
            fast = nums[nums[fast]];    // two applications of f
        } while (slow != fast);

        // Phase 2: locate the cycle entrance.
        // Reset slow to the start; both walk at the same speed. The
        // distance from the start to the entrance equals the distance from
        // the meeting point to the entrance (mathematically guaranteed by
        // Floyd's argument), so they collide at the entrance.
        slow = nums[0];
        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        return slow;
    }

    public static void main(String[] args) {
        System.out.println(findDuplicate(new int[]{1, 3, 4, 2, 2}));  // 2
        System.out.println(findDuplicate(new int[]{3, 1, 3, 4, 2}));  // 3
    }
}
