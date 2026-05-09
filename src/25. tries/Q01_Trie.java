package dsa.tries;

/**
 * LeetCode 208 - Implement Q01_Trie (Prefix Tree).
 *
 * Problem: Implement a Q01_Trie supporting insert, search (full word match),
 * and startsWith (prefix match).
 *
 * Approach: Each node has up to 26 child slots (one per lowercase letter)
 * and a boolean marking "word ends here". Walking down the tree consumes
 * one character per step; either the path exists or it doesn't.
 *
 * Time:
 *   insert / search / startsWith — O(L) where L is the word length.
 *
 * Space: O(N * L) for N words of average length L (worst case — many
 * words sharing prefixes share nodes).
 */
public class Q01_Trie {

    /** Node in the trie. 26 lowercase-letter children + end-of-word flag. */
    private static class Node {
        Node[] children = new Node[26];
        boolean isWord;
    }

    private final Node root = new Node();

    public void insert(String word) {
        Node node = root;
        for (char c : word.toCharArray()) {
            int idx = c - 'a';
            // Lazily allocate the child for this letter on first insert.
            if (node.children[idx] == null) {
                node.children[idx] = new Node();
            }
            node = node.children[idx];
        }
        // Mark the terminal node so `search` can distinguish a full word
        // from a mere prefix that happens to exist in the tree.
        node.isWord = true;
    }

    public boolean search(String word) {
        Node node = traverse(word);
        // Path exists AND its terminal was marked as a complete word.
        return node != null && node.isWord;
    }

    public boolean startsWith(String prefix) {
        // For prefix matching we don't care about the terminal flag —
        // any existing path is enough.
        return traverse(prefix) != null;
    }

    /** Walk down the trie spelling out s. Return the deepest node, or null
     *  if any letter is missing along the way. */
    private Node traverse(String s) {
        Node node = root;
        for (char c : s.toCharArray()) {
            node = node.children[c - 'a'];
            if (node == null) return null;
        }
        return node;
    }

    public static void main(String[] args) {
        Q01_Trie trie = new Q01_Trie();
        trie.insert("apple");
        System.out.println(trie.search("apple"));    // true
        System.out.println(trie.search("app"));      // false (prefix only)
        System.out.println(trie.startsWith("app"));  // true
        trie.insert("app");
        System.out.println(trie.search("app"));      // true
    }
}
