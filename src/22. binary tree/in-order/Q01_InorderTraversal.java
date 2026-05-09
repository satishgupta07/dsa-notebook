package dsa.binarytree.inorder;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * LeetCode 94 - Binary Tree Inorder Traversal.
 *
 * Problem: Return node values in inorder — visit LEFT subtree, then ROOT,
 * then RIGHT subtree.
 *
 * Why inorder matters: applied to a Binary Search Tree it yields values in
 * sorted ascending order — that's the foundation for "validate BST",
 * "kth smallest in BST", "convert BST to sorted DLL", etc.
 *
 * Two solutions:
 *   - Recursive: literal translation of the definition.
 *   - Iterative: use a stack. From the current node, walk all the way left
 *     pushing each ancestor. When the left walk hits null, pop a node,
 *     emit it (root step), then move to its right child and repeat.
 *
 * Time: O(n). Space: O(h) recursion / stack.
 */
public class Q01_InorderTraversal {

    /** Recursive inorder. */
    public static List<Integer> inorder(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        dfs(root, res);
        return res;
    }

    private static void dfs(TreeNode node, List<Integer> res) {
        if (node == null) return;
        dfs(node.left, res);   // LEFT subtree first
        res.add(node.val);     // ROOT in the middle — defines inorder
        dfs(node.right, res);  // RIGHT subtree last
    }

    /** Iterative inorder using an explicit stack. */
    public static List<Integer> inorderIterative(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;

        // Two-phase loop: drill left as far as possible, then pop-emit-pivot.
        while (curr != null || !stack.isEmpty()) {
            // Phase 1 — push every left-ancestor on the way down.
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            // Phase 2 — left walk done. Pop the deepest unvisited
            // ancestor, emit it (root step), then pivot into its right
            // subtree on the next outer iteration.
            curr = stack.pop();
            res.add(curr.val);
            curr = curr.right;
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

        System.out.println(inorder(root));            // [4, 2, 5, 1, 3]
        System.out.println(inorderIterative(root));   // [4, 2, 5, 1, 3]
    }
}
