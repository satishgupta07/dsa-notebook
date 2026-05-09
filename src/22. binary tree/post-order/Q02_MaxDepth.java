package dsa.binarytree.postorder;

/**
 * LeetCode 104 - Maximum Depth of Binary Tree (post-order DFS).
 *
 * Problem: Return the longest root-to-leaf path length (in nodes).
 *
 * Approach: Post-order DFS. The depth at a node depends on the depths of
 * its two subtrees, so we must finish both before we can answer for the
 * node — exactly the post-order discipline.
 *
 *   maxDepth(node) = 1 + max(maxDepth(left), maxDepth(right))
 *   maxDepth(null) = 0
 *
 * Time: O(n). Space: O(h) recursion.
 */
public class Q02_MaxDepth {

    public static int maxDepth(TreeNode root) {
        // Base case: a null node contributes zero depth.
        if (root == null) return 0;

        // Recurse into BOTH subtrees first (post-order behaviour) ...
        int left = maxDepth(root.left);
        int right = maxDepth(root.right);

        // ... then combine the children's answers into the node's answer.
        return 1 + Math.max(left, right);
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
