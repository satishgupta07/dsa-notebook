package dsa.heaps;

import java.util.ArrayList;
import java.util.List;

/**
 * Min-Heap implementation (sourced from Java_Codes/HEAP/Heap.java, ported
 * with comments). A binary heap stored implicitly in an ArrayList:
 *   - parent(i) = (i - 1) / 2
 *   - left(i)   = 2 * i + 1
 *   - right(i)  = 2 * i + 2
 *
 * The min-heap invariant: the value at every node is ≤ the values of its
 * children. This places the minimum at index 0.
 *
 * In production code you'd use Java's `PriorityQueue<Integer>`. This file
 * exists for understanding what it does under the hood.
 *
 * Operations:
 *   add(x)  — insert and sift up. O(log n).
 *   peek()  — view min. O(1).
 *   poll()  — remove min and sift down. O(log n).
 */
public class Q01_MinHeap {

    private final List<Integer> data = new ArrayList<>();

    /** Insert x and restore heap order by sifting it upward. */
    public void add(int x) {
        data.add(x);
        siftUp(data.size() - 1);
    }

    /** Return the minimum without removing it. */
    public int peek() {
        if (data.isEmpty()) throw new IllegalStateException("heap is empty");
        return data.get(0);
    }

    /** Remove and return the minimum. */
    public int poll() {
        if (data.isEmpty()) throw new IllegalStateException("heap is empty");

        int min = data.get(0);
        // Replace the root with the last leaf, then shrink the array.
        // This is cheaper than shifting everything; it just costs one
        // sift-down to restore the heap property.
        int last = data.remove(data.size() - 1);
        if (!data.isEmpty()) {
            data.set(0, last);
            siftDown(0);
        }
        return min;
    }

    public int size() {
        return data.size();
    }

    public boolean isEmpty() {
        return data.isEmpty();
    }

    /** Move data[i] up while it's smaller than its parent. */
    private void siftUp(int i) {
        while (i > 0) {
            int p = (i - 1) / 2;
            if (data.get(i) >= data.get(p)) return;  // heap property holds
            swap(i, p);
            i = p;
        }
    }

    /** Move data[i] down while one of its children is smaller. */
    private void siftDown(int i) {
        int n = data.size();
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            if (left < n && data.get(left) < data.get(smallest))   smallest = left;
            if (right < n && data.get(right) < data.get(smallest)) smallest = right;

            if (smallest == i) return;  // heap property holds
            swap(i, smallest);
            i = smallest;
        }
    }

    private void swap(int i, int j) {
        int t = data.get(i);
        data.set(i, data.get(j));
        data.set(j, t);
    }

    public static void main(String[] args) {
        Q01_MinHeap h = new Q01_MinHeap();
        for (int x : new int[]{5, 3, 8, 1, 4, 9, 2}) h.add(x);

        // Drain the heap; values come out in ascending order.
        StringBuilder sb = new StringBuilder("[");
        while (!h.isEmpty()) {
            sb.append(h.poll());
            if (!h.isEmpty()) sb.append(", ");
        }
        System.out.println(sb.append(']'));   // [1, 2, 3, 4, 5, 8, 9]
    }
}
