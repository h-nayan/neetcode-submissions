class Solution {
    public int maxProfit(int[] prices) {

        int profit = 0;

        for (int  i = 0; i < prices.length; i++) {

            int buyPrice = prices[i];

            for (int j = i + 1; j < prices.length; j++) {

                int sellPrice = prices[j];

                profit = Math.max(profit, sellPrice - buyPrice);
            }
        }

        return profit;
    }
}
