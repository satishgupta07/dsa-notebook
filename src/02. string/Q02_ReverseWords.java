package dsa.string;

/**
 * LeetCode 151 - Reverse Words in a String.
 *
 * Problem: Given an input string, reverse the order of the words. Words
 * are separated by one or more spaces. Trim leading/trailing whitespace
 * and collapse runs of internal whitespace into a single space.
 *
 * Approach: trim() removes leading/trailing whitespace, split("\\s+")
 * collapses internal whitespace and yields the words. Walk the array
 * backward, joining with a single space.
 *
 * Time: O(n). Space: O(n) for the split array and the StringBuilder.
 */
public class Q02_ReverseWords {

    public static String reverseWords(String s) {
        // trim() handles leading/trailing whitespace; split on \s+ collapses
        // internal runs of whitespace so we don't get empty tokens.
        String[] words = s.trim().split("\\s+");
        StringBuilder sb = new StringBuilder();

        // Append words in reverse order with single-space separators.
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i > 0) sb.append(' ');
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverseWords("Hello World"));            // "World Hello"
        System.out.println(reverseWords("the sky is blue"));        // "blue is sky the"
        System.out.println(reverseWords("  hello   world  "));      // "world hello"
    }
}
