package dsa.prefixsum;

/**
 * LeetCode 303 - Range Sum Query - Immutable.
 *
 * Problem: Given an integer array, support many queries of the form
 * sumRange(l, r) — the sum of elements between indices l and r inclusive.
 *
 * Approach: Precompute a prefix-sum array.
 *   prefix[i] = nums[0] + nums[1] + ... + nums[i - 1]
 * Then any range sum is one subtraction:
 *   sumRange(l, r) = prefix[r + 1] - prefix[l]
 * The +1 offset makes prefix[0] = 0, which simplifies the formula and lets
 * sumRange(0, r) work without a special case.
 *
 * Time: O(n) build, O(1) per query. Space: O(n) for the prefix array.
 */
public class Q01_RangeSumQuery {

    private final int[] prefix;

    public Q01_RangeSumQuery(int[] nums) {
        // Allocate one extra slot so prefix[0] == 0. This is the standard
        // "padded prefix sum" idiom and removes the need for if-checks.
        this.prefix = new int[nums.length + 1];

        // prefix[i + 1] = prefix[i] + nums[i]
        for (int i = 0; i < nums.length; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
    }

    public int sumRange(int left, int right) {
        // The sum of nums[left..right] is the difference of two prefixes.
        // Because prefix is padded, indexing with right + 1 is always safe.
        return prefix[right + 1] - prefix[left];
    }

    public static void main(String[] args) {
        Q01_RangeSumQuery rsq = new Q01_RangeSumQuery(new int[]{-2, 0, 3, -5, 2, -1});
        System.out.println(rsq.sumRange(0, 2));  // 1
        System.out.println(rsq.sumRange(2, 5));  // -1
        System.out.println(rsq.sumRange(0, 5));  // -3
    }
}
