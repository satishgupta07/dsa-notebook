package dsa.hashtables;

/**
 * LeetCode 169 - Majority Element.
 *
 * Problem: Given an array of size n, return the element that appears more
 * than n/2 times. The majority element is guaranteed to exist.
 *
 * Approach: Boyer-Moore Voting Algorithm — the optimal O(1)-space solution.
 *
 * Intuition: imagine each element casts a vote for itself (+1) and against
 * any different candidate (-1). Because the majority element has a strict
 * majority (> n/2 votes), even if every minority element votes against it,
 * its net vote total stays positive. So we can keep just one running
 * candidate and a counter:
 *   - if counter == 0, adopt the current element as the new candidate.
 *   - if it equals the candidate, ++count; otherwise --count.
 *
 * (A HashMap-based frequency count is also accepted on LC at O(n) time but
 * costs O(n) space — Boyer-Moore is the textbook optimal answer.)
 *
 * Time: O(n). Space: O(1).
 */
public class Q01_MajorityElement {

    public static int majorityElement(int[] nums) {
        int candidate = 0;
        int count = 0;

        for (int n : nums) {
            if (count == 0) {
                // No current candidate (all prior votes have cancelled).
                // Adopt this element as the new candidate.
                candidate = n;
            }
            // Tally a vote: +1 if it agrees, -1 if it disagrees.
            count += (n == candidate) ? 1 : -1;
        }

        // The problem guarantees a majority exists, so `candidate` must be
        // it. Otherwise we would need a verification pass.
        return candidate;
    }

    public static void main(String[] args) {
        System.out.println(majorityElement(new int[]{3, 2, 3}));              // 3
        System.out.println(majorityElement(new int[]{2, 2, 1, 1, 1, 2, 2}));  // 2
    }
}
