package dsa.binarytree.postorder;

/**
 * LeetCode 543 - Diameter of Binary Tree.
 *
 * Problem: Return the length (in edges) of the longest path between any
 * two nodes. The path may or may not pass through the root.
 *
 * Approach: Post-order DFS with a "two answers" trick.
 *   - The function recursively returns each node's HEIGHT (longest path
 *     from that node DOWN to a leaf, in edges).
 *   - At every node, the longest path THROUGH that node has length
 *     left.height + right.height. Track the max of those across all
 *     nodes — that's the diameter.
 *
 * Why post-order: a node's diameter contribution depends on knowing both
 * children's heights, so we must finish both subtrees first.
 *
 * Time: O(n). Space: O(h) recursion.
 */
public class Q03_Diameter {

    public static int diameterOfBinaryTree(TreeNode root) {
        // 1-element array used as a mutable accumulator, threaded through
        // the recursion. Avoids the re-entrancy / thread-safety smell of a
        // static field, while staying allocation-cheap.
        int[] best = new int[1];
        height(root, best);
        return best[0];
    }

    private static int height(TreeNode node, int[] best) {
        if (node == null) return 0;

        // Compute children's heights first (post-order).
        int left = height(node.left, best);
        int right = height(node.right, best);

        // Path through this node has length left + right edges.
        // Update the running max via the accumulator.
        if (left + right > best[0]) best[0] = left + right;

        // The node itself returns its height = 1 + tallest child.
        return 1 + Math.max(left, right);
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

        // Longest path: 4 → 2 → 5 OR 4 → 2 → 1 → 3 (both length 3 edges).
        System.out.println(diameterOfBinaryTree(root));  // 3
    }
}
