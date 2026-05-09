package dsa.tries;

/**
 * LeetCode 211 - Design Add and Search Words Data Structure.
 *
 * Problem: Support addWord(w) and search(w) where w in search may contain
 * the wildcard '.', matching any single letter.
 *
 * Approach: Standard trie for adds. For search, walk the trie character
 * by character; on '.', RECURSE into every non-null child and return true
 * if any path succeeds.
 *
 * Time:
 *   addWord — O(L)
 *   search  — O(L) average, O(26^L) worst case (all wildcards).
 *
 * Space: O(N * L).
 */
public class Q02_WordDictionary {

    private static class Node {
        Node[] children = new Node[26];
        boolean isWord;
    }

    private final Node root = new Node();

    public void addWord(String word) {
        Node node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            if (node.children[idx] == null) {
                node.children[idx] = new Node();
            }
            node = node.children[idx];
        }
        node.isWord = true;
    }

    public boolean search(String word) {
        return dfs(root, word, 0);
    }

    /**
     * Recursive search supporting '.' wildcards.
     * - Plain letter: descend into that one child.
     * - '.': try every non-null child and short-circuit on success.
     */
    private boolean dfs(Node node, String word, int i) {
        if (node == null) return false;
        if (i == word.length()) return node.isWord;

        char c = word.charAt(i);
        if (c == '.') {
            // Wildcard — try every existing child.
            for (Node child : node.children) {
                if (dfs(child, word, i + 1)) return true;
            }
            return false;
        } else {
            // Plain letter — single-path descent.
            return dfs(node.children[c - 'a'], word, i + 1);
        }
    }

    public static void main(String[] args) {
        Q02_WordDictionary wd = new Q02_WordDictionary();
        wd.addWord("bad");
        wd.addWord("dad");
        wd.addWord("mad");
        System.out.println(wd.search("pad"));   // false
        System.out.println(wd.search("bad"));   // true
        System.out.println(wd.search(".ad"));   // true
        System.out.println(wd.search("b.."));   // true
    }
}
