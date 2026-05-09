package dsa.arrays;

/**
 * LeetCode 121 - Best Time to Buy and Sell Stock.
 *
 * Problem: prices[i] is the price on day i. Choose one day to buy and a
 * later day to sell to maximise profit. Return 0 if no profitable trade
 * exists.
 *
 * Approach: As we scan left-to-right, the best price to buy at must be the
 * minimum price seen so far. Selling today realises (price - min). Track
 * both values in a single pass.
 *
 * Time: O(n). Space: O(1).
 */
public class Q02_BestTimeToBuyAndSellStock {

    public static int maxProfit(int[] prices) {
        // Cheapest price observed so far. Start at +infinity so the first
        // price we see automatically becomes the running minimum.
        int min = Integer.MAX_VALUE;
        // Best profit realisable up to this point.
        int profit = 0;

        for (int p : prices) {
            if (p < min) {
                // New all-time low → update the floor we'd buy at.
                min = p;
            } else if (p - min > profit) {
                // Selling today against the running minimum beats our
                // current best.
                profit = p - min;
            }
        }

        return profit;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{7, 1, 5, 3, 6, 4}));  // 5  (buy@1, sell@6)
        System.out.println(maxProfit(new int[]{7, 6, 4, 3, 1}));     // 0  (only losses)
    }
}
