package dsa.binarytree.preorder;

import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 144 - Binary Tree Preorder Traversal.
 *
 * Problem: Return node values in preorder — visit ROOT, then LEFT subtree,
 * then RIGHT subtree.
 *
 * Two solutions provided:
 *   - Recursive: trivially mirrors the definition.
 *   - Iterative: use an explicit stack. Push root, then pop-emit-push
 *     children in REVERSE order (right first, left second) so left is
 *     processed before right next iteration.
 *
 * Time: O(n). Space: O(h) recursion / stack depth, where h is tree height.
 */
public class Q01_PreorderTraversal {

    /** Recursive preorder. */
    public static List<Integer> preorder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        dfs(root, res);
        return res;
    }

    private static void dfs(TreeNode node, List<Integer> res) {
        if (node == null) return;
        res.add(node.val);     // ROOT first — defines preorder
        dfs(node.left, res);   // then LEFT subtree
        dfs(node.right, res);  // then RIGHT subtree
    }

    /** Iterative preorder using an explicit stack. */
    public static List<Integer> preorderIterative(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        if (root == null) return res;

        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);

        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            res.add(node.val);

            // Push RIGHT first so that LEFT is on top — gets popped next.
            // This preserves the "root, left subtree, right subtree" order.
            if (node.right != null) stack.push(node.right);
            if (node.left != null)  stack.push(node.left);
        }

        return res;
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

        System.out.println(preorder(root));            // [1, 2, 4, 5, 3]
        System.out.println(preorderIterative(root));   // [1, 2, 4, 5, 3]
    }
}
