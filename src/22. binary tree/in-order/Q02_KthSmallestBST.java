package dsa.binarytree.inorder;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 230 - Kth Smallest Element in a BST.
 *
 * Problem: Given a BST and an integer k, return the k-th smallest value.
 *
 * Approach: Iterative inorder traversal — emits BST values in ascending
 * order. Stop after emitting k values; the k-th is the answer. This is
 * better than fully traversing because we early-exit at depth k.
 *
 * Time: O(h + k) where h is tree height. Space: O(h) stack.
 */
public class Q02_KthSmallestBST {

    public static int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;

        while (curr != null || !stack.isEmpty()) {
            // Walk left to the smallest unvisited node, stacking ancestors.
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            // Pop the next smallest. Decrement k; if zero, this is the
            // k-th smallest and we can return immediately.
            curr = stack.pop();
            if (--k == 0) return curr.val;

            // Otherwise, pivot into its right subtree to continue inorder.
            curr = curr.right;
        }

        return -1;  // unreachable when k is valid
    }

    public static void main(String[] args) {
        //       3
        //      / \
        //     1   4
        //      \
        //       2
        TreeNode root = new TreeNode(3);
        root.left = new TreeNode(1);
        root.right = new TreeNode(4);
        root.left.right = new TreeNode(2);

        System.out.println(kthSmallest(root, 1));  // 1
        System.out.println(kthSmallest(root, 3));  // 3
    }
}
