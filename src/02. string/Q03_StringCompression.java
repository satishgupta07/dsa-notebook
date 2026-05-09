package dsa.string;

import java.util.Arrays;

/**
 * LeetCode 443 - String Compression.
 *
 * Problem: Compress chars[] in place. Each group of consecutive repeating
 * characters becomes:
 *   - the character alone if the group is length 1
 *   - the character followed by the count's digits if the group is length ≥ 2
 * Return the new length. The portion of chars beyond the returned length is
 * irrelevant.
 *
 * Approach: Two pointers. `read` scans the input; `write` is the current
 * tail of the compressed prefix. For each group, write the character, then
 * if the group length is > 1, write the count digits one at a time (digits
 * are written left-to-right by reversing a temporary buffer or by walking
 * the count's most significant digit first — easier here is to convert
 * count to a string and copy each char).
 *
 * Time: O(n). Space: O(1) — counts for normal LC inputs fit in a small
 * fixed digit count (≤ 5 chars for n ≤ 2000).
 */
public class Q03_StringCompression {

    public static int compress(char[] chars) {
        int read = 0;     // current scan position
        int write = 0;    // tail of the compressed output

        while (read < chars.length) {
            char curr = chars[read];
            int count = 0;

            // Advance `read` over the entire run of `curr`.
            while (read < chars.length && chars[read] == curr) {
                read++;
                count++;
            }

            // Write the character for this run.
            chars[write++] = curr;

            // For groups longer than one, append the count digits in order.
            // We use Integer.toString to handle multi-digit counts (e.g. 12).
            if (count > 1) {
                for (char digit : Integer.toString(count).toCharArray()) {
                    chars[write++] = digit;
                }
            }
        }

        return write;
    }

    public static void main(String[] args) {
        char[] chars = {'a', 'a', 'b', 'b', 'c', 'c', 'c'};
        int len = compress(chars);
        System.out.println(len);                                  // 6
        System.out.println(Arrays.toString(Arrays.copyOf(chars, len)));  // [a, 2, b, 2, c, 3]

        char[] chars2 = {'a'};
        len = compress(chars2);
        System.out.println(Arrays.toString(Arrays.copyOf(chars2, len))); // [a]

        char[] chars3 = "aaaaaaaaaaaab".toCharArray();
        len = compress(chars3);
        System.out.println(Arrays.toString(Arrays.copyOf(chars3, len))); // [a, 1, 2, b]
    }
}
