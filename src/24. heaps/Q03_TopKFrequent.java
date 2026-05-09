package dsa.heaps;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * LeetCode 347 - Top K Frequent Elements.
 *
 * Problem: Return the k most frequent elements in nums (any order).
 *
 * Approach: Count + heap.
 *   1. Tally frequencies in a HashMap.
 *   2. Push entries into a MIN-heap keyed by frequency, evicting
 *      whenever size exceeds k. Same trick as Kth Largest Element —
 *      keep only the top-k frequent.
 *   3. Drain the heap into the output array.
 *
 * Time: O(n log k). Space: O(n + k).
 */
public class Q03_TopKFrequent {

    public static int[] topKFrequent(int[] nums, int k) {
        // Step 1 — frequency tally.
        Map<Integer, Integer> freq = new HashMap<>();
        for (int n : nums) freq.merge(n, 1, Integer::sum);

        // Step 2 — min-heap of size k, keyed by frequency.
        // Compare by frequency so the LEAST frequent sits at the root,
        // ready to be evicted when we exceed size k.
        // Use Integer.compare to avoid overflow on adversarial inputs
        // (a[1] - b[1] silently wraps near Integer.MAX/MIN_VALUE).
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));

        for (Map.Entry<Integer, Integer> e : freq.entrySet()) {
            heap.offer(new int[]{e.getKey(), e.getValue()});
            if (heap.size() > k) heap.poll();
        }

        // Step 3 — drain the heap into the output.
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = heap.poll()[0];
        }
        return result;
    }

    public static void main(String[] args) {
        // Order of the result is unspecified, so {1, 2} or {2, 1} both work.
        for (int v : topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)) System.out.print(v + " ");
        System.out.println();  // "2 1" or "1 2"
    }
}
