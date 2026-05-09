package dsa.bitmanipulation;

/**
 * LeetCode 136 - Single Number.
 *
 * Problem: Every element in a non-empty array appears twice except for one.
 * Find that single element. The solution must run in linear time and use
 * O(1) extra space.
 *
 * Approach: XOR has two key properties:
 *   a ^ a == 0   (same value cancels itself)
 *   a ^ 0 == a   (XOR with 0 is identity)
 * XOR-ing every element together makes all the duplicate pairs vanish,
 * leaving only the lone unique value behind.
 *
 * Time: O(n). Space: O(1).
 */
public class Q01_SingleNumber {

    public static int singleNumber(int[] nums) {
        int res = 0;

        // Fold every element into the running XOR. Pairs cancel themselves;
        // the single unpaired element survives.
        for (int n : nums) {
            res ^= n;
        }

        return res;
    }

    public static void main(String[] args) {
        System.out.println(singleNumber(new int[]{2, 4, 5, 2, 3, 4, 5}));  // 3
        System.out.println(singleNumber(new int[]{4, 1, 2, 1, 2}));        // 4
    }
}
