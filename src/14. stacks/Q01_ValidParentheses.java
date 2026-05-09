package dsa.stacks;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 20 - Valid Parentheses.
 *
 * Problem: Given a string containing only the characters '(', ')', '{',
 * '}', '[' and ']', determine if every opener has a matching closer in
 * the correct nesting order.
 *
 * Approach: Use a stack to remember the openers we've seen. When a closer
 * arrives, pop the top of the stack — it must be the matching opener,
 * otherwise the string is invalid. After scanning, the stack must be
 * empty (all openers closed).
 *
 * Why a Deque (ArrayDeque) instead of java.util.Stack: ArrayDeque is the
 * idiomatic stack on the JVM — faster (no synchronization, contiguous
 * array) and cleanly designed.
 *
 * Time: O(n). Space: O(n) — worst case the entire string is openers.
 */
public class Q01_ValidParentheses {

    public static boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                // Opener — record it for a future match.
                stack.push(c);
            } else {
                // Closer — must match the most recent unmatched opener.
                // Empty stack means a closer without an opener.
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if (c == ')' && top != '(') return false;
                if (c == '}' && top != '{') return false;
                if (c == ']' && top != '[') return false;
            }
        }

        // Anything left on the stack is an unclosed opener.
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("()[]{}"));    // true
        System.out.println(isValid("(]"));        // false
        System.out.println(isValid("({[]})"));    // true
        System.out.println(isValid("("));         // false  (unclosed opener)
    }
}
