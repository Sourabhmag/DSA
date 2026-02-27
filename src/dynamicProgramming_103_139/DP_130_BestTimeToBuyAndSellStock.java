package dynamicProgramming_103_139;

/**
 * @author smagdum
 * Video 130
 * Problem - https://leetcode.com/problems/best-time-to-buy-and-sell-stock/
 */
public class DP_130_BestTimeToBuyAndSellStock {
	/*
    private int profit(int prices[], int i, int bought, int dp[][]){
        if(i >= prices.length){
            return 0;
        }
        if(dp[i][bought] != -1) return dp[i][bought];

        int ans = Integer.MIN_VALUE;

        ans = Math.max(ans, profit(prices, i+1, bought, dp));

        if(bought == 0){
           ans = Math.max(ans, -prices[i] + profit(prices, i+1, 1, dp));
        }

        if(bought == 1){
            ans = Math.max(ans, prices[i]);
        }
        dp[i][bought] = ans;
        return ans;

    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int dp[][] = new int[n][];
        for(int i=0; i<n; i++){
            dp[i] = new int[2];
            Arrays.fill(dp[i], -1);
        }
        return profit(prices, 0, 0, dp);
    }
    */

    public int maxProfit(int[] prices) {
        int mini = prices[0];
        int ans = Integer.MIN_VALUE;

        for(int i=1; i<prices.length; i++){
            ans = Math.max(ans, prices[i] - mini);
            mini = Math.min(mini, prices[i]);
        }
        return ans > 0 ? ans : 0;
    }
}
