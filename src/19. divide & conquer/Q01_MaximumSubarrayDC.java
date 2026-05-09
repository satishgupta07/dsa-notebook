package dsa.divideconquer;

/**
 * LeetCode 53 - Maximum Subarray (Divide & Conquer variant).
 *
 * Problem: Find the contiguous subarray with the largest sum.
 *
 * Approach: Classic divide-and-conquer. The maximum subarray of A[lo..hi]
 * must be one of three things:
 *   1. Entirely in the LEFT half  (A[lo..mid]) — solved recursively.
 *   2. Entirely in the RIGHT half (A[mid+1..hi]) — solved recursively.
 *   3. CROSSING the midpoint — must include A[mid] and A[mid+1]. The best
 *      crossing sum is the best left-extension ending at mid, plus the
 *      best right-extension starting at mid+1.
 * Combine in O(n) per level, log n levels → O(n log n) overall.
 *
 * (Kadane's algorithm in [09. kadane](../09.%20kadane%27s%20algorithm/) is
 * the O(n) DP solution to the same problem; this file showcases the D&C
 * mindset, which generalises to many divide-merge problems.)
 *
 * Time: O(n log n). Space: O(log n) recursion depth.
 */
public class Q01_MaximumSubarrayDC {

    public static int maxSubArray(int[] nums) {
        return solve(nums, 0, nums.length - 1);
    }

    private static int solve(int[] nums, int lo, int hi) {
        // Base case: single element — its own max.
        if (lo == hi) return nums[lo];

        int mid = lo + (hi - lo) / 2;

        // Recursively find the best in each half...
        int leftBest  = solve(nums, lo, mid);
        int rightBest = solve(nums, mid + 1, hi);

        // ...then compute the best subarray that STRADDLES the midpoint.
        int crossBest = bestCrossing(nums, lo, mid, hi);

        return Math.max(crossBest, Math.max(leftBest, rightBest));
    }

    /**
     * Best sum of a subarray that includes both A[mid] and A[mid + 1].
     * Walk left from mid and right from mid+1 to find the best extensions.
     */
    private static int bestCrossing(int[] nums, int lo, int mid, int hi) {
        // Best suffix sum ending at mid, walking left.
        int sum = 0, leftBest = Integer.MIN_VALUE;
        for (int i = mid; i >= lo; i--) {
            sum += nums[i];
            if (sum > leftBest) leftBest = sum;
        }

        // Best prefix sum starting at mid + 1, walking right.
        sum = 0;
        int rightBest = Integer.MIN_VALUE;
        for (int i = mid + 1; i <= hi; i++) {
            sum += nums[i];
            if (sum > rightBest) rightBest = sum;
        }

        // The crossing subarray is left half + right half stitched together.
        return leftBest + rightBest;
    }

    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));  // 6
        System.out.println(maxSubArray(new int[]{5, 4, -1, 7, 8}));                 // 23
    }
}
