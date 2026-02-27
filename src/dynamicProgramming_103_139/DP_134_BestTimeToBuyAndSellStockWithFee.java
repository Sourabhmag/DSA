package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * video 134
 * Problem - https://leetcode.com/problems/best-time-to-buy-and-sell-stock-with-transaction-fee/description/
 */
public class DP_134_BestTimeToBuyAndSellStockWithFee {
	private int cost;

	private int profit(int pric[], int i, int buy, int dp[][]) {
		if (i >= pric.length) {
			return 0;
		}

		if (dp[i][buy] != -1)
			return dp[i][buy];

		int ans = 0;
		if (buy == 1) {
			ans = Math.max(ans, Math.max(-pric[i] + profit(pric, i + 1, 0, dp), profit(pric, i + 1, buy, dp)));
		} else {
			ans = Math.max(ans, Math.max(pric[i] - cost + profit(pric, i + 1, 1, dp), profit(pric, i + 1, buy, dp)));
		}

		dp[i][buy] = ans;
		return ans;
	}

	public int maxProfit(int[] prices, int fee) {
		cost = fee;
		int n = prices.length;
		int dp[][] = new int[n][];

		for (int i = 0; i < n; i++) {
			dp[i] = new int[2];
			Arrays.fill(dp[i], -1);
		}
		return profit(prices, 0, 1, dp);
	}
}
