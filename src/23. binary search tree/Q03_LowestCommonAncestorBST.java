package dsa.bst;

/**
 * LeetCode 235 - Lowest Common Ancestor of a Binary Search Tree.
 *
 * Problem: Given a BST and two existing nodes p and q, return their LCA.
 *
 * Approach: Walk down the BST exploiting the ordering invariant.
 *   - If both p and q are LESS than the current node, both ancestors lie
 *     in the LEFT subtree → descend left.
 *   - If both are GREATER, descend right.
 *   - Otherwise the current node sits between (or at) p and q — that's
 *     the LCA, the first node where the paths to p and q diverge.
 *
 * This is faster than the generic binary-tree LCA (LC 236) because the
 * BST structure tells us which way to go without exploring both subtrees.
 *
 * Time: O(h). Space: O(1) (iterative).
 */
public class Q03_LowestCommonAncestorBST {

    public static TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode curr = root;

        while (curr != null) {
            if (p.val < curr.val && q.val < curr.val) {
                // Both targets are in the left subtree.
                curr = curr.left;
            } else if (p.val > curr.val && q.val > curr.val) {
                // Both are in the right subtree.
                curr = curr.right;
            } else {
                // Targets diverge here (or one IS curr) — this is the LCA.
                return curr;
            }
        }

        return null;  // shouldn't happen if p, q are in the tree
    }

    public static void main(String[] args) {
        //         6
        //        / \
        //       2   8
        //      / \ / \
        //     0  4 7  9
        //       / \
        //      3   5
        TreeNode root = new TreeNode(6);
        root.left = new TreeNode(2);
        root.right = new TreeNode(8);
        root.left.left = new TreeNode(0);
        root.left.right = new TreeNode(4);
        root.left.right.left = new TreeNode(3);
        root.left.right.right = new TreeNode(5);
        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(9);

        TreeNode p = root.left;             // 2
        TreeNode q = root.right;            // 8
        System.out.println(lowestCommonAncestor(root, p, q).val);  // 6

        TreeNode p2 = root.left;            // 2
        TreeNode q2 = root.left.right;      // 4
        System.out.println(lowestCommonAncestor(root, p2, q2).val); // 2
    }
}
