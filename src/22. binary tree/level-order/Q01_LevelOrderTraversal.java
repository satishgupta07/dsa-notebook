package dsa.binarytree.levelorder;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * LeetCode 102 - Binary Tree Level Order Traversal.
 *
 * Problem: Return the values of nodes at each level, top-to-bottom and
 * left-to-right.
 *
 * Approach: Breadth-first search with a queue.
 *   - Enqueue the root.
 *   - At each iteration, snapshot the queue's current size — that's how
 *     many nodes belong to this level. Drain exactly that many; for each,
 *     emit its value and enqueue its non-null children.
 *   - The size snapshot is what gives us the per-level grouping.
 *
 * Time: O(n) — each node is enqueued and dequeued once.
 * Space: O(w) where w is the tree's maximum width (queue at peak).
 */
public class Q01_LevelOrderTraversal {

    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if (root == null) return res;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        while (!q.isEmpty()) {
            // Snapshot the size BEFORE we start consuming. Enqueueing
            // children below doesn't affect this level's node count.
            int levelSize = q.size();
            List<Integer> level = new ArrayList<>(levelSize);

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = q.poll();
                level.add(node.val);
                if (node.left != null)  q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }

            res.add(level);
        }

        return res;
    }

    public static void main(String[] args) {
        //     3
        //    / \
        //   9  20
        //      /  \
        //     15   7
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        System.out.println(levelOrder(root));   // [[3], [9, 20], [15, 7]]
    }
}
