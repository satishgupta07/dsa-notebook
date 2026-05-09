package dsa.binarytree.postorder;

import java.util.ArrayList;
import java.util.List;

/**
 * LeetCode 145 - Binary Tree Postorder Traversal.
 *
 * Problem: Return node values in postorder — visit LEFT subtree, then
 * RIGHT subtree, then ROOT.
 *
 * When postorder is the right tool: any time the answer at a node depends
 * on the answers at its children — i.e. info bubbles UP from the leaves.
 * Examples: tree height, diameter, deletion, "destroy the tree" routines.
 *
 * Time: O(n). Space: O(h) recursion.
 */
public class Q01_PostorderTraversal {

    public static List<Integer> postorder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        dfs(root, res);
        return res;
    }

    private static void dfs(TreeNode node, List<Integer> res) {
        if (node == null) return;
        dfs(node.left, res);    // LEFT subtree
        dfs(node.right, res);   // RIGHT subtree
        res.add(node.val);      // ROOT last — defines postorder
    }

    public static void main(String[] args) {
        //     1
        //    / \
        //   2   3
        //  / \
        // 4   5
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        System.out.println(postorder(root));   // [4, 5, 2, 3, 1]
    }
}
