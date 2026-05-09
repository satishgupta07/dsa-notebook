package dsa.binarytree.levelorder;

import java.util.LinkedList;
import java.util.Queue;

/**
 * LeetCode 104 - Maximum Depth of Binary Tree (BFS variant).
 *
 * Problem: Return the maximum depth (number of nodes on the longest
 * root-to-leaf path).
 *
 * Approach: BFS counts levels naturally. Increment a depth counter once
 * per level (drained-from-queue group). When the queue empties, the
 * counter holds the depth.
 *
 * (A simpler recursive DFS solution exists — see the post-order folder.)
 *
 * Time: O(n). Space: O(w) for the queue at peak width.
 */
public class Q02_MaxDepth {

    public static int maxDepth(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);
        int depth = 0;

        while (!q.isEmpty()) {
            // Each pass through the outer loop drains exactly one level.
            int size = q.size();
            for (int i = 0; i < size; i++) {
                TreeNode node = q.poll();
                if (node.left != null)  q.offer(node.left);
                if (node.right != null) q.offer(node.right);
            }
            depth++;
        }

        return depth;
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(9);
        root.right = new TreeNode(20);
        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        System.out.println(maxDepth(root));  // 3
    }
}
