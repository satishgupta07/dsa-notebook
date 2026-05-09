package dsa.bst;

/**
 * LeetCode 701 - Insert into a Binary Search Tree.
 *
 * Problem: Insert a value into a BST and return the new root. Multiple
 * answers exist; any valid BST is accepted. The input value is guaranteed
 * not to already be in the tree.
 *
 * Approach: Standard BST insertion — at every node, decide left vs right
 * by comparison and recurse. When you fall off into a null child, that's
 * the insertion site; create the new node there.
 *
 * Time: O(h). Space: O(h) recursion.
 */
public class Q02_InsertIntoBST {

    public static TreeNode insertIntoBST(TreeNode root, int val) {
        // Empty subtree → val belongs here. Caller wires this back into
        // the parent's left/right pointer.
        if (root == null) return new TreeNode(val);

        if (val < root.val) {
            // Belongs in the left subtree by BST ordering.
            root.left = insertIntoBST(root.left, val);
        } else {
            // val > root.val (problem says val != root.val).
            root.right = insertIntoBST(root.right, val);
        }

        return root;
    }

    public static void main(String[] args) {
        //     4              4
        //    / \            / \
        //   2   7    →     2   7
        //  / \            / \  /
        // 1   3          1   3 5
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);

        insertIntoBST(root, 5);

        // Quick verification: 5 should sit at root.right.left.
        System.out.println(root.right.left.val);  // 5
    }
}
