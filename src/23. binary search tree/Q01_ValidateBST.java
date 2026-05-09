package dsa.bst;

/**
 * LeetCode 98 - Validate Binary Search Tree.
 *
 * Problem: A BST satisfies — for every node — that ALL values in the left
 * subtree are < node.val AND all values in the right subtree are > node.val.
 * Return true if the given tree obeys this everywhere.
 *
 * Common bug: only checking node.left.val < node.val < node.right.val.
 * That's a LOCAL check; BST validity is GLOBAL — every value in the left
 * subtree must be < node.val, not just the immediate child.
 *
 * Approach: pass down (min, max) bounds. The root has bounds (-∞, +∞).
 * When recursing left, the new upper bound becomes node.val; when
 * recursing right, the new lower bound becomes node.val.
 *
 * Time: O(n). Space: O(h) recursion.
 */
public class Q01_ValidateBST {

    public static boolean isValidBST(TreeNode root) {
        // Use Long bounds so we can represent -∞ / +∞ even when the tree
        // contains Integer.MIN_VALUE or MAX_VALUE.
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private static boolean validate(TreeNode node, long min, long max) {
        // Empty subtree is trivially valid.
        if (node == null) return true;

        // Current node must lie strictly inside (min, max).
        if (node.val <= min || node.val >= max) return false;

        // Left subtree's values must be < node.val (so max is tightened).
        // Right subtree's values must be > node.val (so min is tightened).
        return validate(node.left, min, node.val)
            && validate(node.right, node.val, max);
    }

    public static void main(String[] args) {
        //     2          5
        //    / \        / \
        //   1   3      1   4
        //                 / \
        //                3   6
        TreeNode valid = new TreeNode(2);
        valid.left = new TreeNode(1);
        valid.right = new TreeNode(3);

        TreeNode invalid = new TreeNode(5);
        invalid.left = new TreeNode(1);
        invalid.right = new TreeNode(4);
        invalid.right.left = new TreeNode(3);
        invalid.right.right = new TreeNode(6);

        System.out.println(isValidBST(valid));    // true
        System.out.println(isValidBST(invalid));  // false (3 < 5 violates the global rule)
    }
}
