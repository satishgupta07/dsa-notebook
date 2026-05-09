package dsa.binarytree.preorder;

/**
 * LeetCode 226 - Invert Binary Tree.
 *
 * Problem: Mirror the binary tree (every node's left and right subtrees
 * swap places). Return the new root.
 *
 * Approach: Pre-order DFS — swap the children at the current node, then
 * recurse into the (now-swapped) subtrees. Pre-order is natural here
 * because the swap happens BEFORE diving into either subtree, but the
 * problem also works with post-order (swap after recursing).
 *
 * Time: O(n). Space: O(h) recursion stack.
 */
public class Q02_InvertTree {

    public static TreeNode invertTree(TreeNode root) {
        if (root == null) return null;

        // Swap the children — preorder action (do at root first).
        TreeNode tmp = root.left;
        root.left = root.right;
        root.right = tmp;

        // Recurse into both subtrees (now relocated by the swap).
        invertTree(root.left);
        invertTree(root.right);

        return root;
    }

    public static void main(String[] args) {
        //     4                  4
        //    / \                / \
        //   2   7    →         7   2
        //  / \ / \             / \ / \
        // 1  3 6  9           9  6 3  1
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(9);

        invertTree(root);

        // Verify with a preorder walk.
        System.out.println(Q01_PreorderTraversal.preorder(root));  // [4, 7, 9, 6, 2, 3, 1]
    }
}
