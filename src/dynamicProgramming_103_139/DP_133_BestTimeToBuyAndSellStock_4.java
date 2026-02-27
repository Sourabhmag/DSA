package dynamicProgramming_103_139;

import java.util.Arrays;

/**
 * @author smagdum
 * Video - 133
 * Problem - https://leetcode.com/problems/best-time-to-buy-and-sell-stock-iv/description/
 */
public class DP_133_BestTimeToBuyAndSellStock_4 {
	int k;

	private int profit(int pric[], int i, int buy, int count, int dp[][][]) {
		if (i >= pric.length || count == k) {
			return 0;
		}

		if (dp[i][buy][count] != -1)
			return dp[i][buy][count];

		int ans = 0;
		if (buy == 0) {
			ans = Math.max(ans, -pric[i] + profit(pric, i + 1, 1, count, dp));
		}

		if (buy == 1) {
			ans = Math.max(ans, pric[i] + profit(pric, i + 1, 0, count + 1, dp));
			ans = Math.max(ans, profit(pric, i + 1, buy, count, dp));
		}

		dp[i][buy][count] = ans;
		return ans;
	}

	public int maxProfit(int k, int[] prices) {
		this.k = k;
		int n = prices.length;
		int dp[][][] = new int[n][][];
		for (int i = 0; i < n; i++) {
			dp[i] = new int[3][];
			for (int j = 0; j < 3; j++) {
				dp[i][j] = new int[k];
				Arrays.fill(dp[i][j], -1);
			}
		}
		return profit(prices, 0, 0, 0, dp);
	}
}
