package dsa.heaps;

import java.util.PriorityQueue;

/**
 * LeetCode 215 - Kth Largest Element in an Array.
 *
 * Problem: Return the k-th largest element (1-indexed in the sorted-desc
 * sense — i.e. the largest is k=1, the runner-up is k=2, etc.).
 *
 * Approach: Maintain a MIN-HEAP of size k.
 *   - Push everything in.
 *   - Whenever the heap exceeds size k, evict the minimum.
 *   - At the end, the heap holds the top-k largest values, and the
 *     minimum of those is the k-th largest.
 *
 * Why a min-heap of size k (not a max-heap of size n): smaller heap, so
 * each push/pop is O(log k) instead of O(log n). Total O(n log k) and
 * O(k) space — better for large n with small k.
 *
 * Time: O(n log k). Space: O(k).
 */
public class Q02_KthLargestElement {

    public static int findKthLargest(int[] nums, int k) {
        // Min-heap holding at most k elements. The root is the smallest
        // among the top-k seen so far — i.e. the current candidate for
        // the kth largest.
        PriorityQueue<Integer> heap = new PriorityQueue<>();

        for (int n : nums) {
            heap.offer(n);
            // If we now have more than k elements, the smallest of them
            // can't be in the final top-k — drop it.
            if (heap.size() > k) heap.poll();
        }

        return heap.peek();
    }

    public static void main(String[] args) {
        System.out.println(findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));  // 5
        System.out.println(findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));  // 4
    }
}
